/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.utn.banco.dto;

/**
 *
 * @author estar
 */
public class ClienteComboDTO {

    private final int idCliente;
    private final String identificacion;
    private final String nombre;

    public ClienteComboDTO(
            int idCliente,
            String identificacion,
            String nombre) {

        this.idCliente = idCliente;
        this.identificacion = identificacion;
        this.nombre = nombre;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return identificacion + " - " + nombre;
    }
}