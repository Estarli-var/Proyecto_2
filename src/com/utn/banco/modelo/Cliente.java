/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.utn.banco.modelo;

/**
 *
 * @author Aaron Diaz
 */
public class Cliente {
    private int IdCliente;
    private String Identificacion;
    private String Nombre;
    private String Telefono;
    private String Correo;
    
    public Cliente(){
        
    }
    
    public Cliente(int IdCliente, String Identificacion, String Nombre, String Telefono, String Correo) {
        this.IdCliente = IdCliente;
        this.Identificacion = Identificacion;
        this.Nombre = Nombre;
        this.Telefono = Telefono;
        this.Correo = Correo;
    }

    public int getIdCliente() {
        return IdCliente;
    }

    public String getIdentificacion() {
        return Identificacion;
    }

    public String getNombre() {
        return Nombre;
    }

    public String getTelefono() {
        return Telefono;
    }

    public String getCorreo() {
        return Correo;
    }

    public void setIdCliente(int IdCliente) {
        this.IdCliente = IdCliente;
    }

    public void setIdentificacion(String Identificacion) {
        this.Identificacion = Identificacion;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public void setTelefono(String Telefono) {
        this.Telefono = Telefono;
    }

    public void setCorreo(String Correo) {
        this.Correo = Correo;
    }

    @Override
    public String toString() {
        return Identificacion + " - " + Nombre;
    }
    
    
}
