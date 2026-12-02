/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import logica.Superheroe;
import logica.HeroeTecnologico;
import logica.HeroeMutante;
import logica.HeroeMagico;
import logica.EquipoRescate;
import logica.DatosSistema;

import javax.swing.JOptionPane;


/**
 *
 * @author edani
 */
public class FrmReportes extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmReportes.class.getName());

    /**
     * Creates new form FrmReportes
     */
    public FrmReportes() {
        initComponents();
           
        // Centra la ventana en la pantalla.
        setLocationRelativeTo(null);

        // Prepara el area donde se mostraran los reportes.
        txtResultados.setEditable(false);
        txtResultados.setLineWrap(true);
        txtResultados.setWrapStyleWord(true);

        // Muestra un mensaje inicial.
        txtResultados.setText(
                "Seleccione una opcion para generar un reporte.");
        }
    
    
    // Identifica el tipo real de un superheroe.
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

    // Prepara la informacion completa de un superheroe.
    private String datosSuperheroe(Superheroe heroe) {

        StringBuilder datos = new StringBuilder();

        // Agrega los datos generales del heroe.
        datos.append("ID: ").append(heroe.getIdHeroe()).append("\n");
        datos.append("Nombre heroico: ")
                .append(heroe.getNombreHeroico()).append("\n");
        datos.append("Nombre real: ")
                .append(heroe.getNombreReal()).append("\n");
        datos.append("Tipo: ")
                .append(obtenerTipoHeroe(heroe)).append("\n");
        datos.append("Estado: ")
                .append(heroe.getEstado()).append("\n");

        datos.append("Salario mensual: $")
                .append(String.format("%,.2f",
                        heroe.getSalarioMensual())).append("\n");

        // Muestra los datos propios de cada tipo de heroe.
        if (heroe instanceof HeroeTecnologico) {

            HeroeTecnologico tecnologico =
                    (HeroeTecnologico) heroe;

            datos.append("Nivel tecnológico: ")
                    .append(tecnologico.getNivelTecnologia()).append("\n");

            datos.append("Cantidad de gadgets: ")
                    .append(tecnologico.getCantidadGadgets()).append("\n");

        } else if (heroe instanceof HeroeMutante) {

            HeroeMutante mutante = (HeroeMutante) heroe;

            datos.append("Tipo de mutación: ")
                    .append(mutante.getTipoMutacion()).append("\n");

            datos.append("Control del poder: ")
                    .append(mutante.getControlPoder()).append("\n");

        } else if (heroe instanceof HeroeMagico) {

            HeroeMagico magico = (HeroeMagico) heroe;

            datos.append("Tipo de magia: ")
                    .append(magico.getTipoMagia()).append("\n");

            datos.append("Cantidad de hechizos: ")
                    .append(magico.getCantidadHechizos()).append("\n");
        }

        // Calcula la bonificacion mediante polimorfismo.
        datos.append("Bonificación: $")
                .append(String.format("%,.2f",
                        heroe.calcularBonificacion())).append("\n");

        datos.append("----------------------------------------\n");

        return datos.toString();
    }

    // Prepara la informacion completa de un equipo.
    private String datosEquipo(EquipoRescate equipo) {

        StringBuilder datos = new StringBuilder();

        // Muestra los datos generales del equipo.
        datos.append("ID: ")
                .append(equipo.getIdEquipo()).append("\n");

        datos.append("Nombre: ")
                .append(equipo.getNombreEquipo()).append("\n");

        datos.append("Emergencia: ")
                .append(equipo.getTipoEmergencia()).append("\n");

        datos.append("Nivel de amenaza: ")
                .append(equipo.getNivelAmenaza()).append("\n");

        datos.append("Ciudad: ")
                .append(equipo.getCiudadAsignada()).append("\n");

        datos.append("Tecnología especial: ")
                .append(equipo.isUsoTecnologiaEspecial()
                        ? "Sí" : "No").append("\n");

        // Muestra los integrantes registrados en el equipo.
        datos.append("Integrantes:\n");

        for (Superheroe heroe : equipo.getListaSuperheroes()) {

            datos.append(" - ")
                    .append(heroe.getIdHeroe())
                    .append(" | ")
                    .append(heroe.getNombreHeroico())
                    .append("\n");
        }

        // Calcula el costo actual del rescate.
        datos.append("Costo operativo: $")
                .append(String.format("%,.2f",
                        equipo.CalcularCostoRescate())).append("\n");

        datos.append("----------------------------------------\n");

        return datos.toString();
    }

    // Muestra el resultado de un reporte en el formulario.
    private void mostrarResultado(String contenido) {

        txtResultados.setText(contenido);

        // Regresa al inicio del texto.
        txtResultados.setCaretPosition(0);
    }

    
    // REPORTE 1: Muestra todos los superheroes registrados.
    private void reporteTodosHeroes() {

        StringBuilder reporte = new StringBuilder();
        reporte.append("REPORTE DE TODOS LOS SUPERHÉROES\n\n");

        int cantidad = 0;

        // Recorre todos los superheroes de la academia.
        for (Superheroe heroe : DatosSistema.obtenerSuperheroes()) {

            reporte.append(datosSuperheroe(heroe));
            cantidad++;
        }

        if (cantidad == 0) {
            reporte.append("No hay superhéroes registrados.");
        }

        mostrarResultado(reporte.toString());
    }

    // REPORTE 2: Busca un superheroe por identificador.
    private void reporteBuscarHeroe() {

        // Obtiene el identificador escrito por el usuario.
        String id = txtBuscarId.getText().trim();

        if (id.isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe ingresar el ID del superhéroe.");
        }

        StringBuilder reporte = new StringBuilder();
        reporte.append("BÚSQUEDA DE SUPERHÉROE POR ID\n\n");

        boolean encontrado = false;

        // Busca el identificador recorriendo los registros.
        for (Superheroe heroe : DatosSistema.obtenerSuperheroes()) {

            if (heroe.getIdHeroe().equalsIgnoreCase(id)) {

                reporte.append(datosSuperheroe(heroe));
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            reporte.append("No se encontró el superhéroe con ID: ")
                    .append(id);
        }

        mostrarResultado(reporte.toString());
    }

    // REPORTE 3: Muestra los superheroes de un tipo especifico.
    private void reporteHeroesPorTipo() {

        String tipo = (String) cmbTipoHeroe.getSelectedItem();

        if (tipo == null) {
            throw new IllegalArgumentException(
                    "Seleccione un tipo de superhéroe.");
        }

        StringBuilder reporte = new StringBuilder();
        reporte.append("SUPERHÉROES DEL TIPO: ")
                .append(tipo).append("\n\n");

        int cantidad = 0;

        // Recorre la lista y filtra por el tipo seleccionado.
        for (Superheroe heroe : DatosSistema.obtenerSuperheroes()) {

            if (obtenerTipoHeroe(heroe).equals(tipo)) {

                reporte.append(datosSuperheroe(heroe));
                cantidad++;
            }
        }

        if (cantidad == 0) {
            reporte.append("No hay superhéroes de este tipo.");
        }

        mostrarResultado(reporte.toString());
    }

    
    // REPORTE 4: Muestra todos los equipos registrados.
    private void reporteTodosEquipos() {

        StringBuilder reporte = new StringBuilder();
        reporte.append("REPORTE DE TODOS LOS EQUIPOS\n\n");

        int cantidad = 0;

        // Recorre todos los equipos de rescate.
        for (EquipoRescate equipo : DatosSistema.obtenerEquipos()) {

            reporte.append(datosEquipo(equipo));
            cantidad++;
        }

        if (cantidad == 0) {
            reporte.append("No hay equipos registrados.");
        }

        mostrarResultado(reporte.toString());
    }

    // REPORTE 5: Muestra el equipo de mayor costo operativo.
    private void reporteEquipoMayorCosto() {

        EquipoRescate mayor = null;
        double costoMayor = 0;

        // Compara el costo operativo de todos los equipos.
        for (EquipoRescate equipo : DatosSistema.obtenerEquipos()) {

            double costo = equipo.CalcularCostoRescate();

            if (mayor == null || costo > costoMayor) {

                mayor = equipo;
                costoMayor = costo;
            }
        }

        StringBuilder reporte = new StringBuilder();
        reporte.append("EQUIPO DE MAYOR COSTO OPERATIVO\n\n");

        if (mayor == null) {

            reporte.append("No hay equipos registrados.");

        } else {

            // Muestra el equipo con el costo mas alto.
            reporte.append(datosEquipo(mayor));
        }

        mostrarResultado(reporte.toString());
    }

    // REPORTE 6: Busca equipos por tipo de emergencia.
    private void reporteEquiposPorEmergencia() {

        String emergencia =
                (String) cmbTipoEmergencia.getSelectedItem();

        if (emergencia == null) {
            throw new IllegalArgumentException(
                    "Seleccione un tipo de emergencia.");
        }

        StringBuilder reporte = new StringBuilder();

        reporte.append("EQUIPOS POR TIPO DE EMERGENCIA\n");
        reporte.append("Emergencia: ")
                .append(emergencia).append("\n\n");

        int cantidad = 0;

        // Recorre los equipos y compara su emergencia.
        for (EquipoRescate equipo : DatosSistema.obtenerEquipos()) {

            if (equipo.getTipoEmergencia()
                    .equalsIgnoreCase(emergencia)) {

                reporte.append(datosEquipo(equipo));
                cantidad++;
            }
        }

        if (cantidad == 0) {
            reporte.append(
                    "No se encontraron equipos para esta emergencia.");
        }

        mostrarResultado(reporte.toString());
    }

    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        txtBuscarId = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        cmbTipoHeroe = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        cmbTipoEmergencia = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtResultados = new javax.swing.JTextArea();
        jLabel4 = new javax.swing.JLabel();
        btnTodosHeroes = new javax.swing.JButton();
        btnBuscarHeroe = new javax.swing.JButton();
        btnFiltrarTipo = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        btnTodosEquipos = new javax.swing.JButton();
        btnMayorCosto = new javax.swing.JButton();
        btnFiltrarEmergencia = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblTitulo.setText("MÓDULO DE REPORTES");

        jLabel1.setText("ID del héroe");

        jLabel2.setText("Tipo de héroe");

        cmbTipoHeroe.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tecnológico", "Mutante", "Mágico" }));

        jLabel3.setText("Tipo de emergencia");

        cmbTipoEmergencia.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Desastres naturales", "Invasión alienígena", "Amenaza nuclear", "Villano de alto riesgo" }));

        txtResultados.setColumns(20);
        txtResultados.setRows(5);
        jScrollPane1.setViewportView(txtResultados);

        jLabel4.setText("Resultados del reporte");

        btnTodosHeroes.setText("Todos los héroes");
        btnTodosHeroes.addActionListener(this::btnTodosHeroesActionPerformed);

        btnBuscarHeroe.setText("Buscar por ID");
        btnBuscarHeroe.addActionListener(this::btnBuscarHeroeActionPerformed);

        btnFiltrarTipo.setText("Filtrar por tipo");
        btnFiltrarTipo.addActionListener(this::btnFiltrarTipoActionPerformed);

        jLabel5.setText("Reportes de superhéroes");

        jLabel6.setText("Reportes de equipos");

        btnTodosEquipos.setText("Todos los equipos");
        btnTodosEquipos.addActionListener(this::btnTodosEquiposActionPerformed);

        btnMayorCosto.setText("Equipo de mayor costo");
        btnMayorCosto.addActionListener(this::btnMayorCostoActionPerformed);

        btnFiltrarEmergencia.setText("Filtrar por emergencia");
        btnFiltrarEmergencia.addActionListener(this::btnFiltrarEmergenciaActionPerformed);

        btnVolver.setText("Volver");
        btnVolver.addActionListener(this::btnVolverActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnTodosEquipos)
                        .addGap(18, 18, 18)
                        .addComponent(btnMayorCosto)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                        .addComponent(btnFiltrarEmergencia))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addComponent(txtBuscarId, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(40, 40, 40)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(btnBuscarHeroe)
                                            .addComponent(lblTitulo)
                                            .addComponent(jLabel2))
                                        .addGap(21, 21, 21)
                                        .addComponent(btnFiltrarTipo))
                                    .addComponent(cmbTipoHeroe, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jLabel6)
                            .addComponent(jLabel4)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(314, 314, 314)
                                .addComponent(btnVolver))
                            .addComponent(jLabel5)
                            .addComponent(btnTodosHeroes)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(18, 18, 18)
                                .addComponent(cmbTipoEmergencia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitulo)
                .addGap(10, 10, 10)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTodosHeroes)
                    .addComponent(btnBuscarHeroe)
                    .addComponent(btnFiltrarTipo))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBuscarId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbTipoHeroe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTodosEquipos)
                    .addComponent(btnMayorCosto)
                    .addComponent(btnFiltrarEmergencia))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(cmbTipoEmergencia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel4)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 30, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnVolver)))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTodosHeroesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTodosHeroesActionPerformed
     // Muestra todos los superheroes.
        reporteTodosHeroes();
    }//GEN-LAST:event_btnTodosHeroesActionPerformed

    private void btnBuscarHeroeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarHeroeActionPerformed
    // Busca un superheroe y controla los errores.
        try {

            reporteBuscarHeroe();

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Error en la búsqueda",
                    JOptionPane.ERROR_MESSAGE);
        }    
    }//GEN-LAST:event_btnBuscarHeroeActionPerformed

    private void btnFiltrarTipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarTipoActionPerformed
    // Genera el reporte del tipo seleccionado.
            try {

                reporteHeroesPorTipo();

            } catch (IllegalArgumentException ex) {

                JOptionPane.showMessageDialog(this,
                        ex.getMessage(),
                        "Error en el filtro",
                        JOptionPane.ERROR_MESSAGE);
            }
    }//GEN-LAST:event_btnFiltrarTipoActionPerformed

    private void btnTodosEquiposActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTodosEquiposActionPerformed
      // Muestra todos los equipos de rescate.
          reporteTodosEquipos();
    }//GEN-LAST:event_btnTodosEquiposActionPerformed

    private void btnMayorCostoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMayorCostoActionPerformed
      // Muestra el equipo con el mayor costo operativo.
           reporteEquipoMayorCosto();
    }//GEN-LAST:event_btnMayorCostoActionPerformed

    private void btnFiltrarEmergenciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarEmergenciaActionPerformed
       // Busca los equipos de la emergencia seleccionada.
            try {

                reporteEquiposPorEmergencia();

            } catch (IllegalArgumentException ex) {

                JOptionPane.showMessageDialog(this,
                        ex.getMessage(),
                        "Error en el filtro",
                        JOptionPane.ERROR_MESSAGE);
            }
    }//GEN-LAST:event_btnFiltrarEmergenciaActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
         // Abre nuevamente el menu principal.
            FrmPrincipal principal = new FrmPrincipal();
            principal.setVisible(true);

            // Cierra la ventana de reportes.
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
        java.awt.EventQueue.invokeLater(() -> new FrmReportes().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscarHeroe;
    private javax.swing.JButton btnFiltrarEmergencia;
    private javax.swing.JButton btnFiltrarTipo;
    private javax.swing.JButton btnMayorCosto;
    private javax.swing.JButton btnTodosEquipos;
    private javax.swing.JButton btnTodosHeroes;
    private javax.swing.JButton btnVolver;
    private javax.swing.JComboBox<String> cmbTipoEmergencia;
    private javax.swing.JComboBox<String> cmbTipoHeroe;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTextField txtBuscarId;
    private javax.swing.JTextArea txtResultados;
    // End of variables declaration//GEN-END:variables
}
