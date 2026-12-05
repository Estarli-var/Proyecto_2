/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.utn.banco.modelo;
import java.math.BigDecimal;
/**
 *
 * @author Aaron Diaz
 */
public class SolicitudOperacion {

    private final int Id;
    private final TipoOperacion Tipo;
    private final Integer IdOrigen;
    private final Integer IdDestino;
    private final String TextoOrigen;
    private final String TextoDestino;
    private final BigDecimal Monto;
    
    private volatile EstadoSolicitud Estado;
    private volatile String Resultado;
    private volatile String Hilo;
    
    public SolicitudOperacion(int Id, TipoOperacion Tipo, Integer IdOrigen, Integer IdDestino,
                              String TextoOrigen, String TextoDestino, BigDecimal Monto) {
        this.Id = Id;
        this.Tipo = Tipo;
        this.IdOrigen = IdOrigen;
        this.IdDestino = IdDestino;
        this.TextoOrigen = TextoOrigen;
        this.TextoDestino = TextoDestino;
        this.Monto = Monto;
        this.Estado = EstadoSolicitud.PENDIENTE;
        this.Resultado = "";
        this.Hilo = "—";
    }

    public int getId() {
        return Id;
    }

    public TipoOperacion getTipo() {
        return Tipo;
    }

    public Integer getIdOrigen() {
        return IdOrigen;
    }

    public Integer getIdDestino() {
        return IdDestino;
    }

    public String getTextoOrigen() {
        return TextoOrigen;
    }

    public String getTextoDestino() {
        return TextoDestino;
    }

    public BigDecimal getMonto() {
        return Monto;
    }

    public EstadoSolicitud getEstado() {
        return Estado;
    }

    public String getResultado() {
        return Resultado;
    }

    public String getHilo() {
        return Hilo;
    }

    public void setEstado(EstadoSolicitud Estado) {
        this.Estado = Estado;
    }

    public void setResultado(String Resultado) {
        this.Resultado = Resultado;
    }

    public void setHilo(String Hilo) {
        this.Hilo = Hilo;
    }
    
    
}
