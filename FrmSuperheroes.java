/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

// Clases logicas utilizadas para registrar los superheroes.
import logica.Superheroe;
import logica.HeroeTecnologico;
import logica.HeroeMutante;
import logica.HeroeMagico;
import logica.DatosSistema;
import archivos.ArchivoSuperheroes;
import java.io.IOException;

// Herramientas para mostrar mensajes y actualizar la tabla.
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author edani
 */
public class FrmSuperheroes extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmSuperheroes.class.getName());

    /**
     * Creates new form FrmSuperheroes
     */
    public FrmSuperheroes() {
        initComponents();
        
        // Centra la ventana.
        setLocationRelativeTo(null);
       
        // Configura los campos segun el tipo de heroe inicial.
        actualizarCamposTipoHeroe();
        
        // Muestra los superheroes registrados.
        cargarTablaSuperheroes();
    }
    
    
    
    // Metodo para cambiar las opciones segun el tipo de heroe.
    private void actualizarCamposTipoHeroe() {

        // Obtiene el tipo de heroe seleccionado.
        String tipo = (String) cmbTipoHeroe.getSelectedItem();

        if (tipo == null) {
            return;
        }

        // Muestra los campos correspondientes a cada tipo.
        switch (tipo) {

            case "Tecnológico":

                lblCaracteristica.setText("Nivel de tecnología:");
                lblCantidadControl.setText("Cantidad de gadgets:");

                cmbCaracteristica.setModel(
                        new javax.swing.DefaultComboBoxModel<>(
                                new String[]{"Básico", "Intermedio", "Avanzado"}
                        )
                );
                break;

            case "Mutante":

                lblCaracteristica.setText("Tipo de mutación:");
                lblCantidadControl.setText("Control del poder:");

                cmbCaracteristica.setModel(
                        new javax.swing.DefaultComboBoxModel<>(
                                new String[]{"Genética", "Radioactiva", "Experimental"}
                        )
                );
                break;

            case "Mágico":

                lblCaracteristica.setText("Tipo de magia:");
                lblCantidadControl.setText("Cantidad de hechizos:");

                cmbCaracteristica.setModel(
                        new javax.swing.DefaultComboBoxModel<>(
                                new String[]{"Elemental", "Oscura", "Sagrada"}
                        )
                );
                break;
        }

        // Limpia el valor numerico al cambiar el tipo de heroe.
        txtValorCaracteristica.setText("");
    }
    
    
    // Metodo para limpiar los campos del formulario prepara la ventana para registrar un nuevo superheroe.
    private void limpiarFormulario() {

        // Limpia los campos de informacion.
        lblIdHeroeValor.setText("");
        txtNombreHeroico.setText("");
        txtNombreReal.setText("");
        txtSalario.setText("");
        txtValorCaracteristica.setText("");

        // Restablece las opciones iniciales.
        cmbTipoHeroe.setSelectedItem("Tecnológico");
        cmbEstado.setSelectedItem("Disponible");

        // Actualiza las caracteristicas del tipo seleccionado.
        actualizarCamposTipoHeroe();

        // Quita cualquier seleccion de la tabla.
        tblSuperheroes.clearSelection();

        // Coloca el cursor en el nombre heroico.
        txtNombreHeroico.requestFocusInWindow();
    }

    
    
    // Metodo para crear un superheroe nuevo.
    // Se utiliza desde el boton Agregar.
    private Superheroe crearSuperheroeDesdeFormulario() {
        return crearSuperheroeDesdeFormulario(null);
    }

    // Metodo para crear o actualizar un superheroe.
    // Si recibe un ID, conserva ese identificador.
    private Superheroe crearSuperheroeDesdeFormulario(String idOriginal) {

        // Obtiene los datos generales del formulario.
        String nombreHeroico = txtNombreHeroico.getText().trim();
        String nombreReal = txtNombreReal.getText().trim();

        String tipo = (String) cmbTipoHeroe.getSelectedItem();
        String estado = (String) cmbEstado.getSelectedItem();
        String caracteristica =
                (String) cmbCaracteristica.getSelectedItem();

        
        // Comprueba que todos los campos obligatorios tengan datos.
        if (nombreHeroico.isEmpty()
                || nombreReal.isEmpty()
                || txtSalario.getText().trim().isEmpty()
                || txtValorCaracteristica.getText().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Debe completar todos los campos antes de continuar.");
        }

        
        // Comprueba que las opciones esten seleccionadas.
        if (tipo == null || estado == null || caracteristica == null) {
            throw new IllegalArgumentException(
                    "Debe seleccionar todos los datos del superheroe.");
        }

        
        
        // VALIDA EL SALARIO MENSUAL.
        String textoSalario = txtSalario.getText().trim();

        // Comprueba que el salario no este vacio.
        if (textoSalario.isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe ingresar el salario mensual.");
        }

        double salario;

        try {

            // Convierte el salario a un numero decimal.
            salario = Double.parseDouble(textoSalario);

        } catch (NumberFormatException ex) {

            // Muestra un error especifico del salario.
            throw new IllegalArgumentException(
                    "El salario mensual debe ser un numero valido.");
        }

        // Comprueba que el salario no sea negativo.
        if (!Double.isFinite(salario) || salario < 0) {
            throw new IllegalArgumentException(
                    "El salario mensual debe ser un numero positivo o cero.");
        }

        // IDENTIFICA EL CAMPO NUMERICO SEGUN EL TIPO DE HEROE.
        String nombreCampo;

        if (tipo.equals("Tecnológico")) {

            nombreCampo = "cantidad de gadgets";

        } else if (tipo.equals("Mutante")) {

            nombreCampo = "control del poder";

        } else {

            nombreCampo = "cantidad de hechizos";
        }

        // Comprueba que el segundo campo no este vacio.
        String textoValor = txtValorCaracteristica.getText().trim();

        if (textoValor.isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe ingresar la " + nombreCampo + ".");
        }

        int valor;

        try {

            // Convierte la cantidad o control a un numero entero.
            valor = Integer.parseInt(textoValor);

        } catch (NumberFormatException ex) {

            // Muestra un error segun el tipo de heroe.
            throw new IllegalArgumentException(
                    "El campo " + nombreCampo
                    + " debe contener un numero entero valido.");
        }


        // Crea un heroe tecnologico.
        if (tipo.equals("Tecnológico")) {

            if (idOriginal == null) {
                return new HeroeTecnologico(
                        nombreHeroico, nombreReal, estado,
                        salario, caracteristica, valor);
            }

            return new HeroeTecnologico(
                    idOriginal, nombreHeroico, nombreReal,
                    estado, salario, caracteristica, valor);

        // Crea un heroe mutante.
        } else if (tipo.equals("Mutante")) {

            if (idOriginal == null) {
                return new HeroeMutante(
                        nombreHeroico, nombreReal, estado,
                        salario, caracteristica, valor);
            }

            return new HeroeMutante(
                    idOriginal, nombreHeroico, nombreReal,
                    estado, salario, caracteristica, valor);

        // Crea un heroe magico.
        } else if (tipo.equals("Mágico")) {

            if (idOriginal == null) {
                return new HeroeMagico(
                        nombreHeroico, nombreReal, estado,
                        salario, caracteristica, valor);
            }

            return new HeroeMagico(
                    idOriginal, nombreHeroico, nombreReal,
                    estado, salario, caracteristica, valor);

        } else {

            throw new IllegalArgumentException(
                    "El tipo de superheroe no es valido.");
        }
    }

    
    // Metodo para obtener el ID seleccionado en la tabla.
    private String obtenerIdSeleccionado() {

        int fila = tblSuperheroes.getSelectedRow();

        // Comprueba que exista una fila seleccionada.
        if (fila == -1) {
            throw new IllegalArgumentException(
                    "Seleccione un superheroe de la tabla.");
        }

        Object codigo = tblSuperheroes.getValueAt(fila, 0);

        if (codigo == null) {
            throw new IllegalArgumentException(
                    "La fila seleccionada no tiene identificador.");
        }

        return codigo.toString();
    }

    
    // Metodo para mostrar los superheroes registrados en la tabla.
    private void cargarTablaSuperheroes() {

        // Obtiene el modelo de la tabla.
        DefaultTableModel modelo =
                (DefaultTableModel) tblSuperheroes.getModel();

        // Limpia las filas anteriores para evitar duplicados.
        modelo.setRowCount(0);

        // Recorre todos los superheroes registrados.
        for (Superheroe heroe : DatosSistema.obtenerSuperheroes()) {

            String tipo;

            // Identifica el tipo real de cada superheroe.
            if (heroe instanceof HeroeTecnologico) {

                tipo = "Tecnológico";

            } else if (heroe instanceof HeroeMutante) {

                tipo = "Mutante";

            } else if (heroe instanceof HeroeMagico) {

                tipo = "Mágico";

            } else {

                tipo = "Sin definir";
            }

            // Agrega la informacion del superheroe a la tabla.
            modelo.addRow(new Object[]{
                heroe.getIdHeroe(),
                heroe.getNombreHeroico(),
                heroe.getNombreReal(),
                tipo,
                heroe.getEstado(),
                heroe.getSalarioMensual(),
                heroe.calcularBonificacion()
            });
        }
    }


    // Metodo para mostrar los datos del superheroe seleccionado.
    // Busca el registro y carga su informacion en los campos.
    private void mostrarSuperheroeSeleccionado() {

        // Obtiene la fila seleccionada en la tabla.
        int fila = tblSuperheroes.getSelectedRow();

        // Comprueba que se haya seleccionado una fila.
        if (fila == -1) {
            return;
        }

        try {

            // Obtiene el identificador de la primera columna.
            Object codigo = tblSuperheroes.getValueAt(fila, 0);

            if (codigo == null) {
                throw new IllegalStateException(
                        "La fila seleccionada no contiene un ID.");
            }

            String id = codigo.toString();

            // Busca el superheroe en las listas del sistema.
            Superheroe heroe = DatosSistema.buscarSuperheroe(id);

            // Comprueba que el registro exista.
            if (heroe == null) {
                throw new IllegalArgumentException(
                        "No se encontro el superheroe seleccionado.");
            }

            // Muestra los datos generales del superheroe.
            lblIdHeroeValor.setText(heroe.getIdHeroe());
            txtNombreHeroico.setText(heroe.getNombreHeroico());
            txtNombreReal.setText(heroe.getNombreReal());
            cmbEstado.setSelectedItem(heroe.getEstado());

            txtSalario.setText(
                    String.valueOf(heroe.getSalarioMensual()));

            // Comprueba si el superheroe es tecnologico.
            if (heroe instanceof HeroeTecnologico) {

                HeroeTecnologico tecnologico =
                        (HeroeTecnologico) heroe;

                cmbTipoHeroe.setSelectedItem("Tecnológico");

                // Actualiza las opciones del formulario.
                actualizarCamposTipoHeroe();

                cmbCaracteristica.setSelectedItem(
                        tecnologico.getNivelTecnologia());

                txtValorCaracteristica.setText(
                        String.valueOf(tecnologico.getCantidadGadgets()));

            // Comprueba si el superheroe es mutante.
            } else if (heroe instanceof HeroeMutante) {

                HeroeMutante mutante = (HeroeMutante) heroe;

                cmbTipoHeroe.setSelectedItem("Mutante");

                // Actualiza las opciones del formulario.
                actualizarCamposTipoHeroe();

                cmbCaracteristica.setSelectedItem(
                        mutante.getTipoMutacion());

                txtValorCaracteristica.setText(
                        String.valueOf(mutante.getControlPoder()));

            // Comprueba si el superheroe es magico.
            } else if (heroe instanceof HeroeMagico) {

                HeroeMagico magico = (HeroeMagico) heroe;

                cmbTipoHeroe.setSelectedItem("Mágico");

                // Actualiza las opciones del formulario.
                actualizarCamposTipoHeroe();

                cmbCaracteristica.setSelectedItem(
                        magico.getTipoMagia());

                txtValorCaracteristica.setText(
                        String.valueOf(magico.getCantidadHechizos()));

            } else {

                throw new IllegalArgumentException(
                        "El tipo de superheroe no es valido.");
            }

        } catch (IllegalArgumentException | IllegalStateException ex) {

            // Muestra un mensaje si ocurre un problema con el registro.
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Error al seleccionar superheroe",
                    JOptionPane.ERROR_MESSAGE);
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

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        cmbTipoHeroe = new javax.swing.JComboBox<>();
        cmbEstado = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        lblCaracteristica = new javax.swing.JLabel();
        cmbCaracteristica = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        lblCantidadControl = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txtNombreHeroico = new javax.swing.JTextField();
        txtNombreReal = new javax.swing.JTextField();
        txtSalario = new javax.swing.JTextField();
        txtValorCaracteristica = new javax.swing.JTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblSuperheroes = new javax.swing.JTable();
        btnNuevo = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnCambiarEstado = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnGuardarArchivo = new javax.swing.JButton();
        btnCargarArchivo = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();
        lblIdHeroeValor = new javax.swing.JLabel();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(jTable2);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        cmbTipoHeroe.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tecnológico", "Mutante", "Mágico" }));
        cmbTipoHeroe.addActionListener(this::cmbTipoHeroeActionPerformed);

        cmbEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Disponible", "En misión", "Recuperación" }));

        jLabel1.setText("Tipo de heroe:");

        jLabel2.setText("Estado");

        lblCaracteristica.setText("Nivel");

        cmbCaracteristica.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Básico", "Intermedio ", "Avanzado ", " " }));
        cmbCaracteristica.addActionListener(this::cmbCaracteristicaActionPerformed);

        jLabel5.setText("Nombre heroico");

        jLabel6.setText("Nombre Real ");

        lblCantidadControl.setText("Cantidad / Control ");

        jLabel9.setText("Salario Mensual ($):");

        txtSalario.addActionListener(this::txtSalarioActionPerformed);

        tblSuperheroes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Nombre heroico ", "Nombre real", "Tipo", "Estado", "Salario", "Bonificación "
            }
        ) {
            boolean[] canEdit = new boolean [] {
                true, true, true, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblSuperheroes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblSuperheroesMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tblSuperheroes);

        btnNuevo.setText("Nuevo");
        btnNuevo.addActionListener(this::btnNuevoActionPerformed);

        btnAgregar.setText("Agregar");
        btnAgregar.addActionListener(this::btnAgregarActionPerformed);

        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(this::btnActualizarActionPerformed);

        btnCambiarEstado.setText("\tCambiar estado");
        btnCambiarEstado.addActionListener(this::btnCambiarEstadoActionPerformed);

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);

        btnGuardarArchivo.setText("Guardar ");
        btnGuardarArchivo.addActionListener(this::btnGuardarArchivoActionPerformed);

        btnCargarArchivo.setText("Cargar ");
        btnCargarArchivo.addActionListener(this::btnCargarArchivoActionPerformed);

        btnVolver.setText("Volver");
        btnVolver.addActionListener(this::btnVolverActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(lblCaracteristica)
                            .addComponent(jLabel2)
                            .addComponent(jLabel6)
                            .addComponent(jLabel9)
                            .addComponent(jLabel5)
                            .addComponent(lblCantidadControl))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(txtNombreReal, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cmbTipoHeroe, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(cmbCaracteristica, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(cmbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNombreHeroico, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblIdHeroeValor, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 482, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(txtSalario, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtValorCaracteristica, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap())))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnGuardarArchivo, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnCargarArchivo, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnCambiarEstado)))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblIdHeroeValor, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtNombreHeroico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))
                        .addGap(19, 19, 19)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(txtNombreReal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(cmbTipoHeroe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(21, 21, 21)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cmbCaracteristica, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblCaracteristica))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(cmbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtSalario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCantidadControl)
                    .addComponent(txtValorCaracteristica, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNuevo)
                    .addComponent(btnAgregar)
                    .addComponent(btnActualizar)
                    .addComponent(btnCambiarEstado))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEliminar)
                    .addComponent(btnGuardarArchivo)
                    .addComponent(btnCargarArchivo)
                    .addComponent(btnVolver))
                .addContainerGap(59, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtSalarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSalarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSalarioActionPerformed

    private void cmbCaracteristicaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbCaracteristicaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbCaracteristicaActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        // Limpia el formulario para registrar un nuevo heroe.
        limpiarFormulario();
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void cmbTipoHeroeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTipoHeroeActionPerformed
        // Actualiza los campos cuando cambia el tipo de heroe.
        actualizarCamposTipoHeroe();
    }//GEN-LAST:event_cmbTipoHeroeActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        
        // Intenta registrar el superheroe.
        try {

            // Crea el objeto con los datos del formulario.
            Superheroe heroe = crearSuperheroeDesdeFormulario();

            // Registra el heroe en la lista correspondiente.
            DatosSistema.agregarSuperheroe(heroe);

            // Muestra el identificador generado automaticamente.
            lblIdHeroeValor.setText(heroe.getIdHeroe());

            // Actualiza la tabla con el nuevo registro.
            cargarTablaSuperheroes();

            // Confirma que el registro fue realizado.
            JOptionPane.showMessageDialog(this,
                    "Superheroe registrado correctamente.\n"
                    + "Identificador: " + heroe.getIdHeroe());
            
            // Limpia el formulario despues de registrar el superheroe.
            limpiarFormulario();

        }        // Muestra el mensaje especifico del dato incorrecto.
        catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Error al registrar",
                    JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btnAgregarActionPerformed

    private void tblSuperheroesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblSuperheroesMouseClicked
        // Muestra los datos del superheroe seleccionado.
        mostrarSuperheroeSeleccionado();
    }//GEN-LAST:event_tblSuperheroesMouseClicked

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
    
        // Intenta actualizar el superheroe seleccionado.
        try {

            // Obtiene el identificador original.
            String id = obtenerIdSeleccionado();

            // Crea el objeto con los datos actualizados.
            Superheroe actualizado =
                    crearSuperheroeDesdeFormulario(id);

            // Actualiza el registro en el sistema.
            DatosSistema.actualizarSuperheroe(actualizado);

            // Refresca la tabla y limpia los campos.
            cargarTablaSuperheroes();
            limpiarFormulario();

            JOptionPane.showMessageDialog(this,
                    "Superheroe actualizado correctamente.\n"
                    + "Identificador: " + id);
        }

             // Muestra el mensaje especifico del dato incorrecto.
        catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Error al actualizar",
                    JOptionPane.ERROR_MESSAGE);
        }   

    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnCambiarEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCambiarEstadoActionPerformed
        
        // Intenta cambiar el estado del superheroe.
        try {

            // Obtiene el ID de la fila seleccionada.
            String id = obtenerIdSeleccionado();

            // Busca el superheroe registrado.
            Superheroe heroe = DatosSistema.buscarSuperheroe(id);

            if (heroe == null) {
                throw new IllegalArgumentException(
                        "No se encontro el superheroe.");
            }

            // Obtiene el nuevo estado seleccionado.
            String nuevoEstado =
                    (String) cmbEstado.getSelectedItem();

            // Actualiza solamente el estado.
            heroe.setEstado(nuevoEstado);

            // Refresca los datos de la tabla.
            cargarTablaSuperheroes();
            limpiarFormulario();

            JOptionPane.showMessageDialog(this,
                    "Estado actualizado correctamente.\n"
                    + "Nuevo estado: " + nuevoEstado);

        } catch (IllegalArgumentException ex) {

            // Informa si el ID o el estado no son validos.
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Error al cambiar estado",
                    JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btnCambiarEstadoActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        
       
        // Intenta eliminar el superheroe seleccionado.
        try {

            // Obtiene el identificador del superheroe.
            String id = obtenerIdSeleccionado();

            // Busca el superheroe en el sistema.
            Superheroe heroe = DatosSistema.buscarSuperheroe(id);

            if (heroe == null) {
                throw new IllegalArgumentException(
                        "No se encontro el superheroe seleccionado.");
            }

            // Solicita confirmacion antes de eliminar.
            int confirmacion = JOptionPane.showConfirmDialog(
                    this,
                    "¿Desea eliminar al superheroe "
                    + heroe.getNombreHeroico() + "?",
                    "Confirmar eliminacion",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

            // Cancela la operacion si el usuario no confirma.
            if (confirmacion != JOptionPane.YES_OPTION) {
                return;
            }

            // Elimina el superheroe de las listas del sistema.
            DatosSistema.eliminarSuperheroe(heroe);

            // Actualiza la tabla y limpia el formulario.
            cargarTablaSuperheroes();
            limpiarFormulario();

            // Guarda la eliminacion en los archivos TXT.
            try {

                ArchivoSuperheroes.guardar();

                JOptionPane.showMessageDialog(this,
                        "Superheroe eliminado correctamente.");

            } catch (IOException ex) {

                // Advierte si no se pudo guardar la eliminacion.
                JOptionPane.showMessageDialog(this,
                        "El superheroe fue eliminado de la lista, "
                        + "pero no se pudo guardar el cambio.\n"
                        + "Al cargar los archivos podria aparecer nuevamente.\n"
                        + ex.getMessage(),
                        "Error al guardar la eliminacion",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (IllegalArgumentException ex) {

            // Informa si no existe una seleccion valida.
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Error al eliminar",
                    JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnGuardarArchivoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarArchivoActionPerformed
        
        // Intenta guardar los superheroes en los archivos TXT.
        try {

            // Solicita confirmacion antes de guardar.
            int opcion = JOptionPane.showConfirmDialog(this,
                    "¿Desea guardar el registro?",
                    "Confirmar guardado",
                    JOptionPane.YES_NO_OPTION);

            if (opcion != JOptionPane.YES_OPTION) {
                return;
            }

            // Guarda los tres tipos de superheroes.
            ArchivoSuperheroes.guardar();

            JOptionPane.showMessageDialog(this,
                    "Superheroes guardados correctamente.");

        } catch (IOException ex) {

            // Controla los errores de escritura.
            JOptionPane.showMessageDialog(this,
                    "No se pudieron guardar los archivos.\n"
                    + ex.getMessage(),
                    "Error al guardar",
                    JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btnGuardarArchivoActionPerformed

    private void btnCargarArchivoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCargarArchivoActionPerformed
        
        // Intenta recuperar los superheroes desde los archivos TXT.
        try {

            // Advierte que los registros actuales seran reemplazados.
            int opcion = JOptionPane.showConfirmDialog(this,
                    "¿Desea cargar los superheroes guardados?\n"
                    + "Los registros actuales seran reemplazados.",
                    "Confirmar carga",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

            if (opcion != JOptionPane.YES_OPTION) {
                return;
            }

            // Recupera los superheroes desde los archivos.
            ArchivoSuperheroes.cargar();

            // Actualiza la tabla y limpia el formulario.
            cargarTablaSuperheroes();
            limpiarFormulario();

            JOptionPane.showMessageDialog(this,
                    "Superheroes cargados correctamente.");

        } catch (IOException | IllegalArgumentException ex) {

            // Controla errores de lectura y datos incorrectos.
            JOptionPane.showMessageDialog(this,
                    "No se pudieron cargar los superheroes.\n"
                    + ex.getMessage(),
                    "Error al cargar",
                    JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btnCargarArchivoActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        
        // Abre nuevamente la ventana principal.
        FrmPrincipal principal = new FrmPrincipal();
        principal.setVisible(true);

        // Cierra solamente la ventana actual.
        dispose();

    }//GEN-LAST:event_btnVolverActionPerformed

    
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
        java.awt.EventQueue.invokeLater(() -> new FrmSuperheroes().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnCambiarEstado;
    private javax.swing.JButton btnCargarArchivo;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardarArchivo;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnVolver;
    private javax.swing.JComboBox<String> cmbCaracteristica;
    private javax.swing.JComboBox<String> cmbEstado;
    private javax.swing.JComboBox<String> cmbTipoHeroe;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JLabel lblCantidadControl;
    private javax.swing.JLabel lblCaracteristica;
    private javax.swing.JLabel lblIdHeroeValor;
    private javax.swing.JTable tblSuperheroes;
    private javax.swing.JTextField txtNombreHeroico;
    private javax.swing.JTextField txtNombreReal;
    private javax.swing.JTextField txtSalario;
    private javax.swing.JTextField txtValorCaracteristica;
    // End of variables declaration//GEN-END:variables
}
