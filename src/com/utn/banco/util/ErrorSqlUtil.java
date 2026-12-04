/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.utn.banco.util;
import java.sql.SQLException;
/**
 *
 * @author Aaron Diaz
 */
public class ErrorSqlUtil {
    private ErrorSqlUtil() {
        
    }
    
    public static String traducir(SQLException e) {
        
        switch (e.getErrorCode()) {
            case 1062:
                return "Ya existe un cliente con esa identificacion.";
            case 1451:
                return "El cliente tiene cuentas asociadas y no puede eliminarse.";
            case 1205:
                return "No se pudo obtener el bloqueo de la cuenta a tiempo.";
            case 1213:
                return "La transacción fue cancelada por un interbloqueo";
            case 4025:
            
            case 3819:
            return "La operacion violara una restriccion de la base de datos";
            
            default:
                e.printStackTrace();
                return "Error técnico: no se pudo completar la operación.";
        }        
    }
}
