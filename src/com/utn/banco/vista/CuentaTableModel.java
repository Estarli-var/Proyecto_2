/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.utn.banco.vista;

import com.utn.banco.modelo.Cuenta;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author estar
 */
public class CuentaTableModel extends AbstractTableModel {

    // para Nombres de las columnas
    private final String[] columnas = {
        "ID Cuenta",
        "Número de cuenta",
        "Propietario",
        "Saldo",
        "Fecha de apertura",
        "Estado"
    };

    // para Lista que almacena las cuentas
    private List<Cuenta> datos = new ArrayList<>();

    // para Formato para mostrar fecha y hora
    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    // para Obtener cantidad de filas
    @Override
    public int getRowCount() {
        return datos.size();
    }

    // para Obtener cantidad de columnas
    @Override
    public int getColumnCount() {
        return columnas.length;
    }

    // para Obtener nombre de cada columna
    @Override
    public String getColumnName(int column) {
        return columnas[column];
    }

    // para Definir el tipo de dato de cada columna
    @Override
    public Class<?> getColumnClass(int columnIndex) {

        switch (columnIndex) {

            case 0:
                return Integer.class;

            case 3:
                return BigDecimal.class;

            default:
                return String.class;
        }
    }

    // Obtener el valor de una celda
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {

        Cuenta cuenta = datos.get(rowIndex);

        switch (columnIndex) {

            case 0:
                return cuenta.getIdCuenta();

            case 1:
                return cuenta.getNumeroCuenta();

            case 2:
                return obtenerPropietario(cuenta);

            case 3:
                return cuenta.getSaldo();

            case 4:
                LocalDateTime fecha = cuenta.getFechaApertura();

                return fecha == null
                        ? "—"
                        : fecha.format(FORMATO_FECHA);

            case 5:
                return cuenta.getEstado();

            default:
                return null;
        }
    }

// para Construir el nombre del propietario
    private String obtenerPropietario(Cuenta cuenta) {
        String nombre = cuenta.getNombrePropietario();
        String identificacion = cuenta.getIdentificacionPropietario();

        nombre = (nombre != null && !nombre.isBlank()) ? nombre.trim() : null;
        identificacion = (identificacion != null && !identificacion.isBlank()) ? identificacion.trim() : null;

        if (nombre == null && identificacion == null) {
            return "—";
        }

        if (nombre == null) {
            return identificacion;
        }

        if (identificacion == null) {
            return nombre;
        }

        return nombre + " (" + identificacion + ")";
    }
    
    // para que Las celdas no puedan editarse directamente
    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }

    // para Actualizar los datos de la tabla
    public void setDatos(List<Cuenta> datos) {

        if (datos == null) {
            this.datos = new ArrayList<>();
        } else {
            this.datos = new ArrayList<>(datos);
        }

        fireTableDataChanged();
    }

    // para Obtener la cuenta correspondiente a una fila
    public Cuenta getCuentaAt(int rowIndex) {
        return datos.get(rowIndex);
    }
}
