/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.utn.banco.controlador;
import com.utn.banco.dao.CuentaDAO;
import com.utn.banco.dao.ClienteDAO;
import com.utn.banco.dto.ClienteComboDTO;
import com.utn.banco.modelo.Cuenta;
import com.utn.banco.modelo.Cliente;
import com.utn.banco.util.BancoException;
import com.utn.banco.util.ErrorSqlUtil;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Aaron Diaz
 */
public class CuentaController {
 private final CuentaDAO cuentaDAO = new CuentaDAO();
 private final ClienteDAO clienteDAO = new ClienteDAO();

    // Consultar los clientes disponibles
    public List<ClienteComboDTO> listarClientesParaCombo()
            throws BancoException {
        try {
                List<Cliente> clientes = clienteDAO.listar("");
                List<ClienteComboDTO> opciones = new ArrayList<>();

                for (Cliente cliente : clientes) {

                    opciones.add(
                        new ClienteComboDTO(
                            cliente.getIdCliente(),
                            cliente.getIdentificacion(),
                            cliente.getNombre()
                        )
                    );
                }
                return opciones;
            } catch (SQLException e) {
                throw new BancoException(ErrorSqlUtil.traducir(e), e);
        }
    }

    // Consultar todas las cuentas o filtrar por cliente
    public List<Cuenta> listar(Integer idCliente)
            throws BancoException {

        if (idCliente != null && idCliente <= 0) {
            throw new BancoException(
                    "El cliente seleccionado no es válido."
            );
        }

        try {
            return cuentaDAO.listar(idCliente);

        } catch (SQLException e) {

            throw new BancoException(
                    ErrorSqlUtil.traducir(e), e
            );
        }
    }

    // Crear una cuenta bancaria
    public int crearCuenta(int idCliente)
            throws BancoException {

        if (idCliente <= 0) {
            throw new BancoException(
                    "Debe seleccionar un cliente válido."
            );
        }

        try {
            return cuentaDAO.crear(idCliente);

        } catch (SQLException e) {

            throw new BancoException(
                    ErrorSqlUtil.traducir(e), e
            );
        }
    }

    // Cerrar una cuenta bancaria
    public void cerrarCuenta(int idCuenta)
            throws BancoException {

        if (idCuenta <= 0) {
            throw new BancoException(
                    "La cuenta seleccionada no es válida."
            );
        }

        try {

            boolean cerrada = cuentaDAO.cerrar(idCuenta);

            if (!cerrada) {
                throw new BancoException(
                        "No puede cerrarse la cuenta: "
                        + "tiene saldo distinto de cero "
                        + "o ya estaba cerrada."
                );
            }

        } catch (SQLException e) {

            throw new BancoException(
                    ErrorSqlUtil.traducir(e), e
            );
        }
    }

}
