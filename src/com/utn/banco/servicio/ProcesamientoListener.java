/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.utn.banco.servicio;
import com.utn.banco.modelo.SolicitudOperacion;
/**
 *
 * @author Aaron Diaz
 */
public interface ProcesamientoListener {
    void SolicitudActualizada(SolicitudOperacion Tipo);
    void ProcesamientoTerminado();
}
