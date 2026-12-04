/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.utn.banco.util;

import java.util.regex.Pattern;

/**
 *
 * @author Aaron Diaz
 */
public class ValidadorUtil {

    private static final Pattern CORREO = Pattern.compile("^[\\\\w.+-]+@[\\\\w-]+(\\\\.[\\\\w-]+)+$");

    private ValidadorUtil() {
    }
    
    public static boolean EsVacio(String valor) {
        return valor == null || valor.trim().isEmpty();
    }
    
    public static void ValidarObligatorio(String valor, String campo) throws BancoException {
        if (EsVacio(valor)) {
            throw new BancoException("El campo" + campo + "es OBLIGATORIO");         
        }
    }
    
    public static void ValidarLongitud(String valor, int max, String campo) throws BancoException {
        if (valor != null && valor.trim().length() > max) {
            throw new BancoException("El campo " + campo + " no puede superar los " + max 
                    + " caracteres.");
        }
    }
    
    public static void ValidarCorreo(String correo) throws BancoException {
        if (EsVacio(correo) || !CORREO.matcher(correo.trim()).matches()) {
            throw new BancoException("El correo electrónico no tiene un formato válido");
        }
    }
    
    public static void ValidarTexto(String valor, int max, String campo) throws BancoException {
        ValidarObligatorio(valor, campo);
        ValidarLongitud(valor, max, campo);
    }
}
