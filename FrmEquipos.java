/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import java.util.ArrayList;

// Clases necesarias para trabajar con los superheroes.
import logica.Superheroe;
import logica.HeroeTecnologico;
import logica.HeroeMutante;
import logica.HeroeMagico;
import logica.DatosSistema;

// Clase utilizada para crear los equipos de rescate.
import logica.EquipoRescate;

// Herramientas para mostrar mensajes y actualizar tablas.
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

// Clase para guardar y cargar los equipos.
import archivos.ArchivoEquipos;

// Permite controlar los errores de archivos.
import java.io.IOException;


/**
 *
 * @author edani
 */
public class FrmEquipos extends javax.swing.JFrame {
    
    // Lista temporal para guardar los integrantes seleccionados.
private final ArrayList<Superheroe> integrantesSeleccionados
        = new ArrayList<>();
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmEquipos.class.getName());

    /**
     * Creates new form FrmEquipos
     */
    public FrmEquipos() {
        initComponents();
        
        // Centra la ventana en la pantalla.
        setLocationRelativeTo(null);

        // Muestra los superheroes registrados en la academia.
        cargarTablaDisponibles();

        // Muestra los integrantes seleccionados.
        cargarTablaIntegrantes();
        
        // Muestra los equipos registrados.
        cargarEquiposRegistrados(); 
    
     }
    
    
    // Metodo para buscar el equipo seleccionado.
    private EquipoRescate obtenerEquipoSeleccionado() {

        // Obtiene el identificador seleccionado.
        String id = (String) cmbEquiposRegistrados.getSelectedItem();

        // Comprueba que se haya seleccionado un equipo.
        if (id == null || id.equals("Seleccione un equipo")) {

            throw new IllegalArgumentException(
                    "Debe seleccionar un equipo registrado.");
        }

        // Busca el equipo en el sistema.
        EquipoRescate equipo = DatosSistema.buscarEquipo(id);

        if (equipo == null) {

            throw new IllegalArgumentException(
                    "No se encontro el equipo seleccionado.");
        }

        return equipo;
    }

    
    // Metodo para mostrar los datos de un equipo registrado.
    private void mostrarEquipoSeleccionado() {

        // Comprueba que se haya elegido un equipo.
        String id = (String) cmbEquiposRegistrados.getSelectedItem();

        if (id == null || id.equals("Seleccione un equipo")) {
            return;
        }

        try {

            // Busca el equipo seleccionado.
            EquipoRescate equipo = obtenerEquipoSeleccionado();

            // Muestra sus datos generales.
            lblIdEquipoValor.setText(equipo.getIdEquipo());
            txtNombreEquipo.setText(equipo.getNombreEquipo());
            txtCiudadAsignada.setText(equipo.getCiudadAsignada());

            cmbTipoEmergencia.setSelectedItem(
                    equipo.getTipoEmergencia());

            cmbNivelAmenaza.setSelectedItem(
                    equipo.getNivelAmenaza());

            chkTecnologiaEspecial.setSelected(
                    equipo.isUsoTecnologiaEspecial());

            // Recupera los integrantes del equipo.
            integrantesSeleccionados.clear();
            integrantesSeleccionados.addAll(
                    equipo.getListaSuperheroes());

            // Actualiza las dos tablas.
            cargarTablaDisponibles();
            cargarTablaIntegrantes();

            // Muestra el costo operativo del equipo.
            txtCostoOperativo.setText(
                    String.format("%,.2f",
                            equipo.CalcularCostoRescate()));

        } catch (IllegalArgumentException ex) {

            // Muestra el error encontrado.
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Error al seleccionar equipo",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    
    // Metodo para preparar los datos actualizados de un equipo.
    private EquipoRescate crearEquipoActualizado(String id) {

        // Obtiene los datos del formulario.
        String nombre = txtNombreEquipo.getText().trim();
        String ciudad = txtCiudadAsignada.getText().trim();

        String emergencia =
                (String) cmbTipoEmergencia.getSelectedItem();

        String amenaza =
                (String) cmbNivelAmenaza.getSelectedItem();

        boolean tecnologia = chkTecnologiaEspecial.isSelected();

        // Comprueba los campos obligatorios.
        if (nombre.isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe ingresar el nombre del equipo.");
        }

        if (ciudad.isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe ingresar la ciudad asignada.");
        }

        if (integrantesSeleccionados.isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe agregar al menos un integrante.");
        }

        // Comprueba que los integrantes sigan registrados.
        ArrayList<Superheroe> integrantes = new ArrayList<>();

        for (Superheroe heroe : integrantesSeleccionados) {

            Superheroe registrado =
                    DatosSistema.buscarSuperheroe(heroe.getIdHeroe());

            if (registrado == null) {
                throw new IllegalArgumentException(
                        "Uno de los integrantes ya no esta registrado.");
            }

            integrantes.add(registrado);
        }

        // Reconstruye el equipo conservando su identificador.
        // El constructor tambien valida los demas datos.
        return new EquipoRescate(
                id,
                nombre,
                emergencia,
                integrantes,
                amenaza,
                ciudad,
                tecnologia);
    }

    
    // Metodo para cargar los equipos registrados en el JComboBox.
    private void cargarEquiposRegistrados() {

        // Elimina las opciones anteriores.
        cmbEquiposRegistrados.removeAllItems();

        // Agrega la opcion inicial.
        cmbEquiposRegistrados.addItem("Seleccione un equipo");

        // Recorre los equipos registrados en el sistema.
        for (EquipoRescate equipo : DatosSistema.obtenerEquipos()) {

            // Agrega el identificador de cada equipo.
            cmbEquiposRegistrados.addItem(equipo.getIdEquipo());
        }

        // Deja seleccionada la opcion inicial.
        cmbEquiposRegistrados.setSelectedIndex(0);
    }

    
    // Metodo para preparar el registro de un nuevo equipo.
    private void limpiarFormularioEquipo() {

        // Limpia los campos de texto.
        lblIdEquipoValor.setText("");
        txtNombreEquipo.setText("");
        txtCiudadAsignada.setText("");
        txtCostoOperativo.setText("");

        // Restablece las opciones iniciales.
        cmbTipoEmergencia.setSelectedIndex(0);
        cmbNivelAmenaza.setSelectedIndex(0);

        // Desmarca el uso de tecnologia especial.
        chkTecnologiaEspecial.setSelected(false);

        // Limpia los integrantes seleccionados.
        integrantesSeleccionados.clear();

        // Actualiza las dos tablas.
        cargarTablaDisponibles();
        cargarTablaIntegrantes();

        // Coloca el cursor en el nombre del equipo.
        txtNombreEquipo.requestFocusInWindow();
    }

    
    // Metodo para identificar el tipo de superheroe.
    private String obtenerTipoHeroe(Superheroe heroe) {

        if (heroe instanceof HeroeTecnologico) {
            return "Tecnológico";

        } else if (heroe instanceof HeroeMutante) {
            return "Mutante";

        } else if (heroe instanceof HeroeMagico) {
            return "Mágico";
        }

        return "Sin definir";
    }

    // Metodo para mostrar los superheroes que podemos seleccionar.
    private void cargarTablaDisponibles() {

        // Obtiene el modelo de la primera tabla.
        DefaultTableModel modelo =
                (DefaultTableModel) tblDisponibles.getModel();

        // Limpia las filas para evitar datos repetidos.
        modelo.setRowCount(0);

        // Recorre todos los superheroes registrados.
        for (Superheroe heroe : DatosSistema.obtenerSuperheroes()) {

            // Solo muestra los que no estan seleccionados.
            if (!integrantesSeleccionados.contains(heroe)) {

                modelo.addRow(new Object[]{
                    heroe.getIdHeroe(),
                    heroe.getNombreHeroico(),
                    obtenerTipoHeroe(heroe),
                    heroe.getEstado()
                });
            }
        }
    }

    // Metodo para mostrar los integrantes seleccionados.
    private void cargarTablaIntegrantes() {

        // Obtiene el modelo de la segunda tabla.
        DefaultTableModel modelo =
                (DefaultTableModel) tblIntegrantes.getModel();

        // Elimina las filas anteriores.
        modelo.setRowCount(0);

        // Recorre los superheroes seleccionados para el equipo.
        for (Superheroe heroe : integrantesSeleccionados) {

            modelo.addRow(new Object[]{
                heroe.getIdHeroe(),
                heroe.getNombreHeroico(),
                obtenerTipoHeroe(heroe),
                heroe.getEstado()
            });
        }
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
        btnVolver = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtNombreEquipo = new javax.swing.JTextField();
        cmbTipoEmergencia = new javax.swing.JComboBox<>();
        cmbNivelAmenaza = new javax.swing.JComboBox<>();
        txtCiudadAsignada = new javax.swing.JTextField();
        chkTecnologiaEspecial = new javax.swing.JCheckBox();
        txtCostoOperativo = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDisponibles = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblIntegrantes = new javax.swing.JTable();
        btnAgregarIntegrante = new javax.swing.JButton();
        btnQuitarIntegrante = new javax.swing.JButton();
        btnNuevoEquipo = new javax.swing.JButton();
        btnAgregarEquipo = new javax.swing.JButton();
        btnActualizarEquipo = new javax.swing.JButton();
        btnEliminarEquipo = new javax.swing.JButton();
        btnGuardarEquipo = new javax.swing.JButton();
        btnCargarEquipo = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        cmbEquiposRegistrados = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        lblIdEquipoValor = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de Equipos de Rescate");

        jLabel1.setText("GESTIÓN DE EQUIPOS DE RESCATE");

        btnVolver.setText("Volver");
        btnVolver.addActionListener(this::btnVolverActionPerformed);

        jLabel3.setText("Nombre del equipo");

        jLabel4.setText("Tipo de emergencia");

        jLabel5.setText("Nivel de amenaza");

        jLabel6.setText("Ciudad asignada");

        jLabel7.setText("Tecnología especial");

        jLabel8.setText("Costo operativo ($)");

        cmbTipoEmergencia.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Desastres naturales", "Invasión alienígena", "Amenaza nuclear", "Villano de alto riesgo" }));

        cmbNivelAmenaza.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Baja", "Media", "Alta" }));

        txtCiudadAsignada.addActionListener(this::txtCiudadAsignadaActionPerformed);

        chkTecnologiaEspecial.setText("Si");

        txtCostoOperativo.setEditable(false);

        tblDisponibles.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Tipo", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblDisponibles);

        tblIntegrantes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Tipo ", "Estado"
            }
        ));
        jScrollPane2.setViewportView(tblIntegrantes);

        btnAgregarIntegrante.setText("Agregar ");
        btnAgregarIntegrante.addActionListener(this::btnAgregarIntegranteActionPerformed);

        btnQuitarIntegrante.setText("Quitar ");
        btnQuitarIntegrante.addActionListener(this::btnQuitarIntegranteActionPerformed);

        btnNuevoEquipo.setText("Nuevo");
        btnNuevoEquipo.addActionListener(this::btnNuevoEquipoActionPerformed);

        btnAgregarEquipo.setText("Agregar equipo");
        btnAgregarEquipo.addActionListener(this::btnAgregarEquipoActionPerformed);

        btnActualizarEquipo.setText("Actualizar");
        btnActualizarEquipo.addActionListener(this::btnActualizarEquipoActionPerformed);

        btnEliminarEquipo.setText("Eliminar");
        btnEliminarEquipo.addActionListener(this::btnEliminarEquipoActionPerformed);

        btnGuardarEquipo.setText("Guardar");
        btnGuardarEquipo.addActionListener(this::btnGuardarEquipoActionPerformed);

        btnCargarEquipo.setText("Cargar");
        btnCargarEquipo.addActionListener(this::btnCargarEquipoActionPerformed);

        jLabel9.setText("SUPERHÉROES REGISTRADOS");

        jLabel10.setText("INTEGRANTES DEL EQUIPO");

        cmbEquiposRegistrados.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione un equipo" }));
        cmbEquiposRegistrados.addActionListener(this::cmbEquiposRegistradosActionPerformed);

        jLabel11.setText("Equipo registrado:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnGuardarEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnCargarEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnNuevoEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnAgregarEquipo)
                                .addGap(18, 18, 18)
                                .addComponent(btnActualizarEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnEliminarEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel5)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                            .addGap(460, 460, 460)
                                            .addComponent(chkTecnologiaEspecial))
                                        .addGroup(layout.createSequentialGroup()
                                            .addGap(323, 323, 323)
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(jLabel8)
                                                .addComponent(jLabel7)
                                                .addComponent(jLabel11))))
                                    .addGap(0, 0, Short.MAX_VALUE))
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 311, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(btnAgregarIntegrante, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(btnQuitarIntegrante, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                        .addGroup(layout.createSequentialGroup()
                                            .addGap(133, 133, 133)
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                .addComponent(txtNombreEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(cmbTipoEmergencia, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(cmbNivelAmenaza, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(lblIdEquipoValor, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGap(41, 41, 41)
                                            .addComponent(jLabel6))
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(jLabel3)
                                                .addGap(8, 8, 8))
                                            .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.TRAILING)))
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                            .addGap(4, 4, 4)
                                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 325, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                                .addGap(18, 18, 18)
                                                .addComponent(txtCiudadAsignada, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(layout.createSequentialGroup()
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                    .addComponent(txtCostoOperativo, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(cmbEquiposRegistrados, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(80, 80, 80)
                        .addComponent(jLabel9)
                        .addGap(270, 270, 270)
                        .addComponent(jLabel10))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(270, 270, 270)
                        .addComponent(jLabel1)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(txtCiudadAsignada, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(chkTecnologiaEspecial)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(lblIdEquipoValor, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(txtNombreEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(cmbTipoEmergencia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8)
                            .addComponent(txtCostoOperativo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(cmbNivelAmenaza, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel11)
                                .addComponent(cmbEquiposRegistrados, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel5))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(jLabel10))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(24, 24, 24)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnNuevoEquipo)
                            .addComponent(btnAgregarEquipo)
                            .addComponent(btnActualizarEquipo)
                            .addComponent(btnEliminarEquipo)))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnAgregarIntegrante, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnQuitarIntegrante)
                        .addGap(81, 81, 81)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardarEquipo)
                    .addComponent(btnCargarEquipo)
                    .addComponent(btnVolver))
                .addGap(392, 392, 392))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
    // Abre nuevamente el menú principal.
    FrmPrincipal principal = new FrmPrincipal();
    principal.setVisible(true);

    // Cierra la ventana de equipos.
    dispose();
    }//GEN-LAST:event_btnVolverActionPerformed

    private void txtCiudadAsignadaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCiudadAsignadaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCiudadAsignadaActionPerformed

    private void btnCargarEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCargarEquipoActionPerformed
       
 // Intenta cargar los equipos guardados.
        try {

            // Advierte que los registros actuales seran reemplazados.
            int respuesta = JOptionPane.showConfirmDialog(
                    this,
                    "¿Desea cargar los equipos guardados?\n"
                    + "Los equipos actuales seran reemplazados.",
                    "Confirmar carga",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

            // Cancela la operacion si no se confirma.
            if (respuesta != JOptionPane.YES_OPTION) {
                return;
            }

            // Recupera los equipos desde Equipos.txt.
            ArchivoEquipos.cargar();

            // Actualiza el selector de equipos.
            cargarEquiposRegistrados();

            // Prepara el formulario para una nueva operacion.
            limpiarFormularioEquipo();

            // Confirma la carga.
            JOptionPane.showMessageDialog(this,
                    "Equipos cargados correctamente.");

        } catch (IOException | IllegalArgumentException ex) {

            // Muestra los errores de lectura o validacion.
            JOptionPane.showMessageDialog(this,
                    "No se pudieron cargar los equipos.\n"
                    + ex.getMessage(),
                    "Error al cargar",
                    JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btnCargarEquipoActionPerformed

    private void btnAgregarIntegranteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarIntegranteActionPerformed
        
       
    // Intenta agregar un superheroe al equipo.
        try {

            // Obtiene la fila seleccionada.
            int fila = tblDisponibles.getSelectedRow();

            // Comprueba que se haya seleccionado un heroe.
            if (fila == -1) {
                throw new IllegalArgumentException(
                        "Debe seleccionar un superheroe para agregar.");
            }

            // Obtiene el identificador del superheroe.
            String id = tblDisponibles.getValueAt(fila, 0).toString();

            // Busca el superheroe en la academia.
            Superheroe heroe = DatosSistema.buscarSuperheroe(id);

            if (heroe == null) {
                throw new IllegalArgumentException(
                        "No se encontro el superheroe seleccionado.");
            }

            // Evita agregar dos veces al mismo superheroe.
            if (integrantesSeleccionados.contains(heroe)) {
                throw new IllegalArgumentException(
                        "El superheroe ya fue agregado al equipo.");
            }

            // Agrega el superheroe a la lista temporal.
            integrantesSeleccionados.add(heroe);

            // Actualiza ambas tablas.
            cargarTablaDisponibles();
            cargarTablaIntegrantes();

        } catch (IllegalArgumentException ex) {

            // Muestra un mensaje si ocurre un error.
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Error al agregar integrante",
                    JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btnAgregarIntegranteActionPerformed

    private void btnQuitarIntegranteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarIntegranteActionPerformed
        
   // Intenta quitar un integrante del equipo.
        try {

            // Obtiene la fila seleccionada.
            int fila = tblIntegrantes.getSelectedRow();

            if (fila == -1) {
                throw new IllegalArgumentException(
                        "Debe seleccionar un integrante para quitar.");
            }

            // Obtiene el identificador del integrante.
            String id = tblIntegrantes.getValueAt(fila, 0).toString();

            Superheroe encontrado = null;

            // Busca el integrante dentro de la lista temporal.
            for (Superheroe heroe : integrantesSeleccionados) {

                if (heroe.getIdHeroe().equals(id)) {
                    encontrado = heroe;
                    break;
                }
            }

            // Comprueba que el integrante exista.
            if (encontrado == null) {
                throw new IllegalArgumentException(
                        "No se encontro el integrante seleccionado.");
            }

            // Quita al superheroe del equipo temporal.
            integrantesSeleccionados.remove(encontrado);

            // Actualiza las tablas.
            cargarTablaDisponibles();
            cargarTablaIntegrantes();

        } catch (IllegalArgumentException ex) {

            // Muestra el error correspondiente.
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Error al quitar integrante",
                    JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btnQuitarIntegranteActionPerformed

    private void btnNuevoEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoEquipoActionPerformed
    // Limpia el formulario para registrar otro equipo.
        limpiarFormularioEquipo();
        
    // Deja preparado el registro de un equipo nuevo.
        cmbEquiposRegistrados.setSelectedIndex(0);
    }//GEN-LAST:event_btnNuevoEquipoActionPerformed

    private void btnAgregarEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarEquipoActionPerformed
        
        // Intenta registrar un nuevo equipo de rescate.
        try {

            // Evita registrar dos veces el equipo que se muestra.
            if (!lblIdEquipoValor.getText().trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Presione Nuevo para registrar otro equipo.");
            }

            // Crea el equipo con los datos del formulario.
            EquipoRescate equipo = crearEquipoDesdeFormulario();

            // Registra el equipo en el sistema.
            DatosSistema.agregarEquipo(equipo);
            
            // Actualiza los equipos que aparecen en el JComboBox.
            cargarEquiposRegistrados();

            // Selecciona el equipo que acabamos de registrar.
            cmbEquiposRegistrados.setSelectedItem(equipo.getIdEquipo());

            // Muestra el identificador generado.
            lblIdEquipoValor.setText(equipo.getIdEquipo());

            // Calcula el costo operativo del equipo.
            double costo = equipo.CalcularCostoRescate();

            // Muestra el costo calculado en el formulario.
            txtCostoOperativo.setText(
                    String.format("%,.2f", costo));

            // Confirma el registro del nuevo equipo.
            JOptionPane.showMessageDialog(this,
                    "Equipo registrado correctamente.\n"
                    + "Identificador: " + equipo.getIdEquipo()
                    + "\nCosto operativo: $" 
                    + String.format("%,.2f", costo));

        } catch (IllegalArgumentException ex) {

            // Muestra el mensaje del dato incorrecto.
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Error al registrar equipo",
                    JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btnAgregarEquipoActionPerformed

    private void cmbEquiposRegistradosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbEquiposRegistradosActionPerformed
    // Muestra los datos del equipo seleccionado.
        mostrarEquipoSeleccionado();
    }//GEN-LAST:event_cmbEquiposRegistradosActionPerformed

    private void btnActualizarEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarEquipoActionPerformed
        
        // Intenta actualizar el equipo seleccionado.
        try {

            // Obtiene el equipo original.
            EquipoRescate anterior = obtenerEquipoSeleccionado();

            String id = anterior.getIdEquipo();

            // Crea el equipo con los datos actualizados.
            EquipoRescate actualizado =
                    crearEquipoActualizado(id);

            // Guarda los cambios en el sistema.
            DatosSistema.actualizarEquipo(actualizado);

            // Actualiza la lista de equipos.
            cargarEquiposRegistrados();

            // Vuelve a seleccionar el equipo actualizado.
            cmbEquiposRegistrados.setSelectedItem(id);

            JOptionPane.showMessageDialog(this,
                    "Equipo actualizado correctamente.\n"
                    + "Identificador: " + id);

        } catch (IllegalArgumentException ex) {

            // Muestra los errores de seleccion o validacion.
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Error al actualizar equipo",
                    JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btnActualizarEquipoActionPerformed

    private void btnEliminarEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarEquipoActionPerformed
        
        // Intenta eliminar el equipo seleccionado.
        try {

        // Busca el equipo registrado.
            EquipoRescate equipo = obtenerEquipoSeleccionado();

        // Solicita confirmacion.
            int respuesta = JOptionPane.showConfirmDialog(
                    this,
                    "¿Desea eliminar el equipo "
                    + equipo.getNombreEquipo() + "?\n"
                    + "Identificador: " + equipo.getIdEquipo(),
                    "Confirmar eliminacion",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

       // Cancela si no se confirma.
            if (respuesta != JOptionPane.YES_OPTION) {
                return;
            }

            // Elimina solamente el equipo.
            DatosSistema.eliminarEquipo(equipo);

       // Actualiza los controles.
            cargarEquiposRegistrados();
            limpiarFormularioEquipo();
            
            
       // Intenta guardar la eliminacion en el archivo TXT.
            try {

                ArchivoEquipos.guardar();

                JOptionPane.showMessageDialog(this,
                        "Equipo eliminado correctamente.");

            } catch (IOException ex) {

                // Advierte si el cambio no quedo guardado.
                JOptionPane.showMessageDialog(this,
                        "El equipo fue eliminado de la lista, "
                        + "pero no se pudo guardar el cambio.\n"
                        + "Al cargar podria aparecer nuevamente.\n"
                        + ex.getMessage(),
                        "Error al guardar la eliminacion",
                        JOptionPane.ERROR_MESSAGE);
            }


        } catch (IllegalArgumentException ex) {

            // Muestra el error correspondiente.
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Error al eliminar equipo",
                    JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btnEliminarEquipoActionPerformed

    private void btnGuardarEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarEquipoActionPerformed
  // Intenta guardar los equipos registrados.
        try {

            // Solicita confirmacion antes de guardar.
            int respuesta = JOptionPane.showConfirmDialog(
                    this,
                    "¿Desea guardar los equipos registrados?",
                    "Confirmar guardado",
                    JOptionPane.YES_NO_OPTION);

            // Cancela si el usuario no confirma.
            if (respuesta != JOptionPane.YES_OPTION) {
                return;
            }

            // Guarda los equipos en Equipos.txt.
            ArchivoEquipos.guardar();

            // Confirma que los datos fueron guardados.
            JOptionPane.showMessageDialog(this,
                    "Equipos guardados correctamente.");

        } catch (IOException ex) {

            // Muestra el error si no se pudo escribir el archivo.
            JOptionPane.showMessageDialog(this,
                    "No se pudieron guardar los equipos.\n"
                    + ex.getMessage(),
                    "Error al guardar",
                    JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btnGuardarEquipoActionPerformed

    
    // Metodo para crear un equipo con los datos del formulario.
    private EquipoRescate crearEquipoDesdeFormulario() {

        // Obtiene los datos generales del equipo.
        String nombre = txtNombreEquipo.getText().trim();
        String ciudad = txtCiudadAsignada.getText().trim();

        String emergencia =
                (String) cmbTipoEmergencia.getSelectedItem();

        String amenaza =
                (String) cmbNivelAmenaza.getSelectedItem();

        boolean tecnologia = chkTecnologiaEspecial.isSelected();

        // Comprueba que se haya ingresado el nombre.
        if (nombre.isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe ingresar el nombre del equipo.");
        }

        // Comprueba que el nombre tenga al menos 3 caracteres.
        if (nombre.length() < 3) {
            throw new IllegalArgumentException(
                    "El nombre del equipo debe tener al menos 3 caracteres.");
        }

        // Comprueba que se haya ingresado la ciudad.
        if (ciudad.isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe ingresar la ciudad asignada.");
        }

        // Comprueba que la ciudad tenga al menos 3 caracteres.
        if (ciudad.length() < 3) {
            throw new IllegalArgumentException(
                    "La ciudad asignada debe tener al menos 3 caracteres.");
        }

        // Comprueba las opciones seleccionadas.
        if (emergencia == null || amenaza == null) {
            throw new IllegalArgumentException(
                    "Debe seleccionar la emergencia y el nivel de amenaza.");
        }

        // Comprueba que se haya seleccionado algun integrante.
        if (integrantesSeleccionados.isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe agregar al menos un superheroe al equipo.");
        }

        // Comprueba que los integrantes sigan registrados.
        ArrayList<Superheroe> integrantes = new ArrayList<>();

        for (Superheroe heroe : integrantesSeleccionados) {

            Superheroe registrado =
                    DatosSistema.buscarSuperheroe(heroe.getIdHeroe());

            if (registrado == null) {
                throw new IllegalArgumentException(
                        "Un integrante ya no existe en la academia.");
            }

            integrantes.add(registrado);
        }

        // Crea el equipo con los datos validados.
        return new EquipoRescate(
                nombre,
                emergencia,
                integrantes,
                amenaza,
                ciudad,
                tecnologia);
    }

    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrmEquipos().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizarEquipo;
    private javax.swing.JButton btnAgregarEquipo;
    private javax.swing.JButton btnAgregarIntegrante;
    private javax.swing.JButton btnCargarEquipo;
    private javax.swing.JButton btnEliminarEquipo;
    private javax.swing.JButton btnGuardarEquipo;
    private javax.swing.JButton btnNuevoEquipo;
    private javax.swing.JButton btnQuitarIntegrante;
    private javax.swing.JButton btnVolver;
    private javax.swing.JCheckBox chkTecnologiaEspecial;
    private javax.swing.JComboBox<String> cmbEquiposRegistrados;
    private javax.swing.JComboBox<String> cmbNivelAmenaza;
    private javax.swing.JComboBox<String> cmbTipoEmergencia;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblIdEquipoValor;
    private javax.swing.JTable tblDisponibles;
    private javax.swing.JTable tblIntegrantes;
    private javax.swing.JTextField txtCiudadAsignada;
    private javax.swing.JTextField txtCostoOperativo;
    private javax.swing.JTextField txtNombreEquipo;
    // End of variables declaration//GEN-END:variables
}
