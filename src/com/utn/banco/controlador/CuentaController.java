/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.utn.banco.controlador;
import com.utn.banco.modelo.Cliente;
import com.utn.banco.modelo.Cuenta;
import com.utn.banco.util.BancoException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
/**
 *
 * @author Aaron Diaz
 */
public class CuentaController {
    public List<Cliente> listarClientes() {
        List<Cliente> Lista = new ArrayList<>();
        Lista.add(new Cliente(1, "1001", "Cliente de prueba A", "8888-0001", "a@prueba.com"));
        Lista.add(new Cliente(2, "1002", "Cliente de prueba B", "8888-0002", "b@prueba.com"));
        return Lista;
    }
    
    /** ESQUELETO: dos cuentas de prueba. */
    public List<Cuenta> listar(Integer IdCliente) {
        List<Cuenta> Lista = new ArrayList<>();
        Lista.add(CuentaDePrueba(1, 1, "Cliente de prueba A"));
        Lista.add(CuentaDePrueba(2, 2, "Cliente de prueba B"));
        return Lista;
    }  
    
    public String crearCuenta(int IdCliente) throws BancoException {
        return UUID.randomUUID().toString();
    }
    
    private Cuenta CuentaDePrueba(int IdCuenta, int IdCliente, String Propietario) {
        Cuenta Cuen = new Cuenta();
        Cuen.setIdCuenta(IdCuenta);
        Cuen.setIdCliente(IdCliente);
        Cuen.setNumeroCuenta(UUID.randomUUID().toString());
        Cuen.setSaldo(new BigDecimal("0.00"));
        Cuen.setEstado("ACTIVA");
        Cuen.setNombrePropietario(Propietario);
        return Cuen;
    }

}
