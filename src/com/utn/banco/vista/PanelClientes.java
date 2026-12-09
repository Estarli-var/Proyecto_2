/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.utn.banco.vista;
import com.utn.banco.controlador.ClienteController;
import com.utn.banco.modelo.Cliente;
import com.utn.banco.util.BancoException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
/**
 *
 * @author estar
 */
public class PanelClientes extends javax.swing.JPanel implements Recargable{
private final ClienteController controlador = new ClienteController();
private final ClienteTableModel modeloTabla = new ClienteTableModel();
    /**
     * Creates new form PanelClientes
     */
    public PanelClientes() {
        initComponents();
            // Conectar el modelo personalizado con la tabla
    tblClientes.setModel(modeloTabla);

    // Permitir seleccionar una sola fila
    tblClientes.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
    );

    // Configurar botones inicialmente
    btnModificar.setEnabled(false);
    btnEliminar.setEnabled(false);

    // Eventos de los botones
    btnRegistrar.addActionListener(e -> registrarCliente());
    btnModificar.addActionListener(e -> modificarCliente());
    btnEliminar.addActionListener(e -> eliminarCliente());
    btnLimpiar.addActionListener(e -> limpiarFormulario());
    btnBuscar.addActionListener(e -> buscarClientes());
    btnVerTodos.addActionListener(e -> verTodos());

    // Permitir buscar presionando Enter
    txtBuscar.addActionListener(e -> buscarClientes());

    // Evento de selección de la tabla
    tblClientes.getSelectionModel().addListSelectionListener(e -> {
        if (!e.getValueIsAdjusting()) {
            seleccionarCliente();
        }
    });

    // Cargar clientes al abrir el panel
    recargar();
    }
    // </editor-fold>
    // Cargar todos los clientes desde MariaDB
@Override
    public void recargar() {

        try {
            List<Cliente> lista = controlador.listar("");

            modeloTabla.setDatos(lista);

            tblClientes.clearSelection();

            limpiarCampos();

        } catch (BancoException e) {
            mostrarError(e);
        }
    }
    private void registrarCliente() {

        Cliente cliente = new Cliente(
                0,
                txtIdentificacion.getText().trim(),
                txtNombre.getText().trim(),
                txtTelefono.getText().trim(),
                txtCorreo.getText().trim()
        );

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Desea registrar este cliente?",
                "Confirmar registro",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            controlador.Registrar(cliente);

            JOptionPane.showMessageDialog(
                    this,
                    "Cliente registrado correctamente.",
                    "Registro exitoso",
                    JOptionPane.INFORMATION_MESSAGE
            );

            limpiarFormulario();

        } catch (BancoException e) {
            mostrarError(e);
        }
    }
    private void modificarCliente() {

        if (tblClientes.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un cliente de la tabla.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int idCliente = Integer.parseInt(txtId.getText());

        Cliente cliente = new Cliente(
                idCliente,
                txtIdentificacion.getText().trim(),
                txtNombre.getText().trim(),
                txtTelefono.getText().trim(),
                txtCorreo.getText().trim()
        );

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Desea guardar los cambios de este cliente?",
                "Confirmar modificación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            controlador.Modificar(cliente);

            JOptionPane.showMessageDialog(
                    this,
                    "Cliente modificado correctamente.",
                    "Modificación exitosa",
                    JOptionPane.INFORMATION_MESSAGE
            );


            limpiarFormulario();

        } catch (BancoException e) {
            mostrarError(e);
        }
    }

    private void eliminarCliente() {

        if (tblClientes.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un cliente de la tabla.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int idCliente = Integer.parseInt(txtId.getText());

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de que desea eliminar al cliente "
                + txtNombre.getText() + "?\n\n"
                + "Esta operación no se puede deshacer.",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            controlador.Eliminar(idCliente);

            JOptionPane.showMessageDialog(
                    this,
                    "Cliente eliminado correctamente.",
                    "Eliminación exitosa",
                    JOptionPane.INFORMATION_MESSAGE
            );

            limpiarFormulario();

        } catch (BancoException e) {
            mostrarError(e);
        }
    }
    private void seleccionarCliente() {

        int filaSeleccionada = tblClientes.getSelectedRow();

        if (filaSeleccionada == -1) {
            btnModificar.setEnabled(false);
            btnEliminar.setEnabled(false);
            return;
        }

        int filaModelo = tblClientes.convertRowIndexToModel(
                filaSeleccionada
        );

        Cliente cliente = modeloTabla.getClienteAt(filaModelo);

        txtId.setText(String.valueOf(cliente.getIdCliente()));
        txtIdentificacion.setText(cliente.getIdentificacion());
        txtNombre.setText(cliente.getNombre());
        txtTelefono.setText(cliente.getTelefono());
        txtCorreo.setText(cliente.getCorreo());

        btnModificar.setEnabled(true);
        btnEliminar.setEnabled(true);
    }
    private void buscarClientes() {

        String filtro = txtBuscar.getText().trim();

        try {

            modeloTabla.setDatos(controlador.listar(filtro));

            tblClientes.clearSelection();
            limpiarCampos();
        } catch (BancoException e) {
            mostrarError(e);
        }
    }
    private void verTodos() {

        txtBuscar.setText("");

        recargar();
    }
    private void limpiarFormulario() {

        txtBuscar.setText("");

        tblClientes.clearSelection();

        limpiarCampos();

        recargar();
    }
    private void limpiarCampos() {

        txtId.setText("Automático");

        txtIdentificacion.setText("");
        txtNombre.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");

        btnModificar.setEnabled(false);
        btnEliminar.setEnabled(false);
    }
    private void mostrarError(BancoException e) {

        String mensaje = e.getMessage();

        int tipo = JOptionPane.WARNING_MESSAGE;

        if (mensaje != null && mensaje.startsWith("Error técnico:")) {
            tipo = JOptionPane.ERROR_MESSAGE;
        }

        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Atención",
                tipo
        );
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlDatosCliente = new javax.swing.JPanel();
        lblId = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        lblTelefono = new javax.swing.JLabel();
        txtIdentificacion = new javax.swing.JTextField();
        lblCorreo = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblIdentificacion = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        pnlConsultaClientes = new javax.swing.JPanel();
        txtBuscar = new javax.swing.JTextField();
        btnVerTodos = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        spClientes = new javax.swing.JScrollPane();
        tblClientes = new javax.swing.JTable();

        pnlDatosCliente.setBackground(new java.awt.Color(244, 246, 249));
        pnlDatosCliente.setBorder(javax.swing.BorderFactory.createTitledBorder(new javax.swing.border.LineBorder(new java.awt.Color(20, 46, 72), 2, true), "Información del cliente", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 16), new java.awt.Color(15, 44, 89))); // NOI18N
        pnlDatosCliente.setForeground(new java.awt.Color(244, 246, 249));

        lblId.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        lblId.setForeground(new java.awt.Color(33, 37, 41));
        lblId.setText("ID interno");
        lblId.setToolTipText("");

        txtId.setEditable(false);
        txtId.setText("Automático");
        txtId.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(15, 44, 89)));

        lblTelefono.setForeground(new java.awt.Color(33, 37, 41));
        lblTelefono.setText("Teléfono *");

        txtIdentificacion.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(15, 44, 89)));

        lblCorreo.setForeground(new java.awt.Color(33, 37, 41));
        lblCorreo.setText("Correo electrónico *");

        txtCorreo.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(15, 44, 89)));

        lblNombre.setForeground(new java.awt.Color(33, 37, 41));
        lblNombre.setText("Nombre completo *");

        txtNombre.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(15, 44, 89)));

        lblIdentificacion.setForeground(new java.awt.Color(33, 37, 41));
        lblIdentificacion.setText("Identificación *");

        txtTelefono.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(15, 44, 89)));

        btnRegistrar.setBackground(new java.awt.Color(22, 54, 32));
        btnRegistrar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnRegistrar.setForeground(new java.awt.Color(16, 185, 85));
        btnRegistrar.setText("Registrar");

        btnModificar.setBackground(new java.awt.Color(20, 46, 72));
        btnModificar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnModificar.setForeground(new java.awt.Color(56, 145, 245));
        btnModificar.setText("Modificar");
        btnModificar.setEnabled(false);

        btnEliminar.setBackground(new java.awt.Color(64, 28, 28));
        btnEliminar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnEliminar.setForeground(new java.awt.Color(235, 87, 87));
        btnEliminar.setText("Eliminar");
        btnEliminar.setEnabled(false);
        btnEliminar.setFocusable(false);

        btnLimpiar.setBackground(new java.awt.Color(48, 48, 50));
        btnLimpiar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnLimpiar.setForeground(new java.awt.Color(235, 235, 235));
        btnLimpiar.setText("Limpiar");

        javax.swing.GroupLayout pnlDatosClienteLayout = new javax.swing.GroupLayout(pnlDatosCliente);
        pnlDatosCliente.setLayout(pnlDatosClienteLayout);
        pnlDatosClienteLayout.setHorizontalGroup(
            pnlDatosClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDatosClienteLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlDatosClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlDatosClienteLayout.createSequentialGroup()
                        .addGroup(pnlDatosClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNombre)
                            .addComponent(lblCorreo)
                            .addComponent(lblId)
                            .addGroup(pnlDatosClienteLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(pnlDatosClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnlDatosClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txtCorreo)
                                        .addComponent(txtNombre, javax.swing.GroupLayout.DEFAULT_SIZE, 145, Short.MAX_VALUE))
                                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(86, 86, 86)
                        .addGroup(pnlDatosClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblIdentificacion)
                            .addComponent(lblTelefono)
                            .addGroup(pnlDatosClienteLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(pnlDatosClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtIdentificacion, javax.swing.GroupLayout.DEFAULT_SIZE, 145, Short.MAX_VALUE)
                                    .addComponent(txtTelefono))))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(pnlDatosClienteLayout.createSequentialGroup()
                        .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        pnlDatosClienteLayout.setVerticalGroup(
            pnlDatosClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDatosClienteLayout.createSequentialGroup()
                .addGroup(pnlDatosClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblId, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblIdentificacion))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlDatosClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtIdentificacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlDatosClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombre)
                    .addComponent(lblTelefono))
                .addGap(12, 12, 12)
                .addGroup(pnlDatosClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(lblCorreo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnlDatosClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistrar)
                    .addComponent(btnModificar)
                    .addComponent(btnEliminar)
                    .addComponent(btnLimpiar))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnlConsultaClientes.setBackground(new java.awt.Color(244, 246, 249));
        pnlConsultaClientes.setBorder(javax.swing.BorderFactory.createTitledBorder(new javax.swing.border.LineBorder(new java.awt.Color(20, 46, 72), 2, true), "Consultar clientes", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 16), new java.awt.Color(15, 44, 89))); // NOI18N
        pnlConsultaClientes.setForeground(new java.awt.Color(244, 246, 249));

        txtBuscar.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(15, 44, 89)));

        btnVerTodos.setBackground(new java.awt.Color(48, 48, 50));
        btnVerTodos.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnVerTodos.setForeground(new java.awt.Color(235, 235, 235));
        btnVerTodos.setText("Ver todos");

        btnBuscar.setBackground(new java.awt.Color(20, 46, 72));
        btnBuscar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(56, 145, 245));
        btnBuscar.setText("Buscar");
        btnBuscar.setPreferredSize(new java.awt.Dimension(80, 27));

        tblClientes.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        tblClientes.setForeground(new java.awt.Color(102, 102, 102));
        tblClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Identificación", "Nombre", "Teléfono", "Correo"
            }
        ));
        spClientes.setViewportView(tblClientes);

        javax.swing.GroupLayout pnlConsultaClientesLayout = new javax.swing.GroupLayout(pnlConsultaClientes);
        pnlConsultaClientes.setLayout(pnlConsultaClientesLayout);
        pnlConsultaClientesLayout.setHorizontalGroup(
            pnlConsultaClientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlConsultaClientesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 183, Short.MAX_VALUE)
                .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnVerTodos)
                .addContainerGap())
            .addComponent(spClientes, javax.swing.GroupLayout.Alignment.TRAILING)
        );
        pnlConsultaClientesLayout.setVerticalGroup(
            pnlConsultaClientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlConsultaClientesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlConsultaClientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVerTodos)
                    .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(spClientes, javax.swing.GroupLayout.DEFAULT_SIZE, 152, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(pnlDatosCliente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlConsultaClientes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlDatosCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlConsultaClientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnVerTodos;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblIdentificacion;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JPanel pnlConsultaClientes;
    private javax.swing.JPanel pnlDatosCliente;
    private javax.swing.JScrollPane spClientes;
    private javax.swing.JTable tblClientes;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtIdentificacion;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
