/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.utn.banco.dao;

import com.utn.banco.config.ConexionBD;
import com.utn.banco.modelo.Cuenta;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author estar
 */
public class CuentaDAO {
    // para Crear una cuenta mediante el procedimiento almacenado
    public int crear(int idCliente) throws SQLException {

        String sql = "{CALL sp_crear_cuenta(?, ?)}";

        try (Connection con = ConexionBD.getConnection();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, idCliente);

            cs.registerOutParameter(2, Types.INTEGER);

            cs.execute();

            return cs.getInt(2);
        }
    }

    // para Consultar todas las cuentas o filtrarlas por cliente
    public List<Cuenta> listar(Integer idCliente)
            throws SQLException {

        List<Cuenta> lista = new ArrayList<>();

        String sql =
                "SELECT c.id_cuenta, "
                + "c.id_cliente, "
                + "c.numero_cuenta, "
                + "c.saldo, "
                + "c.fecha_apertura, "
                + "c.estado, "
                + "cl.nombre AS nombre_propietario, "
                + "cl.identificacion AS identificacion_propietario "
                + "FROM cuentas c "
                + "INNER JOIN clientes cl "
                + "ON c.id_cliente = cl.id_cliente ";

        if (idCliente != null) {
            sql += "WHERE c.id_cliente = ? ";
        }

        sql += "ORDER BY c.id_cuenta";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (idCliente != null) {
                ps.setInt(1, idCliente);
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Cuenta cuenta = new Cuenta();

                    cuenta.setIdCuenta(
                            rs.getInt("id_cuenta")
                    );

                    cuenta.setIdCliente(
                            rs.getInt("id_cliente")
                    );

                    cuenta.setNumeroCuenta(
                            rs.getString("numero_cuenta")
                    );

                    cuenta.setSaldo(
                            rs.getBigDecimal("saldo")
                    );

                    Timestamp fecha =
                            rs.getTimestamp("fecha_apertura");

                    if (fecha != null) {
                        cuenta.setFechaApertura(
                                fecha.toLocalDateTime()
                        );
                    }

                    cuenta.setEstado(
                            rs.getString("estado")
                    );

                    cuenta.setNombrePropietario(
                            rs.getString("nombre_propietario")
                    );

                    cuenta.setIdentificacionPropietario(
                            rs.getString("identificacion_propietario")
                    );

                    lista.add(cuenta);
                }
            }
        }

        return lista;
    }

    // para Cerrar una cuenta únicamente si está activa y su saldo es cero
    public boolean cerrar(int idCuenta) throws SQLException {

        String sql =
                "UPDATE cuentas "
                + "SET estado = 'CERRADA' "
                + "WHERE id_cuenta = ? "
                + "AND estado = 'ACTIVA' "
                + "AND saldo = 0";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCuenta);

            int filasAfectadas = ps.executeUpdate();

            return filasAfectadas == 1;
        }
    }
}
