/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.utn.banco.vista;
import com.utn.banco.modelo.Cliente;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
/**
 *
 * @author estar
 */
public class ClienteTableModel  extends AbstractTableModel {

    // para Nombres de las columnas
    private final String[] columnas = {
        "ID",
        "Identificación",
        "Nombre",
        "Teléfono",
        "Correo"
    };

    // para Lista que almacena los clientes
    private List<Cliente> datos = new ArrayList<>();

    // para Obtener la cantidad de filas
    @Override
    public int getRowCount() {
        return datos.size();
    }

    // para Obtener la cantidad de columnas
    @Override
    public int getColumnCount() {
        return columnas.length;
    }

    // para Obtener el nombre de cada columna
    @Override
    public String getColumnName(int column) {
        return columnas[column];
    }

    // para Obtener el valor de una celda
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {

        Cliente cliente = datos.get(rowIndex);

        switch (columnIndex) {

            case 0:
                return cliente.getIdCliente();

            case 1:
                return cliente.getIdentificacion();

            case 2:
                return cliente.getNombre();

            case 3:
                return cliente.getTelefono();

            case 4:
                return cliente.getCorreo();

            default:
                return null;
        }
    }

    // para Las celdas no se pueden editar directamente
    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }

    // para Actualizar los datos de la tabla
    public void setDatos(List<Cliente> datos) {

        if (datos == null) {
            this.datos = new ArrayList<>();
        } else {
            this.datos = new ArrayList<>(datos);
        }

        fireTableDataChanged();
    }

    // para Obtener el cliente correspondiente a una fila
    public Cliente getClienteAt(int rowIndex) {
        return datos.get(rowIndex);
    }
}