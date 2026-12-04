/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.utn.banco.modelo;
import java.math.BigDecimal;
import java.time.LocalDateTime;
/**
 *
 * @author Aaron Diaz
 */
public class Cuenta {
    
    private int IdCuenta;
    private int IdCliente;
    private String NumeroCuenta;
    private BigDecimal Saldo;
    private LocalDateTime FechaApertura;
    private String Estado;
    
    private String nombrePropietario;
    private String identificacionPropietario;
    public Cuenta(){
    }

    public int getIdCuenta() {
        return IdCuenta;
    }

    public int getIdCliente() {
        return IdCliente;
    }

    public String getNumeroCuenta() {
        return NumeroCuenta;
    }

    public BigDecimal getSaldo() {
        return Saldo;
    }

    public LocalDateTime getFechaApertura() {
        return FechaApertura;
    }

    public String getEstado() {
        return Estado;
    }

    public String getNombrePropietario() {
        return nombrePropietario;
    }

    public String getIdentificacionPropietario() {
        return identificacionPropietario;
    }

    public void setIdCuenta(int IdCuenta) {
        this.IdCuenta = IdCuenta;
    }

    public void setIdCliente(int IdCliente) {
        this.IdCliente = IdCliente;
    }

    public void setNumeroCuenta(String NumeroCuenta) {
        this.NumeroCuenta = NumeroCuenta;
    }

    public void setSaldo(BigDecimal Saldo) {
        this.Saldo = Saldo;
    }

    public void setFechaApertura(LocalDateTime FechaApertura) {
        this.FechaApertura = FechaApertura;
    }

    public void setEstado(String Estado) {
        this.Estado = Estado;
    }

    public void setNombrePropietario(String nombrePropietario) {
        this.nombrePropietario = nombrePropietario;
    }

    public void setIdentificacionPropietario(String identificacionPropietario) {
        this.identificacionPropietario = identificacionPropietario;
    }

    @Override
    public String toString() {
        String Texto = NumeroCuenta + " - " + nombrePropietario;
        if ("CERRADA".equals(Estado)) {
            Texto += " [CERRADA]";
        }
        return Texto;
    }

    
    
    
}
