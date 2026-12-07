
package com.utn.banco.main;

import com.utn.banco.vista.PanelClientes;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class PruebaPanelClientes {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame ventana = new JFrame("Gestión de clientes");

            ventana.setDefaultCloseOperation(
                    JFrame.DISPOSE_ON_CLOSE
            );

            ventana.setContentPane(new PanelClientes());

            ventana.setSize(1000, 750);
            ventana.setLocationRelativeTo(null);

            ventana.setVisible(true);
        });
    }
}
