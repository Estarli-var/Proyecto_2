package com.utn.banco.vista;

import com.utn.banco.controlador.OperacionController;
import com.utn.banco.modelo.Cuenta;
import com.utn.banco.modelo.TipoOperacion;
import com.utn.banco.modelo.ResultadoOperacion;
import javax.swing.JOptionPane;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import com.utn.banco.modelo.EstadoSolicitud;
import com.utn.banco.modelo.SolicitudOperacion;
import com.utn.banco.servicio.ProcesamientoListener;
import com.utn.banco.util.BancoException;
import javax.swing.SwingUtilities;
/**
 *
 * @author Aaron Diaz
 */
public class PanelOperaciones extends javax.swing.JPanel implements Recargable {
    
    private final OperacionController Controlador = new OperacionController();
    private final SolicitudTableModel Modelo = new SolicitudTableModel();
    /**
     * Creates new form PanelOperaciones
     */
    
    public PanelOperaciones() {
        initComponents();
        ConfigurarTabla();
        cmbTipo.setModel(new DefaultComboBoxModel<>(TipoOperacion.values()));
        AjustarCamposSegunTipo();
        recargar();
        ActualizarResumen();
    }
    
    private void ConfigurarTabla() {
        tblSolicitudes.setModel(Modelo);
        
        int[] Ocultas = {6,3,2};
        
        for (int i : Ocultas) {
            tblSolicitudes.getColumnModel().removeColumn(tblSolicitudes.getColumnModel().getColumn(i));
        }
    }
    
    private void AjustarCamposSegunTipo() {
        TipoOperacion Tipo = (TipoOperacion) cmbTipo.getSelectedItem();
        boolean PideOrigen = Tipo != TipoOperacion.DEPOSITO;
        boolean PideDestino = Tipo != TipoOperacion.RETIRO;
        boolean EsTransferencia = Tipo == TipoOperacion.TRANSFERENCIA;
        
        lblOrigen.setVisible(PideOrigen);
        cmbOrigen.setVisible(PideOrigen);
        lblDestino.setVisible(PideDestino);
        cmbDestino.setVisible(PideDestino);
        
        chkSimularError.setEnabled(EsTransferencia);
        if (!EsTransferencia) {
            chkSimularError.setSelected(false);
        }
    }
    
    @Override
    public void recargar() {
        try {
            List<Cuenta> Cuentas = Controlador.ListarCuentas();
            cmbOrigen.setModel(new DefaultComboBoxModel<>(Cuentas.toArray(new Cuenta[0])));
            cmbDestino.setModel(new DefaultComboBoxModel<>(Cuentas.toArray(new Cuenta[0])));
        } catch (BancoException e) {
            Advertir(e.getMessage());
        }
    }
    
    private Cuenta CuentaOrigenElegida() {
        TipoOperacion Tipo = (TipoOperacion) cmbTipo.getSelectedItem();
        return (Tipo == TipoOperacion.DEPOSITO) ? null : (Cuenta) cmbOrigen.getSelectedItem();
    }
 
    private Cuenta CuentaDestinoElegida() {
        TipoOperacion Tipo = (TipoOperacion) cmbTipo.getSelectedItem();
        return (Tipo == TipoOperacion.RETIRO) ? null : (Cuenta) cmbDestino.getSelectedItem();
    }
    
    private void MostrarResultado(ResultadoOperacion Result) {
        int Icono;
        switch (Result.getTipo()) {
            case APLICADO:
                Icono = JOptionPane.INFORMATION_MESSAGE;
                break;
            case ERROR_TECNICO:
                Icono = JOptionPane.ERROR_MESSAGE;
                break;
            default:
                Icono = JOptionPane.WARNING_MESSAGE;
        }
        JOptionPane.showMessageDialog(this, Result.getMensaje(), "Operación bancaria", Icono);
    }

    private void LimpiarFormulario() {
        txtMonto.setText("");
        chkSimularError.setSelected(false);
        cmbTipo.setSelectedIndex(0);
        if (cmbOrigen.getItemCount() > 0) {
            cmbOrigen.setSelectedIndex(0);
        }
        if (cmbDestino.getItemCount() > 0) {
            cmbDestino.setSelectedIndex(0);
        }
        AjustarCamposSegunTipo();
        txtMonto.requestFocus();
    }
    
    private final ProcesamientoListener Listener = new ProcesamientoListener() {
        
        public void SolicitudActualizada(SolicitudOperacion sol) {
            SwingUtilities.invokeLater(() -> {
                Modelo.Actualizar(sol);
                ActualizarResumen();
            });
        }

        
        public void ProcesamientoTerminado() {
            SwingUtilities.invokeLater(() -> {
                BloquearControles(false);
                ActualizarResumen();
            });
        }
    };

    private void ActualizarResumen() {
        lblResumen.setText("Solicitudes: " + Modelo.getRowCount()
                + " · Aplicadas: " + Modelo.Contar(EstadoSolicitud.APLICADA)
                + " · Rechazadas: " + Modelo.Contar(EstadoSolicitud.RECHAZADA)
                + " · Con error: " + Modelo.Contar(EstadoSolicitud.ERROR));
    }

    private void BloquearControles(boolean procesando) {
        boolean Habilitado = !procesando;
        btnEjecutar.setEnabled(Habilitado);
        btnAgregarSolicitud.setEnabled(Habilitado);
        btnLimpiar.setEnabled(Habilitado);
        btnQuitarSolicitud.setEnabled(Habilitado);
        btnIniciarProcesamiento.setEnabled(Habilitado);
        chkLatch.setEnabled(Habilitado);
        cmbTipo.setEnabled(Habilitado);
        cmbOrigen.setEnabled(Habilitado);
        cmbDestino.setEnabled(Habilitado);
        txtMonto.setEnabled(Habilitado);
        if (Habilitado) {
            AjustarCamposSegunTipo();
        } else {
            chkSimularError.setEnabled(false);
        }
    }

    private void Advertir(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Operación bancaria", JOptionPane.WARNING_MESSAGE);
    }
    

        
        
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        lblTipo = new javax.swing.JLabel();
        lblOrigen = new javax.swing.JLabel();
        lblDestino = new javax.swing.JLabel();
        lblMonto = new javax.swing.JLabel();
        chkSimularError = new javax.swing.JCheckBox();
        pnlBotones = new javax.swing.JPanel();
        btnEjecutar = new javax.swing.JButton();
        btnAgregarSolicitud = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        cmbTipo = new javax.swing.JComboBox<>();
        cmbOrigen = new javax.swing.JComboBox<>();
        cmbDestino = new javax.swing.JComboBox<>();
        txtMonto = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        pnlEncabezado = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSolicitudes = new javax.swing.JTable();
        btnIniciarProcesamiento = new javax.swing.JButton();
        btnQuitarSolicitud = new javax.swing.JButton();
        chkLatch = new javax.swing.JCheckBox();
        lblResumen = new javax.swing.JLabel();

        jLabel1.setText("jLabel1");

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createTitledBorder(""), "Operación bancaria", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 14))); // NOI18N

        lblTipo.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        lblTipo.setText("Tipo:");

        lblOrigen.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        lblOrigen.setText("Cuenta origen:");

        lblDestino.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        lblDestino.setText("Cuenta destino:");

        lblMonto.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        lblMonto.setText("Monto:");

        chkSimularError.setText("Simular error en transferencia");

        pnlBotones.setLayout(new java.awt.GridLayout(1, 3));

        btnEjecutar.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        btnEjecutar.setText("Ejecutar");
        btnEjecutar.addActionListener(this::btnEjecutarActionPerformed);
        pnlBotones.add(btnEjecutar);

        btnAgregarSolicitud.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        btnAgregarSolicitud.setText("Agregar solicitud");
        btnAgregarSolicitud.addActionListener(this::btnAgregarSolicitudActionPerformed);
        pnlBotones.add(btnAgregarSolicitud);

        btnLimpiar.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);
        pnlBotones.add(btnLimpiar);

        cmbTipo.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        cmbTipo.addActionListener(this::cmbTipoActionPerformed);

        cmbOrigen.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N

        cmbDestino.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N

        txtMonto.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlBotones, javax.swing.GroupLayout.DEFAULT_SIZE, 489, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(chkSimularError)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblTipo)
                                    .addComponent(lblOrigen)
                                    .addComponent(lblDestino)
                                    .addComponent(lblMonto))
                                .addGap(62, 62, 62)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(cmbTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cmbOrigen, 0, 280, Short.MAX_VALUE)
                                    .addComponent(cmbDestino, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtMonto, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addContainerGap(56, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTipo)
                    .addComponent(cmbTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblOrigen)
                    .addComponent(cmbOrigen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDestino)
                    .addComponent(cmbDestino, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMonto)
                    .addComponent(txtMonto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(chkSimularError)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnlBotones, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnlEncabezado.setBackground(new java.awt.Color(23, 55, 94));

        lblTitulo.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Procesamiento de solicitudes");

        javax.swing.GroupLayout pnlEncabezadoLayout = new javax.swing.GroupLayout(pnlEncabezado);
        pnlEncabezado.setLayout(pnlEncabezadoLayout);
        pnlEncabezadoLayout.setHorizontalGroup(
            pnlEncabezadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEncabezadoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitulo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlEncabezadoLayout.setVerticalGroup(
            pnlEncabezadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlEncabezadoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTitulo)
                .addContainerGap())
        );

        tblSolicitudes.setBackground(new java.awt.Color(230, 230, 230));
        tblSolicitudes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Operación", "Monto", "Estado", "Hilo"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblSolicitudes.setRowHeight(32);
        tblSolicitudes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblSolicitudesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblSolicitudes);

        btnIniciarProcesamiento.setBackground(new java.awt.Color(27, 107, 53));
        btnIniciarProcesamiento.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnIniciarProcesamiento.setText("Iniciar Procesamiento");
        btnIniciarProcesamiento.addActionListener(this::btnIniciarProcesamientoActionPerformed);

        btnQuitarSolicitud.setBackground(new java.awt.Color(183, 28, 28));
        btnQuitarSolicitud.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnQuitarSolicitud.setText("Quitar Solicitud");
        btnQuitarSolicitud.addActionListener(this::btnQuitarSolicitudActionPerformed);

        chkLatch.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        chkLatch.setText("Prueba controlada CountDownLatch (2 Hilos)");

        lblResumen.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        lblResumen.setText("Solicitudes:");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlEncabezado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 501, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btnIniciarProcesamiento)
                        .addGap(18, 18, 18)
                        .addComponent(btnQuitarSolicitud))
                    .addComponent(chkLatch)
                    .addComponent(lblResumen))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlEncabezado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 176, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnIniciarProcesamiento)
                    .addComponent(btnQuitarSolicitud))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(chkLatch)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblResumen)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnEjecutarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEjecutarActionPerformed
        ResultadoOperacion Result = Controlador.EjecutarIndividual(
        (TipoOperacion) cmbTipo.getSelectedItem(),
        CuentaOrigenElegida(),
        CuentaDestinoElegida(),
        txtMonto.getText(),
        chkSimularError.isSelected());
        MostrarResultado(Result);
        if (Result.EsAplicado()) {
            LimpiarFormulario();
        }
    }//GEN-LAST:event_btnEjecutarActionPerformed

    private void cmbTipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTipoActionPerformed
       AjustarCamposSegunTipo();
    }//GEN-LAST:event_cmbTipoActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        LimpiarFormulario();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnAgregarSolicitudActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarSolicitudActionPerformed
        try {
            SolicitudOperacion sol = Controlador.AgregarSolicitud(
                (TipoOperacion) cmbTipo.getSelectedItem(),
                CuentaOrigenElegida(),
                CuentaDestinoElegida(),
                    txtMonto.getText());
            Modelo.Agregar(sol);
            ActualizarResumen();
            LimpiarFormulario();
        } catch (BancoException e) {
            Advertir(e.getMessage());
        }
    }//GEN-LAST:event_btnAgregarSolicitudActionPerformed

    private void btnQuitarSolicitudActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarSolicitudActionPerformed
          int Fila = tblSolicitudes.getSelectedRow();
        if (Fila < 0) {
            Advertir("Seleccione una solicitud de la tabla.");
            return;
        }
        SolicitudOperacion sol = Modelo.getSolicitud(tblSolicitudes.convertRowIndexToModel(Fila));
        try {
            Controlador.QuitarSolicitud(sol);
            Modelo.Quitar(sol);
            ActualizarResumen();
        } catch (BancoException e) {
            Advertir(e.getMessage());
        }
    }//GEN-LAST:event_btnQuitarSolicitudActionPerformed

    private void btnIniciarProcesamientoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIniciarProcesamientoActionPerformed
        try {
            Controlador.iniciarProcesamiento(chkLatch.isSelected(), Listener);
            BloquearControles(true);
        } catch (BancoException e) {
            Advertir(e.getMessage());
        }
    }//GEN-LAST:event_btnIniciarProcesamientoActionPerformed

    private void tblSolicitudesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblSolicitudesMouseClicked
        if (evt.getClickCount() == 2 && tblSolicitudes.getSelectedRow() >= 0) {
            SolicitudOperacion sol = Modelo.getSolicitud(
                    tblSolicitudes.convertRowIndexToModel(tblSolicitudes.getSelectedRow()));
            if (!sol.getResultado().isEmpty()) {
                JOptionPane.showMessageDialog(this, sol.getResultado(),
                        "Solicitud " + sol.getId(), JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }//GEN-LAST:event_tblSolicitudesMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarSolicitud;
    private javax.swing.JButton btnEjecutar;
    private javax.swing.JButton btnIniciarProcesamiento;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnQuitarSolicitud;
    private javax.swing.JCheckBox chkLatch;
    private javax.swing.JCheckBox chkSimularError;
    private javax.swing.JComboBox<Cuenta> cmbDestino;
    private javax.swing.JComboBox<Cuenta> cmbOrigen;
    private javax.swing.JComboBox<TipoOperacion> cmbTipo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDestino;
    private javax.swing.JLabel lblMonto;
    private javax.swing.JLabel lblOrigen;
    private javax.swing.JLabel lblResumen;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlBotones;
    private javax.swing.JPanel pnlEncabezado;
    private javax.swing.JTable tblSolicitudes;
    private javax.swing.JTextField txtMonto;
    // End of variables declaration//GEN-END:variables

}
