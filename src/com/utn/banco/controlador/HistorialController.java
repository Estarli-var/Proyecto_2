/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.utn.banco.controlador;
import com.utn.banco.dao.CuentaDAO;
import com.utn.banco.dao.HistorialDAO;
import com.utn.banco.dto.CuentaComboDTO;
import com.utn.banco.modelo.Cuenta;
import com.utn.banco.modelo.Movimiento;
import com.utn.banco.util.BancoException;
import com.utn.banco.util.ErrorSqlUtil;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Aaron Diaz
 */
public class HistorialController {

    private final CuentaDAO cuentaDAO = new CuentaDAO();
    private final HistorialDAO historialDAO = new HistorialDAO();

    // Consultar cuentas disponibles para el ComboBox
    public List<CuentaComboDTO> listarCuentasParaCombo()
            throws BancoException {

        try {

            // Consultar las cuentas mediante el DAO
            List<Cuenta> cuentas = cuentaDAO.listar(null);

            // Preparar los DTO que utilizará la vista
            List<CuentaComboDTO> opciones = new ArrayList<>();

            // Agregar opción para consultar todos los movimientos
            opciones.add(CuentaComboDTO.todasLasCuentas());

            // Convertir las entidades Cuenta en DTO
            for (Cuenta cuenta : cuentas) {

                CuentaComboDTO dto = new CuentaComboDTO(
                        cuenta.getIdCuenta(),
                        cuenta.getNumeroCuenta(),
                        cuenta.getNombrePropietario(),
                        cuenta.getIdentificacionPropietario()
                );

                opciones.add(dto);
            }

            return opciones;

        } catch (SQLException e) {

            throw new BancoException(
                    ErrorSqlUtil.traducir(e), e
            );
        }
    }

    // Consultar movimientos generales o filtrados por cuenta
    public List<Movimiento> consultar(String numeroCuenta)
            throws BancoException {

        // Cadena vacía significa consultar todos los movimientos
        String filtro = numeroCuenta == null
                ? ""
                : numeroCuenta.trim();

        try {

            return historialDAO.consultar(filtro);

        } catch (SQLException e) {

            throw new BancoException(
                    ErrorSqlUtil.traducir(e), e
            );
        }
    }
}

