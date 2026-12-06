/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.utn.banco.controlador;
import com.utn.banco.modelo.Cuenta;
import com.utn.banco.modelo.EstadoSolicitud;
import com.utn.banco.modelo.ResultadoOperacion;
import com.utn.banco.modelo.ResultadoTipo;
import com.utn.banco.modelo.SolicitudOperacion;
import com.utn.banco.modelo.TipoOperacion;
import com.utn.banco.servicio.BancoService;
import com.utn.banco.servicio.ProcesamientoListener;
import com.utn.banco.servicio.ProcesadorHilosService;
import com.utn.banco.util.BancoException;
import com.utn.banco.util.MonedaUtil;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Aaron Diaz
 */
public class OperacionController {
    
    private final ProcesadorHilosService Proce = new ProcesadorHilosService();
    private final BancoService Servi = new BancoService();
    private final List<SolicitudOperacion> Soli = new ArrayList<>();
    private int Consecutivo = 0;
    
    //devuelve dos cuentas de prueba. En la fase 1 sale de CuentaDAO
    public List<Cuenta> ListarCuentas() {
        List<Cuenta> Lista = new ArrayList<>();
        Lista.add(CuentaDePrueba(1, "CUENTA-PRUEBA-A", "Cliente de prueba A"));
        Lista.add(CuentaDePrueba(2, "CUENTA-PRUEBA-B", "Cliente de prueba B"));
        return Lista;
    }
    
    //Los datos malos se devuelven como DATOS_INVALIDOS
    public ResultadoOperacion EjecutarIndividual(TipoOperacion Tipo, Cuenta Origen, Cuenta Destino, String MontoTexto, boolean simularError) {
        try{
            BigDecimal Monto = MonedaUtil.parsear(MontoTexto);
            SolicitudOperacion sol = CrearSolicitud(0, Tipo, Origen, Destino, Monto);
            return Servi.EjecutarOperacion(sol, simularError);
        } catch (BancoException e) {
            return new ResultadoOperacion(ResultadoTipo.DATOS_INVALIDOS, e.getMessage());
        }
    }
    
    //Agrega una solicitud a la cola
    public SolicitudOperacion AgregarSolicitud(TipoOperacion Tipo, Cuenta Origen, Cuenta Destino, String MontoTexto) throws BancoException {
        BigDecimal Monto = MonedaUtil.parsear(MontoTexto);
        Consecutivo++;
        SolicitudOperacion sol = CrearSolicitud(Consecutivo, Tipo, Origen, Destino, Monto);
        Soli.add(sol);
        return sol;
    }
    
    //Solo se puede quitar solicitudes PENDIENTES
    public void QuitarSolicitud(SolicitudOperacion sol) throws BancoException {
        if (sol.getEstado() != EstadoSolicitud.PENDIENTE) {
            throw new BancoException("Solo se puede quitar solicitudes pendientes.");
        }
        Soli.remove(sol);
    }
    
    //Valida y avisa que termino
    public void IniciarProcesamiento(boolean UsarLatch, ProcesamientoListener Listener) throws BancoException {
        int Pendientes = 0;
        
        for (SolicitudOperacion Solici : Soli) {
            if(Solici.getEstado() == EstadoSolicitud.PENDIENTE){
                Pendientes++;
            }
        }
        
        if (Pendientes == 0) {
            throw new BancoException("No hay solicitudes pendientes para procesar.");
        }
        
        if (UsarLatch && Pendientes != 2) {
            throw new BancoException("Con el latch debe haber exactamente 2 solicitudes pendientes.");
        }
        
        Listener.ProcesamientoTerminado();
    }
       
    private SolicitudOperacion CrearSolicitud(int Id, TipoOperacion Tipo, Cuenta Origen, Cuenta Destino, BigDecimal Monto) {
        Integer IdOrigen = (Origen == null) ? null : Origen.getIdCuenta();
        Integer IdDestino = (Destino == null) ? null : Destino.getIdCuenta();
        String TextoOrigen = (Origen == null) ? "-" : Origen.toString();
        String TextoDestino = (Destino == null) ? "-" : Destino.toString();
        return new SolicitudOperacion(Id, Tipo, IdOrigen, IdDestino, TextoOrigen, TextoDestino, Monto);
    }
    
    private Cuenta CuentaDePrueba(int Id, String Numero, String Propietario) {
        Cuenta Cuen = new Cuenta();
        Cuen.setIdCuenta(Id);
        Cuen.setNumeroCuenta(Numero);
        Cuen.setNombrePropietario(Propietario);
        Cuen.setSaldo(new BigDecimal("100000.00"));
        Cuen.setEstado("ACTIVA");
        return Cuen;
    }
    /** Valida la cola y arranca los dos hilos. El servicio avisa al listener. */
    public void iniciarProcesamiento(boolean UsarLatch, ProcesamientoListener Listener) throws BancoException {
        List<SolicitudOperacion> Pendientes = new ArrayList<>();
        for (SolicitudOperacion Solici : Soli) {
            if (Solici.getEstado() == EstadoSolicitud.PENDIENTE) {
                Pendientes.add(Solici);
            }
        }
        if (Pendientes.isEmpty()) {
            throw new BancoException("No hay solicitudes pendientes para procesar.");
        }
        if (UsarLatch && Pendientes.size() != 2) {
            throw new BancoException("Con el latch debe haber exactamente 2 solicitudes pendientes.");
        }
        Proce.iniciar(Pendientes, UsarLatch, Listener);
    }
}
