/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.utn.banco.controlador;

import com.utn.banco.dao.ClienteDAO;
import com.utn.banco.modelo.Cliente;
import com.utn.banco.util.BancoException;
import com.utn.banco.util.ErrorSqlUtil;
import com.utn.banco.util.ValidadorUtil;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Aaron Diaz
 */
public class ClienteController {
    private final ClienteDAO dao = new ClienteDAO();

    // Consultar clientes
        public List<Cliente> listar(String Filtro) throws BancoException {

            try {

                return dao.listar(Filtro);

            } catch (SQLException e) {

                throw new BancoException(
                        ErrorSqlUtil.traducir(e), e
                );
            }
        }

    // para Registrar un cliente
    public void Registrar(Cliente Cliente) throws BancoException {

        Validar(Cliente);

        try {

            if (dao.existeIdentificacion(
                    Cliente.getIdentificacion(), null)) {

                throw new BancoException(
                        "Ya existe un cliente con esa identificación.");
            }

            dao.insertar(Cliente);

        } catch (SQLException e) {
            throw new BancoException(ErrorSqlUtil.traducir(e), e);
        }
    }

    // para Modificar un cliente
    public void Modificar(Cliente Cliente) throws BancoException {

        Validar(Cliente);

        if (Cliente.getIdCliente() <= 0) {
            throw new BancoException(
                    "Debe seleccionar un cliente para modificar.");
        }

        try {

            if (dao.existeIdentificacion(
                    Cliente.getIdentificacion(),
                    Cliente.getIdCliente())) {

                throw new BancoException(
                        "Ya existe un cliente con esa identificación.");
            }

            dao.actualizar(Cliente);

        } catch (SQLException e) {
            throw new BancoException(ErrorSqlUtil.traducir(e), e);
        }
    }

    // para Eliminar un cliente
    public void Eliminar(int IdCliente) throws BancoException {

        if (IdCliente <= 0) {
            throw new BancoException(
                    "Debe seleccionar un cliente para eliminar.");
        }

        try {

            if (dao.contarCuentas(IdCliente) > 0) {

                throw new BancoException(
                        "El cliente tiene cuentas asociadas "
                        + "y no puede eliminarse.");
            }

            dao.eliminar(IdCliente);

        } catch (SQLException e) {
            throw new BancoException(ErrorSqlUtil.traducir(e), e);
        }
    }

    // para Validar los datos del cliente
    private void Validar(Cliente Clien) throws BancoException {

        ValidadorUtil.ValidarTexto(
                Clien.getIdentificacion(), 20, "identificación");

        ValidadorUtil.ValidarTexto(
                Clien.getNombre(), 120, "nombre");

        ValidadorUtil.ValidarTexto(
                Clien.getTelefono(), 20, "teléfono");

        ValidadorUtil.ValidarTexto(
                Clien.getCorreo(), 120, "correo");

        ValidadorUtil.ValidarCorreo(Clien.getCorreo());
    }
}
