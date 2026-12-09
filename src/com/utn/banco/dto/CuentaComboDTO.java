/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.utn.banco.dto;

/**
 *
 * @author estar
 */
public class CuentaComboDTO {

    private final Integer idCuenta;
    private final String numeroCuenta;
    private final String nombrePropietario;
    private final String identificacionPropietario;

    // Constructor para cuentas reales
    public CuentaComboDTO(
            int idCuenta,
            String numeroCuenta,
            String nombrePropietario,
            String identificacionPropietario) {

        this.idCuenta = idCuenta;
        this.numeroCuenta = numeroCuenta;
        this.nombrePropietario = nombrePropietario;
        this.identificacionPropietario = identificacionPropietario;
    }

    // Constructor privado para la opción general
    private CuentaComboDTO() {
        this.idCuenta = null;
        this.numeroCuenta = null;
        this.nombrePropietario = null;
        this.identificacionPropietario = null;
    }

    // Crear opción para consultar todas las cuentas
    public static CuentaComboDTO todasLasCuentas() {
        return new CuentaComboDTO();
    }

    public Integer getIdCuenta() {
        return idCuenta;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getNombrePropietario() {
        return nombrePropietario;
    }

    public String getIdentificacionPropietario() {
        return identificacionPropietario;
    }

    public boolean esTodasLasCuentas() {
        return idCuenta == null;
    }

    @Override
    public String toString() {

        if (esTodasLasCuentas()) {
            return "(Todas las cuentas)";
        }

        return numeroCuenta + " - " + nombrePropietario;
    }
}
