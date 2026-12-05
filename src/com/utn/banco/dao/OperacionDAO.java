/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.utn.banco.dao;
import com.utn.banco.modelo.Cuenta;
import com.utn.banco.modelo.TipoOperacion;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
/**
 *
 * @author Aaron Diaz
 */
public class OperacionDAO {
    
    /** Bloquea la fila con FOR UPDATE. Devuelve null si la cuenta no existe. */
    public Cuenta BloquearCuenta(Connection Con, int IdCuenta) throws SQLException {
        String sql = "SELECT saldo, estado FROM cuentas WHERE id_cuenta = ? FOR UPDATE";
        try (PreparedStatement ps = Con.prepareStatement(sql)) {
            ps.setInt(1, IdCuenta);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                Cuenta Cuen = new Cuenta();
                Cuen.setIdCuenta(IdCuenta);
                Cuen.setSaldo(rs.getBigDecimal("saldo"));
                Cuen.setEstado(rs.getString("estado"));
                return Cuen;
            }
        }
    }
    
    public void Debitar(Connection Con, int IdCuenta, BigDecimal Monto) throws SQLException {
        ActualizarSaldo(Con, IdCuenta, Monto, "UPDATE cuentas SET saldo = saldo - ? WHERE id_cuenta = ?");
    }

    public void Acreditar(Connection Con, int IdCuenta, BigDecimal Monto) throws SQLException {
        ActualizarSaldo(Con, IdCuenta, Monto, "UPDATE cuentas SET saldo = saldo + ? WHERE id_cuenta = ?");
    }

    public void RegistrarMovimiento(Connection Con, Integer IdOrigen, Integer IdDestino,
            TipoOperacion Tipo, BigDecimal Monto, String Estado, String Detalle) throws SQLException {
        try (CallableStatement cs = Con.prepareCall("{CALL sp_registrar_movimiento(?, ?, ?, ?, ?, ?)}")) {
            if (IdOrigen == null) {
                cs.setNull(1, Types.INTEGER);
            } else {
                cs.setInt(1, IdOrigen);
            }
            if (IdDestino == null) {
                cs.setNull(2, Types.INTEGER);
            } else {
                cs.setInt(2, IdDestino);
            }
            cs.setString(3, Tipo.name());
            cs.setBigDecimal(4, Monto);
            cs.setString(5, Estado);
            cs.setString(6, Truncar(Detalle));
            cs.execute();
        }
    }
    
    private void ActualizarSaldo(Connection Con, int IdCuenta, BigDecimal Monto, String sql) throws SQLException {
            try (PreparedStatement ps = Con.prepareStatement(sql)) {
                ps.setBigDecimal(1, Monto);
                ps.setInt(2, IdCuenta);
                if (ps.executeUpdate() != 1) {
                    throw new SQLException("No se pudo actualizar el saldo de la cuenta " + IdCuenta);
                }
            }
        }

    private String Truncar(String Detalle) {
        if (Detalle != null && Detalle.length() > 255) {
            return Detalle.substring(0, 255);
        }
        return Detalle;
    }
    
}
