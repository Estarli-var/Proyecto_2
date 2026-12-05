/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.utn.banco.controlador;
import com.utn.banco.modelo.Cliente;
import com.utn.banco.util.BancoException;
import com.utn.banco.util.ValidadorUtil;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Aaron Diaz
 */
public class ClienteController {
    
    public List<Cliente> listar(String Filtro) {
        List<Cliente> Lista = new ArrayList<>();
        Lista.add(new Cliente(1, "1001", "Cliente de prueba A", "8888-0001", "a@prueba.com"));
        Lista.add(new Cliente(2, "1002", "Cliente de prueba B", "8888-0002", "b@prueba.com"));
        return Lista;
    }
    
    public void Registrar(Cliente Cliente) throws BancoException {
        Validar(Cliente);
    }
  
    public void Modificar(Cliente Cliente) throws BancoException {
        Validar(Cliente);
    }
    
    public void Eliminar(int IdCliente) throws BancoException {
        
    }
    
    private void Validar(Cliente Clien) throws BancoException {
        ValidadorUtil.ValidarTexto(Clien.getIdentificacion(), 20, "identificación");
        ValidadorUtil.ValidarTexto(Clien.getNombre(), 120, "nombre");
        ValidadorUtil.ValidarTexto(Clien.getTelefono(), 20, "teléfono");
        ValidadorUtil.ValidarTexto(Clien.getCorreo(), 120, "correo");
        ValidadorUtil.ValidarCorreo(Clien.getCorreo());    
    }

}
