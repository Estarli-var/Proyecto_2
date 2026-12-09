/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.utn.banco.vista;

import com.utn.banco.controlador.CuentaController;
import com.utn.banco.dto.ClienteComboDTO;
import com.utn.banco.util.BancoException;
import java.awt.Component;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;
import javax.swing.JOptionPane;
/**
 *
 * @author estar
 */
public class PanelCuentas extends javax.swing.JPanel {
    private final CuentaController controlador = new CuentaController();
    private boolean cargandoCombos = false;
    private final CuentaTableModel modeloTabla = new CuentaTableModel();
    /**
     * Creates new form PanelCuentas
     */
    public PanelCuentas() {
        initComponents();
        configurarTabla();  
        cargarClientes();
        recargar();
    }
    private void cargarCuentas(Integer idCliente) {

    try {

        modeloTabla.setDatos(
                controlador.listar(idCliente)
        );

        tblCuentas.clearSelection();

        btnCerrarCuenta.setEnabled(false);

    } catch (BancoException e) {

        modeloTabla.setDatos(
                java.util.Collections.emptyList()
        );

        JOptionPane.showMessageDialog(
                this,
                "No se pudieron consultar las cuentas.\n"
                + e.getMessage(),
                "Error de consulta",
                JOptionPane.ERROR_MESSAGE
        );
    }
}

    private void configurarTabla() {

        tblCuentas.setModel(modeloTabla);

        tblCuentas.setSelectionMode(
                javax.swing.ListSelectionModel.SINGLE_SELECTION
        );

        tblCuentas.setAutoCreateRowSorter(true);

        tblCuentas.setFillsViewportHeight(true);

        // Habilitar cerrar cuenta al seleccionar una fila
        tblCuentas.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                btnCerrarCuenta.setEnabled(
                        tblCuentas.getSelectedRow() != -1
                );
            }
        });
    }
    private void cargarClientes() {

        cargandoCombos = true;

        try {

            // Limpiar los combos
            cmbCliente.removeAllItems();
            cmbFiltroCliente.removeAllItems();

            // Personalizar la opción de todos los clientes
            cmbFiltroCliente.setRenderer(new DefaultListCellRenderer() {

                @Override
                public Component getListCellRendererComponent(
                        JList<?> list,
                        Object value,
                        int index,
                        boolean isSelected,
                        boolean cellHasFocus) {

                    super.getListCellRendererComponent(
                            list,
                            value,
                            index,
                            isSelected,
                            cellHasFocus
                    );

                    setText(value == null
                            ? "(Todos los clientes)"
                            : value.toString());

                    return this;
                }
            });

            // Primera opción: consultar todas las cuentas
            cmbFiltroCliente.addItem(null);

            // Obtener clientes mediante el controlador
            java.util.List<ClienteComboDTO> clientes =
                    controlador.listarClientesParaCombo();

            // Llenar los combos
            for (ClienteComboDTO cliente : clientes) {

                cmbCliente.addItem(cliente);

                cmbFiltroCliente.addItem(cliente);
            }

            // No seleccionar automáticamente un propietario
            cmbCliente.setSelectedIndex(-1);

            // Mostrar todas las cuentas inicialmente
            cmbFiltroCliente.setSelectedIndex(0);

            if (clientes.isEmpty()) {
                lblResultado.setText(
                        "No hay clientes registrados."
                );
            }

        } catch (BancoException e) {

            lblResultado.setText(
                    "Error al cargar los clientes."
            );

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudieron cargar los clientes.\n"
                    + e.getMessage(),
                    "Error de consulta",
                    JOptionPane.ERROR_MESSAGE
            );

        } finally {

            cargandoCombos = false;
        }
    }

    public void recargar() {

            ClienteComboDTO seleccionado =
            (ClienteComboDTO) cmbFiltroCliente.getSelectedItem();

    Integer idCliente = seleccionado == null
            ? null
            : seleccionado.getIdCliente();

    cargarCuentas(idCliente);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCabecera = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        pnlCrearCuenta = new javax.swing.JPanel();
        btnCrearCuenta = new javax.swing.JButton();
        cmbCliente = new javax.swing.JComboBox<>();
        lblCliente = new javax.swing.JLabel();
        lblResultado = new javax.swing.JLabel();
        pnlConsulta = new javax.swing.JPanel();
        lblFiltroCliente = new javax.swing.JLabel();
        cmbFiltroCliente = new javax.swing.JComboBox<>();
        scrCuentas = new javax.swing.JScrollPane();
        tblCuentas = new javax.swing.JTable();
        btnCerrarCuenta = new javax.swing.JButton();

        setBackground(new java.awt.Color(240, 243, 246));

        pnlCabecera.setBackground(new java.awt.Color(15, 61, 107));

        lblTitulo.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/utn/banco/icono/banca-en-linea.png"))); // NOI18N
        lblTitulo.setText("Gestión de cuentas bancarias");
        lblTitulo.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        lblTitulo.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);

        jLabel1.setText("Sistema de gestión de cuentas - Módulo de administración");

        javax.swing.GroupLayout pnlCabeceraLayout = new javax.swing.GroupLayout(pnlCabecera);
        pnlCabecera.setLayout(pnlCabeceraLayout);
        pnlCabeceraLayout.setHorizontalGroup(
            pnlCabeceraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCabeceraLayout.createSequentialGroup()
                .addGroup(pnlCabeceraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo)
                    .addComponent(jLabel1))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        pnlCabeceraLayout.setVerticalGroup(
            pnlCabeceraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCabeceraLayout.createSequentialGroup()
                .addComponent(lblTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addContainerGap())
        );

        pnlCrearCuenta.setBackground(new java.awt.Color(240, 245, 252));
        pnlCrearCuenta.setBorder(javax.swing.BorderFactory.createTitledBorder(new javax.swing.border.LineBorder(new java.awt.Color(102, 102, 102), 1, true), "Crear cuenta bancaria", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 14), new java.awt.Color(15, 61, 107))); // NOI18N

        btnCrearCuenta.setBackground(new java.awt.Color(30, 96, 145));
        btnCrearCuenta.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnCrearCuenta.setText("+ Crear cuenta");
        btnCrearCuenta.addActionListener(this::btnCrearCuentaActionPerformed);

        cmbCliente.setToolTipText("");

        lblCliente.setBackground(new java.awt.Color(25, 30, 40));
        lblCliente.setForeground(new java.awt.Color(25, 30, 40));
        lblCliente.setText("Cliente propietario:");

        lblResultado.setBackground(new java.awt.Color(25, 30, 40));
        lblResultado.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblResultado.setForeground(new java.awt.Color(25, 30, 40));
        lblResultado.setText("Listo para gestionar cuentas.");

        javax.swing.GroupLayout pnlCrearCuentaLayout = new javax.swing.GroupLayout(pnlCrearCuenta);
        pnlCrearCuenta.setLayout(pnlCrearCuentaLayout);
        pnlCrearCuentaLayout.setHorizontalGroup(
            pnlCrearCuentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCrearCuentaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlCrearCuentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlCrearCuentaLayout.createSequentialGroup()
                        .addComponent(lblCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(cmbCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnCrearCuenta, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblResultado))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlCrearCuentaLayout.setVerticalGroup(
            pnlCrearCuentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCrearCuentaLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(pnlCrearCuentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCrearCuenta))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 11, Short.MAX_VALUE)
                .addComponent(lblResultado))
        );

        pnlConsulta.setBackground(new java.awt.Color(240, 245, 252));
        pnlConsulta.setBorder(javax.swing.BorderFactory.createTitledBorder(new javax.swing.border.LineBorder(new java.awt.Color(102, 102, 102), 1, true), "Consultar cuentas", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 14), new java.awt.Color(15, 61, 107))); // NOI18N

        lblFiltroCliente.setBackground(new java.awt.Color(25, 30, 40));
        lblFiltroCliente.setForeground(new java.awt.Color(25, 30, 40));
        lblFiltroCliente.setText("Filtrar por cliente:");

        cmbFiltroCliente.addActionListener(this::cmbFiltroClienteActionPerformed);

        scrCuentas.setBackground(new java.awt.Color(15, 61, 107));

        tblCuentas.setBackground(new java.awt.Color(255, 255, 255));
        tblCuentas.setForeground(new java.awt.Color(25, 30, 40));
        tblCuentas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Número de cuenta", "Propietario ", "Saldo", "Fecha de apertura", "Estado"
            }
        ));
        tblCuentas.setSelectionBackground(new java.awt.Color(215, 232, 250));
        tblCuentas.setShowGrid(false);
        scrCuentas.setViewportView(tblCuentas);

        btnCerrarCuenta.setBackground(new java.awt.Color(180, 75, 20));
        btnCerrarCuenta.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnCerrarCuenta.setText("Cerrar cuenta");
        btnCerrarCuenta.setEnabled(false);
        btnCerrarCuenta.addActionListener(this::btnCerrarCuentaActionPerformed);

        javax.swing.GroupLayout pnlConsultaLayout = new javax.swing.GroupLayout(pnlConsulta);
        pnlConsulta.setLayout(pnlConsultaLayout);
        pnlConsultaLayout.setHorizontalGroup(
            pnlConsultaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlConsultaLayout.createSequentialGroup()
                .addComponent(btnCerrarCuenta)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(pnlConsultaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlConsultaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scrCuentas, javax.swing.GroupLayout.DEFAULT_SIZE, 677, Short.MAX_VALUE)
                    .addGroup(pnlConsultaLayout.createSequentialGroup()
                        .addComponent(lblFiltroCliente)
                        .addGap(26, 26, 26)
                        .addComponent(cmbFiltroCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnlConsultaLayout.setVerticalGroup(
            pnlConsultaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlConsultaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlConsultaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFiltroCliente)
                    .addComponent(cmbFiltroCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(scrCuentas, javax.swing.GroupLayout.DEFAULT_SIZE, 142, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnCerrarCuenta))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlCabecera, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlCrearCuenta, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlConsulta, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlCabecera, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(pnlCrearCuenta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pnlConsulta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cmbFiltroClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbFiltroClienteActionPerformed
        // TODO add your handling code here:
 // Evitar ejecutar el evento durante la carga inicial
        if (cargandoCombos) {
            return;
        }

        // Obtener el cliente seleccionado
        ClienteComboDTO seleccionado =
                (ClienteComboDTO) cmbFiltroCliente.getSelectedItem();

        if (seleccionado == null) {

            // Consultar todas las cuentas
            cargarCuentas(null);

            lblResultado.setText(
                    "Mostrando todas las cuentas."
            );

        } else {

            // Consultar únicamente las cuentas del cliente
            cargarCuentas(seleccionado.getIdCliente());

            lblResultado.setText(
                    "Filtrando cuentas de: "
                    + seleccionado.getNombre()
            );
        }  
    }//GEN-LAST:event_cmbFiltroClienteActionPerformed

    private void btnCrearCuentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearCuentaActionPerformed
        // TODO add your handling code here:
                ClienteComboDTO seleccionado = (ClienteComboDTO) cmbCliente.getSelectedItem();
        // Comprobar que exista un cliente seleccionado
        if (seleccionado == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe seleccionar un cliente propietario.",
                    "Atención",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // Confirmar la operación
        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Desea crear una cuenta bancaria para:\n\n"
                + seleccionado.toString() + "?",
                "Confirmar creación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            // Solicitar creación al controlador
            int idCuenta = controlador.crearCuenta(
                    seleccionado.getIdCliente()
            );

            lblResultado.setText(
                    "Cuenta creada correctamente. ID: " + idCuenta
            );

            JOptionPane.showMessageDialog(
                    this,
                    "La cuenta bancaria se creó correctamente.\n"
                    + "Identificador generado: " + idCuenta,
                    "Operación exitosa",
                    JOptionPane.INFORMATION_MESSAGE
            );

            // Seleccionar al propietario en el filtro
            cargandoCombos = true;

            try {
                cmbFiltroCliente.setSelectedItem(seleccionado);
            } finally {
                cargandoCombos = false;
            }

            // Actualizar la tabla con las cuentas del propietario
            cargarCuentas(seleccionado.getIdCliente());

            // Limpiar selección del propietario para otra operación
            cmbCliente.setSelectedIndex(-1);

        } catch (BancoException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo crear la cuenta.\n"
                    + e.getMessage(),
                    "Error al crear cuenta",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_btnCrearCuentaActionPerformed

    private void btnCerrarCuentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarCuentaActionPerformed
        // TODO add your handling code here:
        int filaVista = tblCuentas.getSelectedRow();
        if (filaVista == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Debe seleccionar una cuenta.",
                    "Atención",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // Convertir la fila visual a la fila del modelo
        int filaModelo =
                tblCuentas.convertRowIndexToModel(filaVista);
        // Obtener información sin acceder directamente a Cuenta
        int idCuenta = (Integer) modeloTabla.getValueAt(
                filaModelo, 0
        );

        String numeroCuenta = String.valueOf(
                modeloTabla.getValueAt(filaModelo, 1)
        );

        // Confirmar cierre
        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de cerrar esta cuenta?\n\n"
                + "Número de cuenta: " + numeroCuenta
                + "\nID: " + idCuenta
                + "\n\nEsta operación no se puede deshacer.",
                "Confirmar cierre",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            // Solicitar cierre al controlador
            controlador.cerrarCuenta(idCuenta);

            lblResultado.setText(
                    "La cuenta " + numeroCuenta
                    + " fue cerrada correctamente."
            );

            JOptionPane.showMessageDialog(
                    this,
                    "La cuenta se cerró correctamente.",
                    "Operación exitosa",
                    JOptionPane.INFORMATION_MESSAGE
            );

            // Actualizar manteniendo el filtro actual
            recargar();

        } catch (BancoException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo cerrar la cuenta.\n"
                    + e.getMessage(),
                    "Error al cerrar cuenta",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_btnCerrarCuentaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrarCuenta;
    private javax.swing.JButton btnCrearCuenta;
    private javax.swing.JComboBox<ClienteComboDTO> cmbCliente;
    private javax.swing.JComboBox<ClienteComboDTO> cmbFiltroCliente;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JLabel lblFiltroCliente;
    private javax.swing.JLabel lblResultado;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlCabecera;
    private javax.swing.JPanel pnlConsulta;
    private javax.swing.JPanel pnlCrearCuenta;
    private javax.swing.JScrollPane scrCuentas;
    private javax.swing.JTable tblCuentas;
    // End of variables declaration//GEN-END:variables
}
