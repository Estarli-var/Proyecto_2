
package com.utn.banco.vista;

import com.utn.banco.modelo.EstadoSolicitud;
import com.utn.banco.modelo.SolicitudOperacion;
import com.utn.banco.util.MonedaUtil;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
/**
 *
 * @author Aaron Diaz
 */
public class SolicitudTableModel extends AbstractTableModel {

    private static final String[] COLUMNAS = {
        "ID", "Operación", "Origen", "Destino", "Monto", "Estado","Resultado", "Hilo"};
    
    private static final List<SolicitudOperacion> Solici = new ArrayList<>();
    
    @Override
    public int getRowCount() {
        return Solici.size();
    }

    @Override
    public int getColumnCount() {
        return COLUMNAS.length;
    }

    @Override
    public String getColumnName(int Columna) {
        return COLUMNAS[Columna];
    }

    @Override
    public Object getValueAt(int Fila, int Columna) {
        SolicitudOperacion s = Solici.get(Fila);
        switch (Columna) {
            case 0: return s.getId();
            case 1: return s.getTipo();
            case 2: return s.getTextoOrigen();
            case 3: return s.getTextoDestino();
            case 4: return MonedaUtil.formatear(s.getMonto());
            case 5: return s.getEstado();
            case 6: return s.getResultado();
            case 7: return s.getHilo();
            default: return null;
        }
    }   

    public void Agregar(SolicitudOperacion sol) {
            Solici.add(sol);
            int fila = Solici.size() - 1;
            fireTableRowsInserted(fila, fila);
        }

    public void Quitar(SolicitudOperacion sol) {
        int Fila = Solici.indexOf(sol);
        if (Fila >= 0) {
            Solici.remove(Fila);
            fireTableRowsDeleted(Fila, Fila);
        }
    }

    public void Actualizar(SolicitudOperacion sol) {
        int fila = Solici.indexOf(sol);
        if (fila >= 0) {
            fireTableRowsUpdated(fila, fila);
        }
    }

    public SolicitudOperacion getSolicitud(int Fila) {
        return Solici.get(Fila);
    }

    public int Contar(EstadoSolicitud Estado) {
        int Total = 0;
        for (SolicitudOperacion Soli : Solici) {
            if (Soli.getEstado() == Estado) {
                Total++;
            }
        }
        return Total;
    }
}
