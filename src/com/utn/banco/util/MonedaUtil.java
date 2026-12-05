/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.utn.banco.util;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
/**
 *
 * @author Aaron Diaz
 */
public class MonedaUtil {
    private static final String SIMBOLO = "\u20A1";
    
    private MonedaUtil(){    
    }
    
    public static String formatear(BigDecimal Monto) {
        if (Monto == null) {
            return "";
        }
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols();
        simbolos.setGroupingSeparator('.');
        simbolos.setDecimalSeparator(',');
        DecimalFormat formato = new DecimalFormat("#,##0.00", simbolos);
        return SIMBOLO + formato.format(Monto);
    }  

 public static BigDecimal parsear(String Texto) throws BancoException {
        if (ValidadorUtil.EsVacio(Texto)) {
            throw new BancoException("El monto es obligatorio.");
        }
        String limpio = Texto.trim();

        if (limpio.startsWith("-")) {
            throw new BancoException("El monto no puede ser negativo.");
        }
        if (!limpio.matches("\\d+([.,]\\d+)?")) {
            throw new BancoException("El monto debe ser un número válido, por ejemplo 15000 o 15000,50.");
        }

        BigDecimal monto = new BigDecimal(limpio.replace(',', '.'));
        if (monto.scale() > 2) {
            throw new BancoException("El monto no puede tener más de 2 decimales.");
        }
        return monto.setScale(2);
    }
}
