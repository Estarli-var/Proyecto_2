/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.utn.banco.modelo;

/**
 *
 * @author Aaron Diaz
 */
public class ResultadoOperacion {
    
    private final ResultadoTipo Tipo;
    private final String Mensaje;
    
    public ResultadoOperacion(ResultadoTipo Tipo, String Mensaje) {
        this.Tipo = Tipo;
        this.Mensaje = Mensaje;
    }

    public ResultadoTipo getTipo() {
        return Tipo;
    }

    public String getMensaje() {
        return Mensaje;
    }
    
    public boolean EsAplicado() {
        return Tipo == ResultadoTipo.APLICADO;
    }
    
    
}
