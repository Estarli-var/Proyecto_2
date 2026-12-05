/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.utn.banco.controlador;
import com.utn.banco.modelo.Cuenta;
import com.utn.banco.modelo.Movimiento;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Aaron Diaz
 */
public class HistorialController {
    
    public List<Cuenta> ListarCuentas() {
        List<Cuenta> Lista = new ArrayList<>();
        Lista.add(CuentaDePrueba(1, "CUENTA-PRUEBA-A", "Cliente de prueba A"));
        Lista.add(CuentaDePrueba(2, "CUENTA-PRUEBA-B", "Cliente de prueba B"));
        return Lista;
    }
    
    public List<Movimiento> Consultar(Cuenta CuentaOpcional) {
        List<Movimiento> Lista = new ArrayList<>();
        Lista.add(MovimientoDePrueba(1, "DEPOSITO", "—", "CUENTA-PRUEBA-A", "50000.00"));
        Lista.add(MovimientoDePrueba(2, "TRANSFERENCIA", "CUENTA-PRUEBA-A", "CUENTA-PRUEBA-B", "15000.00"));
        return Lista;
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

    private Movimiento MovimientoDePrueba(int Id, String Tipo, String Origen, String Destino, String Monto) {
        Movimiento Movimi = new Movimiento();
        Movimi.setIdMovimiento(Id);
        Movimi.setFecha(LocalDateTime.now());
        Movimi.setTipo(Tipo);
        Movimi.setOrigen(Origen);
        Movimi.setDestino(Destino);
        Movimi.setMonto(new BigDecimal(Monto));
        Movimi.setEstado("APLICADO");
        Movimi.setDetalle("Movimiento de prueba");
        return Movimi;
    }
}
