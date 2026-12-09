/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.utn.banco.controlador;
import com.utn.banco.dao.CuentaDAO;
import com.utn.banco.dao.HistorialDAO;
import com.utn.banco.modelo.Cuenta;
import com.utn.banco.modelo.Movimiento;
import com.utn.banco.util.BancoException;
import com.utn.banco.util.ErrorSqlUtil;
import java.sql.SQLException;
import java.util.List;
/**
 *
 * @author Aaron Diaz
 */
public class HistorialController {
    private final CuentaDAO cuentaDAO = new CuentaDAO();
    private final HistorialDAO historialDAO = new HistorialDAO();
// Consultar todas las cuentas disponibles
    public List<Cuenta> listarCuentas()
            throws BancoException {
        try {
            return cuentaDAO.listar(null);
        } catch (SQLException e) {
            throw new BancoException(
                    ErrorSqlUtil.traducir(e), e
                );
            }
        }
// Consultar todos los movimientos o filtrar por cuenta
    public List<Movimiento> consultar(Cuenta cuentaOpcional)
            throws BancoException {
        String numeroCuenta = "";

            // Si se seleccionó una cuenta, obtener su número
            if (cuentaOpcional != null) {

                numeroCuenta = cuentaOpcional.getNumeroCuenta();

                if (numeroCuenta == null || numeroCuenta.isBlank()) {

                    throw new BancoException(
                            "La cuenta seleccionada no es válida."
                    );
                }
                numeroCuenta = numeroCuenta.trim();
            }
            try {
                return historialDAO.consultar(numeroCuenta);
            } catch (SQLException e) {
                throw new BancoException(
                        ErrorSqlUtil.traducir(e), e
                );
            }
    }
}

