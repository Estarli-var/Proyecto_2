/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.utn.banco.vista;

import com.utn.banco.modelo.Movimiento;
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
public class MovimientoTableModel extends AbstractTableModel {

    private final String[] columnas = {
        "ID",
        "Fecha",
        "Tipo",
        "Cuenta origen",
        "Cuenta destino",
        "Monto",
        "Estado",
        "Detalle"
    };

    private List<Movimiento> datos = new ArrayList<>();

    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    @Override
    public int getRowCount() {
        return datos.size();
    }

    @Override
    public int getColumnCount() {
        return columnas.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnas[column];
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {

        switch (columnIndex) {

            case 0:
                return Integer.class;

            case 5:
                return BigDecimal.class;

            default:
                return String.class;
        }
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {

        Movimiento movimiento = datos.get(rowIndex);

        switch (columnIndex) {

            case 0:
                return movimiento.getIdMovimiento();

            case 1:
                LocalDateTime fecha = movimiento.getFecha();

                return fecha == null
                        ? "—"
                        : fecha.format(FORMATO_FECHA);

            case 2:
                return movimiento.getTipo();

            case 3:
                return movimiento.getOrigen();

            case 4:
                return movimiento.getDestino();

            case 5:
                return movimiento.getMonto();

            case 6:
                return movimiento.getEstado();

            case 7:
                return movimiento.getDetalle();

            default:
                return null;
        }
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }

    // Actualizar los movimientos de la tabla
    public void setDatos(List<Movimiento> datos) {

        if (datos == null) {
            this.datos = new ArrayList<>();
        } else {
            this.datos = new ArrayList<>(datos);
        }

        fireTableDataChanged();
    }

    // Obtener el movimiento correspondiente a una fila
    public Movimiento getMovimientoAt(int rowIndex) {
        return datos.get(rowIndex);
    }
}
