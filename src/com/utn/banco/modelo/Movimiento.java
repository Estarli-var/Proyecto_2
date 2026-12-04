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
public class Movimiento {

    private int IdMovimiento;
    private LocalDateTime Fecha;
    private String Tipo;
    private String Origen;
    private String Destino;
    private BigDecimal Monto;
    private String Estado;
    private String Detalle;

    public Movimiento() {
    }

    public int getIdMovimiento() {
        return IdMovimiento;
    }

    public LocalDateTime getFecha() {
        return Fecha;
    }

    public String getTipo() {
        return Tipo;
    }

    public String getOrigen() {
        return Origen;
    }

    public String getDestino() {
        return Destino;
    }

    public BigDecimal getMonto() {
        return Monto;
    }

    public String getEstado() {
        return Estado;
    }

    public String getDetalle() {
        return Detalle;
    }

    public void setIdMovimiento(int IdMovimiento) {
        this.IdMovimiento = IdMovimiento;
    }

    public void setFecha(LocalDateTime Fecha) {
        this.Fecha = Fecha;
    }

    public void setTipo(String Tipo) {
        this.Tipo = Tipo;
    }

    public void setOrigen(String Origen) {
        this.Origen = Origen;
    }

    public void setDestino(String Destino) {
        this.Destino = Destino;
    }

    public void setMonto(BigDecimal Monto) {
        this.Monto = Monto;
    }

    public void setEstado(String Estado) {
        this.Estado = Estado;
    }

    public void setDetalle(String Detalle) {
        this.Detalle = Detalle;
    }
}
