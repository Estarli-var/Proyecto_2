/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.utn.banco.dao;
import com.utn.banco.config.ConexionBD;
import com.utn.banco.modelo.Movimiento;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author estar
 */
public class HistorialDAO {

    private static final String SQL_CONSULTAR =
        "SELECT m.id_movimiento, m.fecha, m.tipo, "
      + "COALESCE(co.numero_cuenta, '—') AS origen, "
      + "COALESCE(cd.numero_cuenta, '—') AS destino, "
      + "m.monto, m.estado, m.detalle "
      + "FROM movimientos m "
      + "LEFT JOIN cuentas co "
      + "ON m.cuenta_origen = co.id_cuenta "
      + "LEFT JOIN cuentas cd "
      + "ON m.cuenta_destino = cd.id_cuenta "
      + "WHERE (? = '' OR co.numero_cuenta LIKE ? "
      + "OR cd.numero_cuenta LIKE ?) "
      + "ORDER BY m.fecha DESC, m.id_movimiento DESC";

    public List<Movimiento> consultar(String numeroCuenta)
            throws SQLException {

        List<Movimiento> movimientos = new ArrayList<>();

        // Si no se selecciona una cuenta, se consultan todos.
        String filtro = numeroCuenta == null
                ? ""
                : numeroCuenta.trim();

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(SQL_CONSULTAR)) {

            // Parámetros para filtrar por número de cuenta.
            ps.setString(1, filtro);
            ps.setString(2, "%" + filtro + "%");
            ps.setString(3, "%" + filtro + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Movimiento movimiento = new Movimiento();

                    movimiento.setIdMovimiento(
                            rs.getInt("id_movimiento"));

                    movimiento.setFecha(
                            rs.getTimestamp("fecha").toLocalDateTime());

                    movimiento.setTipo(
                            rs.getString("tipo"));

                    movimiento.setOrigen(
                            rs.getString("origen"));

                    movimiento.setDestino(
                            rs.getString("destino"));

                    movimiento.setMonto(
                            rs.getBigDecimal("monto"));

                    movimiento.setEstado(
                            rs.getString("estado"));

                    movimiento.setDetalle(
                            rs.getString("detalle"));

                    movimientos.add(movimiento);
                }
            }
        }
        return movimientos;
    }
}
