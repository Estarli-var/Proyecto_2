/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.utn.banco.servicio;
import com.utn.banco.modelo.ResultadoOperacion;
import com.utn.banco.modelo.ResultadoTipo;
import com.utn.banco.modelo.SolicitudOperacion;
import java.math.BigDecimal;
/**
 *
 * @author Aaron Diaz
 */
public class BancoService {
    
    public static final BigDecimal MAX_SALDO = new BigDecimal("9999999999999.99");
    
    public ResultadoOperacion EjecutarOperacion(SolicitudOperacion sol, boolean simularError) {
        return new ResultadoOperacion(ResultadoTipo.APLICADO, "Operacion simulada.");
    }
}
