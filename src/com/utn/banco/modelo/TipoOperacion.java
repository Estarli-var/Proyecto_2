/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package com.utn.banco.modelo;

/**
 *
 * @author Aaron Diaz
 */
public enum TipoOperacion {
    DEPSOSITO("Depósito"),
    RETIRO("Retiro"),
    TRANSFERENCIA("Transferencia");
    
    private final String Etiqueta;
    
    TipoOperacion(String Etiqueta) {
        this.Etiqueta = Etiqueta;
    }

    public String getEtiqueta() {
        return Etiqueta;
    }

    @Override
    public String toString() {
        return Etiqueta;
    }
    
    
}
