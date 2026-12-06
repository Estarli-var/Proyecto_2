/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.utn.banco.servicio;
import com.utn.banco.config.ConexionBD;
import com.utn.banco.dao.OperacionDAO;
import com.utn.banco.modelo.Cuenta;
import com.utn.banco.modelo.ResultadoOperacion;
import com.utn.banco.modelo.ResultadoTipo;
import com.utn.banco.modelo.SolicitudOperacion;
import com.utn.banco.modelo.TipoOperacion;
import com.utn.banco.util.ErrorSqlUtil;
import com.utn.banco.util.MonedaUtil;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Map;
import java.util.TreeMap;
/**
 *
 * @author Aaron Diaz
 */
public class BancoService {


    public static final BigDecimal MAX_SALDO = new BigDecimal("9999999999999.99");
    private static final String ERROR_SIMULADO = "Error simulado en la transferencia";

    private final OperacionDAO dao = new OperacionDAO();

    public ResultadoOperacion EjecutarOperacion(SolicitudOperacion sol, boolean SimularError) {
  
        String msg = ValidarDatos(sol);
        if (msg != null) {
            return DatosInvalidos(msg);
        }

        try (Connection con = ConexionBD.getConnection()) {
            con.setAutoCommit(false);
            try {
                return Procesar(con, sol, SimularError);
            } catch (SQLException e) {
                con.rollback();
                return ErrorTecnico(e);
            }
        } catch (SQLException e) {
            return ErrorTecnico(e);
        }
    }

    
    private ResultadoOperacion Procesar(Connection Con, SolicitudOperacion sol, boolean SimularError) throws SQLException {
        TipoOperacion Tipo = sol.getTipo();
        BigDecimal Monto = sol.getMonto();
        Integer Origen = (Tipo == TipoOperacion.DEPOSITO) ? null : sol.getIdOrigen();
        Integer Destino = (Tipo == TipoOperacion.RETIRO) ? null : sol.getIdDestino();

        //bloqueo con FOR UPDATE, siempre en orden ascendente de id
        Map<Integer, Cuenta> cuentas = new TreeMap<>();
        if (Origen != null) {
            cuentas.put(Origen, null);
        }
        if (Destino != null) {
            cuentas.put(Destino, null);
        }
        for (Integer id : cuentas.keySet()) {
            Cuenta Cuen = dao.BloquearCuenta(Con, id);
            if (Cuen == null) {
                Con.rollback();
                return DatosInvalidos("la cuenta con ID " + id + " no existe.");
            }
            cuentas.put(id, Cuen);
        }

        String Motivo = ValidarNegocio(Origen, Destino, Monto, cuentas);
        if (Motivo != null) {
            dao.RegistrarMovimiento(Con, Origen, Destino, Tipo, Monto, "RECHAZADO", Motivo);
            Con.commit();
            return new ResultadoOperacion(ResultadoTipo.RECHAZADO, Motivo);
        }

        if (Origen != null) {
            dao.Debitar(Con, Origen, Monto);
        }
        if (SimularError) {
            throw new SQLException(ERROR_SIMULADO);
        }
        if (Destino != null) {
            dao.Acreditar(Con, Destino, Monto);
        }

        String Detalle = "Operación aplicada: " + Tipo.getEtiqueta() + " de " + MonedaUtil.formatear(Monto)
                + ".";
        dao.RegistrarMovimiento(Con, Origen, Destino, Tipo, Monto, "APLICADO", Detalle);
        Con.commit();
        return new ResultadoOperacion(ResultadoTipo.APLICADO, Detalle);
    }
    
    //Devuelve el mensaje de error, o null si los datos son válidos.
    private String ValidarDatos(SolicitudOperacion sol) {
        if (sol == null || sol.getTipo() == null) {
            return "no se indicó el tipo de operación.";
        }
        BigDecimal monto = sol.getMonto();
        if (monto == null || monto.signum() <= 0) {
            return "el monto debe ser mayor que cero.";
        }
        if (monto.scale() > 2) {
            return "el monto no puede tener más de 2 decimales.";
        }
        if (monto.compareTo(MAX_SALDO) > 0) {
            return "el monto supera el máximo permitido.";
        }
        switch (sol.getTipo()) {
            case DEPOSITO:
                if (sol.getIdDestino() == null) {
                    return "debe seleccionar la cuenta de destino.";
                }
                break;
            case RETIRO:
                if (sol.getIdOrigen() == null) {
                    return "debe seleccionar la cuenta de origen.";
                }
                break;
            case TRANSFERENCIA:
                if (sol.getIdOrigen() == null || sol.getIdDestino() == null) {
                    return "debe seleccionar la cuenta de origen y la de destino.";
                }
                if (sol.getIdOrigen().equals(sol.getIdDestino())) {
                    return "la cuenta de origen y la de destino deben ser distintas.";
                }
                break;
        }
        return null;
    }
    
    // Devuelve el motivo del rechazo, o null si la operación se puede aplicar.
    private String ValidarNegocio(Integer IdOrigen, Integer IdDestino, BigDecimal Monto, Map<Integer, Cuenta> Cuentas) {
        Cuenta Origen = (IdOrigen == null) ? null : Cuentas.get(IdOrigen);
        Cuenta Destino = (IdDestino == null) ? null : Cuentas.get(IdDestino);

        if (Origen != null && !"ACTIVA".equals(Origen.getEstado())) {
            return "La cuenta de origen está cerrada.";
        }
        if (Destino != null && !"ACTIVA".equals(Destino.getEstado())) {
            return "La cuenta de destino está cerrada.";
        }
        if (Origen != null && Origen.getSaldo().compareTo(Monto) < 0) {
            return "Fondos insuficientes en la cuenta de origen.";
        }
        if (Destino != null && Destino.getSaldo().add(Monto).compareTo(MAX_SALDO) > 0) {
            return "El saldo de la cuenta de destino superaría el máximo permitido.";
        }
        return null;
    }

    private ResultadoOperacion DatosInvalidos(String msg) {
        return new ResultadoOperacion(ResultadoTipo.DATOS_INVALIDOS, "Datos inválidos: " + msg);
    }

    private ResultadoOperacion ErrorTecnico(SQLException e) {
        String msg = ERROR_SIMULADO.equals(e.getMessage())
                ? ERROR_SIMULADO + ". Los cambios fueron revertidos."
                : ErrorSqlUtil.traducir(e);
        return new ResultadoOperacion(ResultadoTipo.ERROR_TECNICO, msg);
    }
}
