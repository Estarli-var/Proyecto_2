/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.utn.banco.main;
import com.utn.banco.vista.MenuPrincipal;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
/**
 *
 * @author estar
 */
public class AppMain {
        public static void main(String[] args) {

        // Configurar la apariencia Nimbus
        try {
            for (UIManager.LookAndFeelInfo info
                    : UIManager.getInstalledLookAndFeels()) {

                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }

        } catch (Exception e) {
            System.err.println(
                    "No se pudo activar Nimbus: " + e.getMessage()
            );
        }

        // Iniciar la interfaz gráfica
        SwingUtilities.invokeLater(() -> {
            MenuPrincipal menu = new MenuPrincipal();
            menu.setVisible(true);
        });
    }
}
