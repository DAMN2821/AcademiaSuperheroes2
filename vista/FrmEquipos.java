/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista; // Declara que este formulario pertenece al paquete vista del sistema.

import java.util.ArrayList; // Permite crear la lista temporal de superheroes que formaran el equipo.

// Clases necesarias para trabajar con los superheroes.
import logica.Superheroe; // Permite usar los atributos y metodos comunes de cualquier superheroe.
import logica.HeroeTecnologico; // Permite reconocer a los heroes de tipo tecnologico.
import logica.HeroeMutante; // Permite reconocer a los heroes de tipo mutante.
import logica.HeroeMagico; // Permite reconocer a los heroes de tipo magico.
import logica.DatosSistema; // Da acceso a las listas compartidas de heroes y equipos.

// Clase utilizada para crear los equipos de rescate.
import logica.EquipoRescate; // Permite crear y consultar objetos de equipos de rescate.

// Herramientas para mostrar mensajes y actualizar tablas.
import javax.swing.JOptionPane; // Importa los cuadros de dialogo para confirmaciones y errores.
import javax.swing.table.DefaultTableModel; // Permite modificar las filas que aparecen en las tablas.

// Clase para guardar y cargar los equipos.
import archivos.ArchivoEquipos; // Permite guardar y recuperar equipos mediante el archivo TXT.

// Permite controlar los errores de archivos.
import java.io.IOException; // Permite capturar fallos al leer o guardar el archivo de equipos.


/**
 *
 * @author edani
 */
public class FrmEquipos extends javax.swing.JFrame { // Declara el formulario Swing de equipos; hereda las funciones de JFrame.
    
    // Lista temporal para guardar los integrantes seleccionados.
private final ArrayList<Superheroe> integrantesSeleccionados // Declara una lista privada que no puede reasignarse para almacenar integrantes elegidos.
        = new ArrayList<>(); // Inicializa la lista temporal vacia de superheroes.
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmEquipos.class.getName()); // Prepara el registrador de mensajes y posibles errores del formulario.

    /**
     * Creates new form FrmEquipos
     */
    public FrmEquipos() { // Constructor que se ejecuta al abrir el formulario de equipos.
        initComponents(); // Crea los controles y aplica el diseno generado por NetBeans.
        
        // Centra la ventana en la pantalla.
        setLocationRelativeTo(null); // Centra la ventana respecto de la pantalla.

        // Muestra los superheroes registrados en la academia.
        cargarTablaDisponibles(); // Llena la tabla de superheroes disponibles en la academia.

        // Muestra los integrantes seleccionados.
        cargarTablaIntegrantes(); // Prepara la tabla de integrantes seleccionados.
        
        // Muestra los equipos registrados.
        cargarEquiposRegistrados();  // Llena el selector con los ID de equipos ya registrados.
    
     } // Termina el constructor que prepara la ventana.
    
    
    // Metodo para buscar el equipo seleccionado.
    private EquipoRescate obtenerEquipoSeleccionado() { // Inicia el metodo que localiza el equipo elegido en el desplegable.

        // Obtiene el identificador seleccionado.
        String id = (String) cmbEquiposRegistrados.getSelectedItem(); // Lee el ID seleccionado del JComboBox y lo convierte a String.

        // Comprueba que se haya seleccionado un equipo.
        if (id == null || id.equals("Seleccione un equipo")) { // Verifica que se haya elegido un equipo y no la opcion inicial.

            throw new IllegalArgumentException( // Prepara una excepcion por no seleccionar un equipo valido.
                    "Debe seleccionar un equipo registrado."); // Explica que debe elegirse un equipo previamente registrado.
        } // Cierra el bloque de instrucciones anterior.

        // Busca el equipo en el sistema.
        EquipoRescate equipo = DatosSistema.buscarEquipo(id); // Busca el equipo registrado que tenga el ID seleccionado.

        if (equipo == null) { // Comprueba si la busqueda no encontro ningun equipo.

            throw new IllegalArgumentException( // Prepara un error si el ID ya no pertenece a un equipo existente.
                    "No se encontro el equipo seleccionado."); // Indica que el equipo seleccionado no esta registrado.
        } // Cierra el bloque de instrucciones anterior.

        return equipo; // Devuelve el objeto EquipoRescate encontrado para usarlo en otra operacion.
    } // Termina el metodo que obtiene el equipo seleccionado.

    
    // Metodo para mostrar los datos de un equipo registrado.
    private void mostrarEquipoSeleccionado() { // Inicia el metodo que muestra en pantalla los datos del equipo elegido.

        // Comprueba que se haya elegido un equipo.
        String id = (String) cmbEquiposRegistrados.getSelectedItem(); // Lee el ID actual del desplegable de equipos.

        if (id == null || id.equals("Seleccione un equipo")) { // Evita intentar cargar datos cuando no se selecciono un equipo.
            return; // Abandona el metodo sin hacer cambios si se eligio la opcion inicial.
        } // Cierra el bloque de instrucciones anterior.

        try { // Intenta mostrar los datos y controlar posibles errores de seleccion.

            // Busca el equipo seleccionado.
            EquipoRescate equipo = obtenerEquipoSeleccionado(); // Recupera el objeto del equipo que corresponde al ID elegido.

            // Muestra sus datos generales.
            lblIdEquipoValor.setText(equipo.getIdEquipo()); // Coloca el ID del equipo en la etiqueta no editable.
            txtNombreEquipo.setText(equipo.getNombreEquipo()); // Muestra el nombre del equipo en su campo de texto.
            txtCiudadAsignada.setText(equipo.getCiudadAsignada()); // Muestra la ciudad asignada en su campo de texto.

            cmbTipoEmergencia.setSelectedItem( // Indica al JComboBox el tipo de emergencia que debe seleccionar.
                    equipo.getTipoEmergencia()); // Obtiene el tipo de emergencia guardado en el equipo.

            cmbNivelAmenaza.setSelectedItem( // Indica al JComboBox el nivel de amenaza que debe seleccionar.
                    equipo.getNivelAmenaza()); // Obtiene el nivel de amenaza guardado en el equipo.

            chkTecnologiaEspecial.setSelected( // Marca o desmarca la casilla de tecnologia especial segun el equipo.
                    equipo.isUsoTecnologiaEspecial()); // Recupera si el equipo utiliza tecnologia especial.

            // Recupera los integrantes del equipo.
            integrantesSeleccionados.clear(); // Quita los integrantes temporales de la seleccion anterior.
            integrantesSeleccionados.addAll( // Comienza a copiar a la lista temporal los integrantes del equipo.
                    equipo.getListaSuperheroes()); // Obtiene todos los integrantes que ya tenia registrados el equipo.

            // Actualiza las dos tablas.
            cargarTablaDisponibles(); // Actualiza la tabla de heroes que pueden agregarse.
            cargarTablaIntegrantes(); // Actualiza la tabla de integrantes del equipo seleccionado.

            // Muestra el costo operativo del equipo.
            txtCostoOperativo.setText( // Prepara el campo que mostrara el costo operativo.
                    String.format("%,.2f", // Aplica formato numerico con separador de miles y dos decimales.
                            equipo.CalcularCostoRescate())); // Calcula el costo actual del equipo y completa el texto del campo.

        } catch (IllegalArgumentException ex) { // Captura los errores de validacion o seleccion del equipo.

            // Muestra el error encontrado.
            JOptionPane.showMessageDialog(this, // Abre un cuadro de mensaje para informar el problema.
                    ex.getMessage(), // Muestra el texto del error capturado.
                    "Error al seleccionar equipo", // Establece el titulo del cuadro de error de seleccion.
                    JOptionPane.ERROR_MESSAGE); // Utiliza el icono de error en el cuadro de dialogo.
        } // Cierra el bloque de instrucciones anterior.
    } // Termina el metodo que muestra el equipo seleccionado.

    
    // Metodo para preparar los datos actualizados de un equipo.
    private EquipoRescate crearEquipoActualizado(String id) { // Recibe el ID original para crear la version actualizada del equipo.

        // Obtiene los datos del formulario.
        String nombre = txtNombreEquipo.getText().trim(); // Obtiene el nombre escrito y quita espacios al inicio y al final.
        String ciudad = txtCiudadAsignada.getText().trim(); // Obtiene la ciudad escrita y quita los espacios exteriores.

        String emergencia = // Declara la variable del tipo de emergencia seleccionado.
                (String) cmbTipoEmergencia.getSelectedItem(); // Lee del JComboBox la emergencia elegida por el usuario.

        String amenaza = // Declara la variable del nivel de amenaza seleccionado.
                (String) cmbNivelAmenaza.getSelectedItem(); // Lee del JComboBox el nivel de amenaza elegido.

        boolean tecnologia = chkTecnologiaEspecial.isSelected(); // Guarda true si esta marcada la casilla de tecnologia especial.

        // Comprueba los campos obligatorios.
        if (nombre.isEmpty()) { // Comprueba que el usuario no haya dejado vacio el nombre del equipo.
            throw new IllegalArgumentException( // Lanza una excepcion para impedir continuar con un dato incorrecto.
                    "Debe ingresar el nombre del equipo."); // Indica que falta ingresar el nombre del equipo.
        } // Cierra el bloque de instrucciones anterior.

        if (ciudad.isEmpty()) { // Comprueba que el usuario haya escrito una ciudad.
            throw new IllegalArgumentException( // Lanza una excepcion para impedir continuar con un dato incorrecto.
                    "Debe ingresar la ciudad asignada."); // Indica que falta la ciudad asignada al equipo.
        } // Cierra el bloque de instrucciones anterior.

        if (integrantesSeleccionados.isEmpty()) { // Comprueba que se haya incluido al menos un superheroe.
            throw new IllegalArgumentException( // Lanza una excepcion para impedir continuar con un dato incorrecto.
                    "Debe agregar al menos un integrante."); // Indica que debe elegirse por lo menos un integrante.
        } // Cierra el bloque de instrucciones anterior.

        // Comprueba que los integrantes sigan registrados.
        ArrayList<Superheroe> integrantes = new ArrayList<>(); // Prepara una nueva lista para almacenar integrantes que sigan registrados.

        for (Superheroe heroe : integrantesSeleccionados) { // Revisa uno por uno los heroes seleccionados para este equipo.

            Superheroe registrado = // Declara la referencia al heroe buscado en el sistema.
                    DatosSistema.buscarSuperheroe(heroe.getIdHeroe()); // Busca el heroe por ID para comprobar que todavia existe.

            if (registrado == null) { // Comprueba si uno de los heroes elegidos ya no esta registrado.
                throw new IllegalArgumentException( // Lanza una excepcion para impedir continuar con un dato incorrecto.
                        "Uno de los integrantes ya no esta registrado."); // Explica que se encontro un integrante que ya fue eliminado.
            } // Cierra el bloque de instrucciones anterior.

            integrantes.add(registrado); // Agrega a la lista la version actual del heroe registrado.
        } // Cierra el bloque de instrucciones anterior.

        // Reconstruye el equipo conservando su identificador.
        // El constructor tambien valida los demas datos.
        return new EquipoRescate( // Construye una nueva version del equipo manteniendo el ID existente.
                id, // Envia al constructor el ID original del equipo.
                nombre, // Envia el nombre que se escribio en el formulario.
                emergencia, // Envia el tipo de emergencia seleccionado.
                integrantes, // Envia la lista de superheroes existentes que integraran el equipo.
                amenaza, // Envia el nivel de amenaza elegido.
                ciudad, // Envia la ciudad asignada al equipo.
                tecnologia); // Envia si utiliza tecnologia especial y termina el constructor.
    } // Termina la preparacion del equipo actualizado.

    
    // Metodo para cargar los equipos registrados en el JComboBox.
    private void cargarEquiposRegistrados() { // Inicia el metodo que llena el JComboBox de equipos registrados.

        // Elimina las opciones anteriores.
        cmbEquiposRegistrados.removeAllItems(); // Elimina las opciones anteriores para evitar duplicados.

        // Agrega la opcion inicial.
        cmbEquiposRegistrados.addItem("Seleccione un equipo"); // Agrega la opcion que indica que aun no se eligio un equipo.

        // Recorre los equipos registrados en el sistema.
        for (EquipoRescate equipo : DatosSistema.obtenerEquipos()) { // Recorre todos los equipos que se encuentran registrados.

            // Agrega el identificador de cada equipo.
            cmbEquiposRegistrados.addItem(equipo.getIdEquipo()); // Agrega el ID del equipo actual como opcion del desplegable.
        } // Cierra el bloque de instrucciones anterior.

        // Deja seleccionada la opcion inicial.
        cmbEquiposRegistrados.setSelectedIndex(0); // Deja elegida la primera opcion para iniciar sin equipo seleccionado.
    } // Termina el metodo que actualiza el desplegable.

    
    // Metodo para preparar el registro de un nuevo equipo.
    private void limpiarFormularioEquipo() { // Inicia el metodo que limpia los datos para registrar otro equipo.

        // Limpia los campos de texto.
        lblIdEquipoValor.setText(""); // Borra el identificador que se muestra en la etiqueta.
        txtNombreEquipo.setText(""); // Borra el nombre que estaba escrito en el formulario.
        txtCiudadAsignada.setText(""); // Borra la ciudad asignada mostrada anteriormente.
        txtCostoOperativo.setText(""); // Borra el costo operativo que estaba calculado.

        // Restablece las opciones iniciales.
        cmbTipoEmergencia.setSelectedIndex(0); // Selecciona la primera opcion de tipos de emergencia.
        cmbNivelAmenaza.setSelectedIndex(0); // Selecciona el primer nivel de amenaza.

        // Desmarca el uso de tecnologia especial.
        chkTecnologiaEspecial.setSelected(false); // Desmarca la casilla de uso de tecnologia especial.

        // Limpia los integrantes seleccionados.
        integrantesSeleccionados.clear(); // Vacia la lista temporal de integrantes elegidos.

        // Actualiza las dos tablas.
        cargarTablaDisponibles(); // Actualiza la tabla de heroes disponibles.
        cargarTablaIntegrantes(); // Actualiza la tabla que muestra los integrantes seleccionados.

        // Coloca el cursor en el nombre del equipo.
        txtNombreEquipo.requestFocusInWindow(); // Situa el cursor en el campo del nombre para facilitar el registro.
    } // Termina el metodo que limpia el formulario.

    
    // Metodo para identificar el tipo de superheroe.
    private String obtenerTipoHeroe(Superheroe heroe) { // Inicia el metodo que devuelve el tipo real de un superheroe.

        if (heroe instanceof HeroeTecnologico) { // Comprueba si el objeto corresponde a un heroe tecnologico.
            return "Tecnológico"; // Devuelve el nombre del tipo Tecnologico.

        } else if (heroe instanceof HeroeMutante) { // Comprueba si el objeto corresponde a un heroe mutante.
            return "Mutante"; // Devuelve el nombre del tipo Mutante.

        } else if (heroe instanceof HeroeMagico) { // Comprueba si el objeto corresponde a un heroe magico.
            return "Mágico"; // Devuelve el nombre del tipo Magico.
        } // Cierra el bloque de instrucciones anterior.

        return "Sin definir"; // Devuelve un texto alternativo si el objeto no coincide con esos tipos.
    } // Finaliza este metodo o cierra la clase.

    // Metodo para mostrar los superheroes que podemos seleccionar.
    private void cargarTablaDisponibles() { // Inicia el metodo que llena la tabla de superheroes disponibles.

        // Obtiene el modelo de la primera tabla.
        DefaultTableModel modelo = // Declara la referencia al modelo que controla la tabla.
                (DefaultTableModel) tblDisponibles.getModel(); // Recupera el modelo actual de la tabla de disponibles.

        // Limpia las filas para evitar datos repetidos.
        modelo.setRowCount(0); // Elimina todas las filas mostradas antes de volver a cargarlas.

        // Recorre todos los superheroes registrados.
        for (Superheroe heroe : DatosSistema.obtenerSuperheroes()) { // Recorre todos los superheroes que tiene registrados la academia.

            // Solo muestra los que no estan seleccionados.
            if (!integrantesSeleccionados.contains(heroe)) { // Excluye de disponibles a los heroes que ya se eligieron como integrantes.

                modelo.addRow(new Object[]{ // Agrega una nueva fila con los datos del superheroe disponible.
                    heroe.getIdHeroe(), // Coloca el ID en la primera columna.
                    heroe.getNombreHeroico(), // Coloca el nombre heroico en la segunda columna.
                    obtenerTipoHeroe(heroe), // Coloca el tipo de heroe en la tercera columna.
                    heroe.getEstado() // Coloca el estado del heroe en la cuarta columna.
                }); // Completa la fila de datos que se agregara a la tabla.
            } // Cierra el bloque de instrucciones anterior.
        } // Cierra el bloque de instrucciones anterior.
    } // Termina el metodo que actualiza la tabla de disponibles.

    // Metodo para mostrar los integrantes seleccionados.
    private void cargarTablaIntegrantes() { // Inicia el metodo que llena la tabla de integrantes elegidos.

        // Obtiene el modelo de la segunda tabla.
        DefaultTableModel modelo = // Declara la referencia al modelo de la tabla de integrantes.
                (DefaultTableModel) tblIntegrantes.getModel(); // Obtiene el modelo actual de la tabla de integrantes.

        // Elimina las filas anteriores.
        modelo.setRowCount(0); // Vacia sus filas anteriores para no duplicar datos.

        // Recorre los superheroes seleccionados para el equipo.
        for (Superheroe heroe : integrantesSeleccionados) { // Recorre los superheroes que integran la seleccion temporal.

            modelo.addRow(new Object[]{ // Agrega a la tabla una fila por cada integrante seleccionado.
                heroe.getIdHeroe(), // Coloca el ID del integrante en la primera columna.
                heroe.getNombreHeroico(), // Coloca el nombre heroico en la segunda columna.
                obtenerTipoHeroe(heroe), // Coloca el tipo de superheroe en la tercera columna.
                heroe.getEstado() // Coloca su estado actual en la cuarta columna.
            }); // Completa la fila del integrante actual.
        } // Cierra el bloque de instrucciones anterior.
    } // Finaliza el metodo de carga de la tabla de integrantes.


    
    
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked") // Evita advertencias del compilador sobre operaciones genericas no verificadas.
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() { // Inicia el metodo generado por NetBeans que crea el formulario visual.

        jLabel1 = new javax.swing.JLabel(); // Crea titulo principal del modulo de equipos para utilizarlo en la ventana.
        btnVolver = new javax.swing.JButton(); // Crea boton Volver para utilizarlo en la ventana.
        jLabel3 = new javax.swing.JLabel(); // Crea etiqueta del nombre del equipo para utilizarlo en la ventana.
        jLabel4 = new javax.swing.JLabel(); // Crea etiqueta del tipo de emergencia para utilizarlo en la ventana.
        jLabel5 = new javax.swing.JLabel(); // Crea etiqueta del nivel de amenaza para utilizarlo en la ventana.
        jLabel6 = new javax.swing.JLabel(); // Crea etiqueta de la ciudad asignada para utilizarlo en la ventana.
        jLabel7 = new javax.swing.JLabel(); // Crea etiqueta de tecnologia especial para utilizarlo en la ventana.
        jLabel8 = new javax.swing.JLabel(); // Crea etiqueta del costo operativo para utilizarlo en la ventana.
        txtNombreEquipo = new javax.swing.JTextField(); // Crea campo del nombre del equipo para utilizarlo en la ventana.
        cmbTipoEmergencia = new javax.swing.JComboBox<>(); // Crea selector del tipo de emergencia para utilizarlo en la ventana.
        cmbNivelAmenaza = new javax.swing.JComboBox<>(); // Crea selector del nivel de amenaza para utilizarlo en la ventana.
        txtCiudadAsignada = new javax.swing.JTextField(); // Crea campo de la ciudad asignada para utilizarlo en la ventana.
        chkTecnologiaEspecial = new javax.swing.JCheckBox(); // Crea casilla de tecnologia especial para utilizarlo en la ventana.
        txtCostoOperativo = new javax.swing.JTextField(); // Crea campo del costo operativo para utilizarlo en la ventana.
        jScrollPane1 = new javax.swing.JScrollPane(); // Crea panel de desplazamiento de la tabla de disponibles para utilizarlo en la ventana.
        tblDisponibles = new javax.swing.JTable(); // Crea tabla de superheroes disponibles para utilizarlo en la ventana.
        jScrollPane2 = new javax.swing.JScrollPane(); // Crea panel de desplazamiento de integrantes para utilizarlo en la ventana.
        tblIntegrantes = new javax.swing.JTable(); // Crea tabla de integrantes elegidos para utilizarlo en la ventana.
        btnAgregarIntegrante = new javax.swing.JButton(); // Crea boton que agrega un integrante para utilizarlo en la ventana.
        btnQuitarIntegrante = new javax.swing.JButton(); // Crea boton que quita un integrante para utilizarlo en la ventana.
        btnNuevoEquipo = new javax.swing.JButton(); // Crea boton Nuevo equipo para utilizarlo en la ventana.
        btnAgregarEquipo = new javax.swing.JButton(); // Crea boton que registra el equipo para utilizarlo en la ventana.
        btnActualizarEquipo = new javax.swing.JButton(); // Crea boton de actualizacion del equipo para utilizarlo en la ventana.
        btnEliminarEquipo = new javax.swing.JButton(); // Crea boton que elimina el equipo para utilizarlo en la ventana.
        btnGuardarEquipo = new javax.swing.JButton(); // Crea boton que guarda los equipos para utilizarlo en la ventana.
        btnCargarEquipo = new javax.swing.JButton(); // Crea boton que carga los equipos para utilizarlo en la ventana.
        jLabel9 = new javax.swing.JLabel(); // Crea titulo de la tabla de superheroes registrados para utilizarlo en la ventana.
        jLabel10 = new javax.swing.JLabel(); // Crea titulo de la tabla de integrantes para utilizarlo en la ventana.
        cmbEquiposRegistrados = new javax.swing.JComboBox<>(); // Crea selector de equipos registrados para utilizarlo en la ventana.
        jLabel11 = new javax.swing.JLabel(); // Crea etiqueta del selector de equipos registrados para utilizarlo en la ventana.
        lblIdEquipoValor = new javax.swing.JLabel(); // Crea etiqueta que muestra el ID automatico para utilizarlo en la ventana.

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE); // Indica que al cerrar esta ventana se libera el formulario.
        setTitle("Gestión de Equipos de Rescate"); // Establece el titulo de la ventana de gestion de equipos.

        jLabel1.setText("GESTIÓN DE EQUIPOS DE RESCATE"); // Coloca el titulo principal visible en la ventana.

        btnVolver.setText("Volver"); // Escribe el texto visible de boton Volver.
        btnVolver.addActionListener(this::btnVolverActionPerformed); // Conecta boton Volver con su metodo de accion al pulsarlo.

        jLabel3.setText("Nombre del equipo"); // Escribe el texto visible de etiqueta del nombre del equipo.

        jLabel4.setText("Tipo de emergencia"); // Escribe el texto visible de etiqueta del tipo de emergencia.

        jLabel5.setText("Nivel de amenaza"); // Escribe el texto visible de etiqueta del nivel de amenaza.

        jLabel6.setText("Ciudad asignada"); // Escribe el texto visible de etiqueta de la ciudad asignada.

        jLabel7.setText("Tecnología especial"); // Escribe el texto visible de etiqueta de tecnologia especial.

        jLabel8.setText("Costo operativo ($)"); // Escribe el texto visible de etiqueta del costo operativo.

        cmbTipoEmergencia.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Desastres naturales", "Invasión alienígena", "Amenaza nuclear", "Villano de alto riesgo" })); // Define las cuatro emergencias posibles dentro del combo.

        cmbNivelAmenaza.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Baja", "Media", "Alta" })); // Define los tres niveles de amenaza que permite seleccionar el combo.

        txtCiudadAsignada.addActionListener(this::txtCiudadAsignadaActionPerformed); // Asocia una accion al evento del campo de ciudad.

        chkTecnologiaEspecial.setText("Si"); // Muestra Si como texto de la casilla de tecnologia especial.

        txtCostoOperativo.setEditable(false); // Impide escribir manualmente en el campo que muestra el costo.

        tblDisponibles.setModel(new javax.swing.table.DefaultTableModel( // Comienza la configuracion del modelo de la tabla de heroes disponibles.
            new Object [][] { // Declara filas iniciales del modelo de la tabla.
                {null, null, null, null}, // Define una fila inicial vacia con cuatro columnas.
                {null, null, null, null}, // Define una fila inicial vacia con cuatro columnas.
                {null, null, null, null}, // Define una fila inicial vacia con cuatro columnas.
                {null, null, null, null} // Define una fila inicial vacia con cuatro columnas.
            }, // Continua preparando los parametros de la llamada actual.
            new String [] { // Declara los nombres de las columnas de la tabla de disponibles.
                "ID", "Nombre", "Tipo", "Estado" // Establece los nombres que aparecen en los encabezados de la tabla.
            } // Cierra el bloque de instrucciones anterior.
        ) { // Abre la configuracion adicional del modelo de la primera tabla.
            boolean[] canEdit = new boolean [] { // Declara los valores que indican si cada columna puede editarse.
                false, false, false, false // Indica que las cuatro columnas de la tabla no se pueden modificar.
            }; // Termina la inicializacion de esta variable.

            public boolean isCellEditable(int rowIndex, int columnIndex) { // Declara el metodo que determina si una celda permite edicion.
                return canEdit [columnIndex]; // Devuelve la configuracion de edicion para la columna solicitada.
            } // Cierra el bloque de instrucciones anterior.
        }); // Termina la definicion del modelo de la primera tabla.
        jScrollPane1.setViewportView(tblDisponibles); // Coloca la primera tabla dentro de su panel de desplazamiento.

        tblIntegrantes.setModel(new javax.swing.table.DefaultTableModel( // Comienza la configuracion del modelo de la tabla de integrantes.
            new Object [][] { // Define las filas iniciales del modelo de la tabla.
                {null, null, null, null}, // Define una fila inicial vacia con cuatro columnas.
                {null, null, null, null}, // Define una fila inicial vacia con cuatro columnas.
                {null, null, null, null}, // Define una fila inicial vacia con cuatro columnas.
                {null, null, null, null} // Define una fila inicial vacia con cuatro columnas.
            }, // Continua preparando los parametros de la llamada actual.
            new String [] { // Define los nombres de las columnas de la tabla de integrantes.
                "ID", "Nombre", "Tipo ", "Estado" // Establece los nombres que aparecen en los encabezados de la tabla.
            } // Cierra el bloque de instrucciones anterior.
        )); // Finaliza la configuracion del modelo de la segunda tabla.
        jScrollPane2.setViewportView(tblIntegrantes); // Coloca la tabla de integrantes dentro de su panel de desplazamiento.

        btnAgregarIntegrante.setText("Agregar "); // Escribe el texto visible de boton que agrega un integrante.
        btnAgregarIntegrante.addActionListener(this::btnAgregarIntegranteActionPerformed); // Conecta boton que agrega un integrante con su metodo de accion al pulsarlo.

        btnQuitarIntegrante.setText("Quitar "); // Escribe el texto visible de boton que quita un integrante.
        btnQuitarIntegrante.addActionListener(this::btnQuitarIntegranteActionPerformed); // Conecta boton que quita un integrante con su metodo de accion al pulsarlo.

        btnNuevoEquipo.setText("Nuevo"); // Escribe el texto visible de boton Nuevo equipo.
        btnNuevoEquipo.addActionListener(this::btnNuevoEquipoActionPerformed); // Conecta boton Nuevo equipo con su metodo de accion al pulsarlo.

        btnAgregarEquipo.setText("Agregar equipo"); // Escribe el texto visible de boton que registra el equipo.
        btnAgregarEquipo.addActionListener(this::btnAgregarEquipoActionPerformed); // Conecta boton que registra el equipo con su metodo de accion al pulsarlo.

        btnActualizarEquipo.setText("Actualizar"); // Escribe el texto visible de boton de actualizacion del equipo.
        btnActualizarEquipo.addActionListener(this::btnActualizarEquipoActionPerformed); // Conecta boton de actualizacion del equipo con su metodo de accion al pulsarlo.

        btnEliminarEquipo.setText("Eliminar"); // Escribe el texto visible de boton que elimina el equipo.
        btnEliminarEquipo.addActionListener(this::btnEliminarEquipoActionPerformed); // Conecta boton que elimina el equipo con su metodo de accion al pulsarlo.

        btnGuardarEquipo.setText("Guardar"); // Escribe el texto visible de boton que guarda los equipos.
        btnGuardarEquipo.addActionListener(this::btnGuardarEquipoActionPerformed); // Conecta boton que guarda los equipos con su metodo de accion al pulsarlo.

        btnCargarEquipo.setText("Cargar"); // Escribe el texto visible de boton que carga los equipos.
        btnCargarEquipo.addActionListener(this::btnCargarEquipoActionPerformed); // Conecta boton que carga los equipos con su metodo de accion al pulsarlo.

        jLabel9.setText("SUPERHÉROES REGISTRADOS"); // Escribe el texto visible de titulo de la tabla de superheroes registrados.

        jLabel10.setText("INTEGRANTES DEL EQUIPO"); // Escribe el texto visible de titulo de la tabla de integrantes.

        cmbEquiposRegistrados.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione un equipo" })); // Coloca la opcion inicial dentro del selector de equipos.
        cmbEquiposRegistrados.addActionListener(this::cmbEquiposRegistradosActionPerformed); // Conecta la seleccion del combo con su evento correspondiente.

        jLabel11.setText("Equipo registrado:"); // Muestra la etiqueta Equipo registrado junto al selector.

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane()); // Crea el administrador GroupLayout de posiciones de este formulario.
        getContentPane().setLayout(layout); // Asigna GroupLayout al contenido de la ventana.
        layout.setHorizontalGroup( // Comienza a definir la distribucion horizontal de los controles.
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Crea un grupo de componentes colocados en paralelo.
            .addGroup(layout.createSequentialGroup() // Inicia una secuencia de controles colocados uno despues de otro.
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Agrupa controles que comparten una alineacion en la distribucion.
                    .addGroup(layout.createSequentialGroup() // Inicia una secuencia de controles colocados uno despues de otro.
                        .addGap(16, 16, 16) // Agrega un espacio de 16 pixeles entre los componentes.
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Agrupa controles que comparten una alineacion en la distribucion.
                            .addGroup(layout.createSequentialGroup() // Inicia una secuencia de controles colocados uno despues de otro.
                                .addComponent(btnGuardarEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca boton que guarda los equipos en el grupo del diseno visual.
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED) // Inserta una separacion preferida entre los componentes del formulario.
                                .addComponent(btnCargarEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca boton que carga los equipos en el grupo del diseno visual.
                                .addGap(18, 18, 18) // Agrega un espacio de 18 pixeles entre los componentes.
                                .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)) // Coloca boton Volver en el grupo del diseno visual.
                            .addGroup(layout.createSequentialGroup() // Inicia una secuencia de controles colocados uno despues de otro.
                                .addComponent(btnNuevoEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca boton Nuevo equipo en el grupo del diseno visual.
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED) // Inserta una separacion preferida entre los componentes del formulario.
                                .addComponent(btnAgregarEquipo) // Coloca boton que registra el equipo en el grupo del diseno visual.
                                .addGap(18, 18, 18) // Agrega un espacio de 18 pixeles entre los componentes.
                                .addComponent(btnActualizarEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca boton de actualizacion del equipo en el grupo del diseno visual.
                                .addGap(18, 18, 18) // Agrega un espacio de 18 pixeles entre los componentes.
                                .addComponent(btnEliminarEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)) // Coloca boton que elimina el equipo en el grupo del diseno visual.
                            .addComponent(jLabel5) // Coloca etiqueta del nivel de amenaza en el grupo del diseno visual.
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false) // Agrega un grupo de controles alineados hacia el extremo final.
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup() // Inicia una secuencia de controles colocados uno despues de otro.
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Agrupa controles que comparten una alineacion en la distribucion.
                                        .addGroup(layout.createSequentialGroup() // Inicia una secuencia de controles colocados uno despues de otro.
                                            .addGap(460, 460, 460) // Agrega un espacio de 460 pixeles entre los componentes.
                                            .addComponent(chkTecnologiaEspecial)) // Coloca casilla de tecnologia especial en el grupo del diseno visual.
                                        .addGroup(layout.createSequentialGroup() // Inicia una secuencia de controles colocados uno despues de otro.
                                            .addGap(323, 323, 323) // Agrega un espacio de 323 pixeles entre los componentes.
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Agrupa controles que comparten una alineacion en la distribucion.
                                                .addComponent(jLabel8) // Coloca etiqueta del costo operativo en el grupo del diseno visual.
                                                .addComponent(jLabel7) // Coloca etiqueta de tecnologia especial en el grupo del diseno visual.
                                                .addComponent(jLabel11)))) // Coloca etiqueta del selector de equipos registrados en el grupo del diseno visual.
                                    .addGap(0, 0, Short.MAX_VALUE)) // Agrega un espacio de 0 pixeles entre los componentes.
                                .addGroup(layout.createSequentialGroup() // Inicia una secuencia de controles colocados uno despues de otro.
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Agrupa controles que comparten una alineacion en la distribucion.
                                        .addGroup(layout.createSequentialGroup() // Inicia una secuencia de controles colocados uno despues de otro.
                                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 311, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca panel de desplazamiento de la tabla de disponibles en el grupo del diseno visual.
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED) // Inserta una separacion preferida entre los componentes del formulario.
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false) // Agrupa controles que comparten una alineacion en la distribucion.
                                                .addComponent(btnAgregarIntegrante, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE) // Coloca boton que agrega un integrante en el grupo del diseno visual.
                                                .addComponent(btnQuitarIntegrante, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))) // Coloca boton que quita un integrante en el grupo del diseno visual.
                                        .addGroup(layout.createSequentialGroup() // Inicia una secuencia de controles colocados uno despues de otro.
                                            .addGap(133, 133, 133) // Agrega un espacio de 133 pixeles entre los componentes.
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING) // Agrega un grupo de controles alineados hacia el extremo final.
                                                .addComponent(txtNombreEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca campo del nombre del equipo en el grupo del diseno visual.
                                                .addComponent(cmbTipoEmergencia, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca selector del tipo de emergencia en el grupo del diseno visual.
                                                .addComponent(cmbNivelAmenaza, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca selector del nivel de amenaza en el grupo del diseno visual.
                                                .addComponent(lblIdEquipoValor, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)) // Coloca etiqueta que muestra el ID automatico en el grupo del diseno visual.
                                            .addGap(41, 41, 41) // Agrega un espacio de 41 pixeles entre los componentes.
                                            .addComponent(jLabel6)) // Coloca etiqueta de la ciudad asignada en el grupo del diseno visual.
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Agrupa controles que comparten una alineacion en la distribucion.
                                            .addGroup(layout.createSequentialGroup() // Inicia una secuencia de controles colocados uno despues de otro.
                                                .addComponent(jLabel3) // Coloca etiqueta del nombre del equipo en el grupo del diseno visual.
                                                .addGap(8, 8, 8)) // Agrega un espacio de 8 pixeles entre los componentes.
                                            .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.TRAILING))) // Coloca etiqueta del tipo de emergencia en el grupo del diseno visual.
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Agrupa controles que comparten una alineacion en la distribucion.
                                        .addGroup(layout.createSequentialGroup() // Inicia una secuencia de controles colocados uno despues de otro.
                                            .addGap(4, 4, 4) // Agrega un espacio de 4 pixeles entre los componentes.
                                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 325, javax.swing.GroupLayout.PREFERRED_SIZE)) // Coloca panel de desplazamiento de integrantes en el grupo del diseno visual.
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING) // Agrega un grupo de controles alineados hacia el extremo final.
                                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup() // Inicia una secuencia de controles colocados uno despues de otro.
                                                .addGap(18, 18, 18) // Agrega un espacio de 18 pixeles entre los componentes.
                                                .addComponent(txtCiudadAsignada, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)) // Coloca campo de la ciudad asignada en el grupo del diseno visual.
                                            .addGroup(layout.createSequentialGroup() // Inicia una secuencia de controles colocados uno despues de otro.
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED) // Inserta una separacion preferida entre los componentes del formulario.
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING) // Agrega un grupo de controles alineados hacia el extremo final.
                                                    .addComponent(txtCostoOperativo, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca campo del costo operativo en el grupo del diseno visual.
                                                    .addComponent(cmbEquiposRegistrados, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))))))) // Coloca selector de equipos registrados en el grupo del diseno visual.
                    .addGroup(layout.createSequentialGroup() // Inicia una secuencia de controles colocados uno despues de otro.
                        .addGap(80, 80, 80) // Agrega un espacio de 80 pixeles entre los componentes.
                        .addComponent(jLabel9) // Coloca titulo de la tabla de superheroes registrados en el grupo del diseno visual.
                        .addGap(270, 270, 270) // Agrega un espacio de 270 pixeles entre los componentes.
                        .addComponent(jLabel10)) // Coloca titulo de la tabla de integrantes en el grupo del diseno visual.
                    .addGroup(layout.createSequentialGroup() // Inicia una secuencia de controles colocados uno despues de otro.
                        .addGap(270, 270, 270) // Agrega un espacio de 270 pixeles entre los componentes.
                        .addComponent(jLabel1))) // Coloca titulo principal del modulo de equipos en el grupo del diseno visual.
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)) // Agrega el margen del contenedor para separar los controles del borde.
        ); // Cierra la configuracion de esta parte del diseno.
        layout.setVerticalGroup( // Comienza a definir la distribucion vertical de los controles.
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Crea un grupo de componentes colocados en paralelo.
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup() // Agrega un grupo de controles alineados hacia el extremo final.
                .addContainerGap() // Agrega el margen del contenedor para separar los controles del borde.
                .addComponent(jLabel1) // Coloca titulo principal del modulo de equipos en el grupo del diseno visual.
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Agrupa controles que comparten una alineacion en la distribucion.
                    .addGroup(layout.createSequentialGroup() // Inicia una secuencia de controles colocados uno despues de otro.
                        .addGap(31, 31, 31) // Agrega un espacio de 31 pixeles entre los componentes.
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Agrupa controles que comparten una alineacion en la distribucion.
                            .addComponent(jLabel6) // Coloca etiqueta de la ciudad asignada en el grupo del diseno visual.
                            .addComponent(txtCiudadAsignada, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)) // Coloca campo de la ciudad asignada en el grupo del diseno visual.
                        .addGap(18, 18, 18) // Agrega un espacio de 18 pixeles entre los componentes.
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Agrupa controles que comparten una alineacion en la distribucion.
                            .addComponent(jLabel7) // Coloca etiqueta de tecnologia especial en el grupo del diseno visual.
                            .addComponent(chkTecnologiaEspecial))) // Coloca casilla de tecnologia especial en el grupo del diseno visual.
                    .addGroup(layout.createSequentialGroup() // Inicia una secuencia de controles colocados uno despues de otro.
                        .addGap(28, 28, 28) // Agrega un espacio de 28 pixeles entre los componentes.
                        .addComponent(lblIdEquipoValor, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca etiqueta que muestra el ID automatico en el grupo del diseno visual.
                        .addGap(18, 18, 18) // Agrega un espacio de 18 pixeles entre los componentes.
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Agrupa controles que comparten una alineacion en la distribucion.
                            .addComponent(jLabel3) // Coloca etiqueta del nombre del equipo en el grupo del diseno visual.
                            .addComponent(txtNombreEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)) // Coloca campo del nombre del equipo en el grupo del diseno visual.
                        .addGap(18, 18, 18) // Agrega un espacio de 18 pixeles entre los componentes.
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Agrupa controles que comparten una alineacion en la distribucion.
                            .addComponent(jLabel4) // Coloca etiqueta del tipo de emergencia en el grupo del diseno visual.
                            .addComponent(cmbTipoEmergencia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca selector del tipo de emergencia en el grupo del diseno visual.
                            .addComponent(jLabel8) // Coloca etiqueta del costo operativo en el grupo del diseno visual.
                            .addComponent(txtCostoOperativo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)) // Coloca campo del costo operativo en el grupo del diseno visual.
                        .addGap(18, 18, 18) // Agrega un espacio de 18 pixeles entre los componentes.
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Agrupa controles que comparten una alineacion en la distribucion.
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Agrupa controles que comparten una alineacion en la distribucion.
                                .addComponent(cmbNivelAmenaza, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca selector del nivel de amenaza en el grupo del diseno visual.
                                .addComponent(jLabel11) // Coloca etiqueta del selector de equipos registrados en el grupo del diseno visual.
                                .addComponent(cmbEquiposRegistrados, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)) // Coloca selector de equipos registrados en el grupo del diseno visual.
                            .addComponent(jLabel5)))) // Coloca etiqueta del nivel de amenaza en el grupo del diseno visual.
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE) // Inserta una separacion preferida entre los componentes del formulario.
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Agrupa controles que comparten una alineacion en la distribucion.
                    .addComponent(jLabel9) // Coloca titulo de la tabla de superheroes registrados en el grupo del diseno visual.
                    .addComponent(jLabel10)) // Coloca titulo de la tabla de integrantes en el grupo del diseno visual.
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Agrupa controles que comparten una alineacion en la distribucion.
                    .addGroup(layout.createSequentialGroup() // Inicia una secuencia de controles colocados uno despues de otro.
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED) // Inserta una separacion preferida entre los componentes del formulario.
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Agrupa controles que comparten una alineacion en la distribucion.
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE) // Coloca panel de desplazamiento de integrantes en el grupo del diseno visual.
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)) // Coloca panel de desplazamiento de la tabla de disponibles en el grupo del diseno visual.
                        .addGap(24, 24, 24) // Agrega un espacio de 24 pixeles entre los componentes.
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Agrupa controles que comparten una alineacion en la distribucion.
                            .addComponent(btnNuevoEquipo) // Coloca boton Nuevo equipo en el grupo del diseno visual.
                            .addComponent(btnAgregarEquipo) // Coloca boton que registra el equipo en el grupo del diseno visual.
                            .addComponent(btnActualizarEquipo) // Coloca boton de actualizacion del equipo en el grupo del diseno visual.
                            .addComponent(btnEliminarEquipo))) // Coloca boton que elimina el equipo en el grupo del diseno visual.
                    .addGroup(layout.createSequentialGroup() // Inicia una secuencia de controles colocados uno despues de otro.
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE) // Inserta una separacion preferida entre los componentes del formulario.
                        .addComponent(btnAgregarIntegrante, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca boton que agrega un integrante en el grupo del diseno visual.
                        .addGap(18, 18, 18) // Agrega un espacio de 18 pixeles entre los componentes.
                        .addComponent(btnQuitarIntegrante) // Coloca boton que quita un integrante en el grupo del diseno visual.
                        .addGap(81, 81, 81))) // Agrega un espacio de 81 pixeles entre los componentes.
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Agrupa controles que comparten una alineacion en la distribucion.
                    .addComponent(btnGuardarEquipo) // Coloca boton que guarda los equipos en el grupo del diseno visual.
                    .addComponent(btnCargarEquipo) // Coloca boton que carga los equipos en el grupo del diseno visual.
                    .addComponent(btnVolver)) // Coloca boton Volver en el grupo del diseno visual.
                .addGap(392, 392, 392)) // Agrega un espacio de 392 pixeles entre los componentes.
        ); // Cierra la configuracion de esta parte del diseno.

        pack(); // Ajusta el tamano de la ventana segun sus componentes.
    }// </editor-fold>//GEN-END:initComponents

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
    // Abre nuevamente el menú principal.
    FrmPrincipal principal = new FrmPrincipal(); // Crea un nuevo objeto del menu principal.
    principal.setVisible(true); // Muestra la ventana del menu principal.

    // Cierra la ventana de equipos.
    dispose(); // Cierra la ventana actual de gestion de equipos.
    }//GEN-LAST:event_btnVolverActionPerformed

    private void txtCiudadAsignadaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCiudadAsignadaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCiudadAsignadaActionPerformed

    private void btnCargarEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCargarEquipoActionPerformed
       
 // Intenta cargar los equipos guardados.
        try { // Intenta recuperar equipos y controlar fallos de lectura.

            // Advierte que los registros actuales seran reemplazados.
            int respuesta = JOptionPane.showConfirmDialog( // Prepara un dialogo para confirmar que se desean cargar equipos.
                    this, // Indica que el dialogo pertenece a esta ventana.
                    "¿Desea cargar los equipos guardados?\n" // Muestra la pregunta sobre cargar equipos guardados.
                    + "Los equipos actuales seran reemplazados.", // Advierte que se reemplazaran los equipos actuales.
                    "Confirmar carga", // Coloca el titulo del cuadro de confirmacion de carga.
                    JOptionPane.YES_NO_OPTION, // Ofrece las opciones Si y No para responder.
                    JOptionPane.WARNING_MESSAGE); // Muestra un icono de advertencia durante la confirmacion.

            // Cancela la operacion si no se confirma.
            if (respuesta != JOptionPane.YES_OPTION) { // Comprueba si el usuario rechazo o cerro la confirmacion.
                return; // Cancela la carga sin realizar cambios.
            } // Cierra el bloque de instrucciones anterior.

            // Recupera los equipos desde Equipos.txt.
            ArchivoEquipos.cargar(); // Solicita a ArchivoEquipos recuperar los equipos desde Equipos.txt.

            // Actualiza el selector de equipos.
            cargarEquiposRegistrados(); // Actualiza el desplegable con los equipos recien cargados.

            // Prepara el formulario para una nueva operacion.
            limpiarFormularioEquipo(); // Limpia los campos para que no queden datos anteriores.

            // Confirma la carga.
            JOptionPane.showMessageDialog(this, // Abre el dialogo que comunica la carga exitosa.
                    "Equipos cargados correctamente."); // Muestra el mensaje que confirma que los equipos se cargaron.

        } catch (IOException | IllegalArgumentException ex) { // Captura los errores de lectura de archivos o validacion.

            // Muestra los errores de lectura o validacion.
            JOptionPane.showMessageDialog(this, // Prepara el cuadro de dialogo para mostrar el problema encontrado.
                    "No se pudieron cargar los equipos.\n" // Muestra el mensaje general de error en la carga.
                    + ex.getMessage(), // Agrega el detalle concreto del error.
                    "Error al cargar", // Coloca el titulo del mensaje de error al cargar.
                    JOptionPane.ERROR_MESSAGE); // Utiliza el icono de error en el mensaje.
        } // Cierra el bloque de instrucciones anterior.

    }//GEN-LAST:event_btnCargarEquipoActionPerformed

    private void btnAgregarIntegranteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarIntegranteActionPerformed
        
       
    // Intenta agregar un superheroe al equipo.
        try { // Intenta incorporar el integrante y controlar posibles errores.

            // Obtiene la fila seleccionada.
            int fila = tblDisponibles.getSelectedRow(); // Obtiene el numero de fila seleccionada de la tabla de disponibles.

            // Comprueba que se haya seleccionado un heroe.
            if (fila == -1) { // Comprueba si ninguna fila esta seleccionada.
                throw new IllegalArgumentException( // Lanza una excepcion para impedir continuar con un dato incorrecto.
                        "Debe seleccionar un superheroe para agregar."); // Indica que se debe seleccionar un superheroe.
            } // Cierra el bloque de instrucciones anterior.

            // Obtiene el identificador del superheroe.
            String id = tblDisponibles.getValueAt(fila, 0).toString(); // Lee el ID de la primera columna de la fila seleccionada.

            // Busca el superheroe en la academia.
            Superheroe heroe = DatosSistema.buscarSuperheroe(id); // Busca en el sistema el heroe que corresponde a ese ID.

            if (heroe == null) { // Comprueba si el ID seleccionado ya no existe en el sistema.
                throw new IllegalArgumentException( // Lanza una excepcion para impedir continuar con un dato incorrecto.
                        "No se encontro el superheroe seleccionado."); // Indica que no se encontro el heroe seleccionado.
            } // Cierra el bloque de instrucciones anterior.

            // Evita agregar dos veces al mismo superheroe.
            if (integrantesSeleccionados.contains(heroe)) { // Impide introducir dos veces el mismo heroe en el equipo.
                throw new IllegalArgumentException( // Lanza una excepcion para impedir continuar con un dato incorrecto.
                        "El superheroe ya fue agregado al equipo."); // Indica que el heroe ya forma parte de los integrantes.
            } // Cierra el bloque de instrucciones anterior.

            // Agrega el superheroe a la lista temporal.
            integrantesSeleccionados.add(heroe); // Agrega el objeto del heroe a la lista temporal del equipo.

            // Actualiza ambas tablas.
            cargarTablaDisponibles(); // Vuelve a mostrar los heroes que siguen disponibles.
            cargarTablaIntegrantes(); // Actualiza la tabla con el nuevo integrante.

        } catch (IllegalArgumentException ex) { // Captura errores de seleccion o registro de integrantes.

            // Muestra un mensaje si ocurre un error.
            JOptionPane.showMessageDialog(this, // Prepara un cuadro para comunicar el error.
                    ex.getMessage(), // Obtiene el detalle del error ocurrido.
                    "Error al agregar integrante", // Coloca el titulo del dialogo de agregar integrante.
                    JOptionPane.ERROR_MESSAGE); // Muestra el icono de error en la ventana.
        } // Cierra el bloque de instrucciones anterior.

    }//GEN-LAST:event_btnAgregarIntegranteActionPerformed

    private void btnQuitarIntegranteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarIntegranteActionPerformed
        
   // Intenta quitar un integrante del equipo.
        try { // Intenta quitar un integrante y controlar errores.

            // Obtiene la fila seleccionada.
            int fila = tblIntegrantes.getSelectedRow(); // Recupera la posicion de la fila seleccionada en la tabla de integrantes.

            if (fila == -1) { // Comprueba si no hay ninguna fila seleccionada.
                throw new IllegalArgumentException( // Lanza una excepcion para impedir continuar con un dato incorrecto.
                        "Debe seleccionar un integrante para quitar."); // Indica que debe seleccionarse un integrante para quitarlo.
            } // Cierra el bloque de instrucciones anterior.

            // Obtiene el identificador del integrante.
            String id = tblIntegrantes.getValueAt(fila, 0).toString(); // Obtiene el ID del integrante en la fila seleccionada.

            Superheroe encontrado = null; // Prepara una referencia vacia para el heroe que se desea quitar.

            // Busca el integrante dentro de la lista temporal.
            for (Superheroe heroe : integrantesSeleccionados) { // Recorre los integrantes buscando al heroe seleccionado.

                if (heroe.getIdHeroe().equals(id)) { // Compara el ID del integrante con el ID que se desea retirar.
                    encontrado = heroe; // Guarda la referencia al heroe que coincide.
                    break; // Interrumpe el recorrido porque ya encontro al integrante.
                } // Cierra el bloque de instrucciones anterior.
            } // Cierra el bloque de instrucciones anterior.

            // Comprueba que el integrante exista.
            if (encontrado == null) { // Comprueba si no se encontro ningun integrante con ese ID.
                throw new IllegalArgumentException( // Lanza una excepcion para impedir continuar con un dato incorrecto.
                        "No se encontro el integrante seleccionado."); // Indica que no se encontro el integrante seleccionado.
            } // Cierra el bloque de instrucciones anterior.

            // Quita al superheroe del equipo temporal.
            integrantesSeleccionados.remove(encontrado); // Retira el heroe encontrado de la lista temporal del equipo.

            // Actualiza las tablas.
            cargarTablaDisponibles(); // Actualiza la tabla de heroes que se pueden elegir.
            cargarTablaIntegrantes(); // Actualiza la tabla de integrantes seleccionados.

        } catch (IllegalArgumentException ex) { // Captura errores que ocurran al quitar un integrante.

            // Muestra el error correspondiente.
            JOptionPane.showMessageDialog(this, // Prepara un cuadro de mensaje para comunicar el error.
                    ex.getMessage(), // Muestra la explicacion del problema capturado.
                    "Error al quitar integrante", // Coloca el titulo del error al quitar un integrante.
                    JOptionPane.ERROR_MESSAGE); // Presenta el icono de error en el mensaje.
        } // Cierra el bloque de instrucciones anterior.

    }//GEN-LAST:event_btnQuitarIntegranteActionPerformed

    private void btnNuevoEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoEquipoActionPerformed
    // Limpia el formulario para registrar otro equipo.
        limpiarFormularioEquipo(); // Limpia los campos e integrantes del equipo anterior.
        
    // Deja preparado el registro de un equipo nuevo.
        cmbEquiposRegistrados.setSelectedIndex(0); // Selecciona la opcion inicial del desplegable de equipos.
    }//GEN-LAST:event_btnNuevoEquipoActionPerformed

    private void btnAgregarEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarEquipoActionPerformed
        
        // Intenta registrar un nuevo equipo de rescate.
        try { // Intenta crear el equipo y capturar errores de validacion.

            // Evita registrar dos veces el equipo que se muestra.
            if (!lblIdEquipoValor.getText().trim().isEmpty()) { // Comprueba si ya se esta mostrando un ID de equipo registrado.
                throw new IllegalArgumentException( // Lanza una excepcion para impedir continuar con un dato incorrecto.
                        "Presione Nuevo para registrar otro equipo."); // Indica que debe presionarse Nuevo antes de registrar otro equipo.
            } // Cierra el bloque de instrucciones anterior.

            // Crea el equipo con los datos del formulario.
            EquipoRescate equipo = crearEquipoDesdeFormulario(); // Crea un EquipoRescate utilizando los datos actuales del formulario.

            // Registra el equipo en el sistema.
            DatosSistema.agregarEquipo(equipo); // Agrega el equipo nuevo a la lista general del sistema.
            
            // Actualiza los equipos que aparecen en el JComboBox.
            cargarEquiposRegistrados(); // Vuelve a cargar los ID en el combo de equipos registrados.

            // Selecciona el equipo que acabamos de registrar.
            cmbEquiposRegistrados.setSelectedItem(equipo.getIdEquipo()); // Selecciona el ID del equipo que se acaba de crear.

            // Muestra el identificador generado.
            lblIdEquipoValor.setText(equipo.getIdEquipo()); // Muestra el ID generado en su etiqueta no editable.

            // Calcula el costo operativo del equipo.
            double costo = equipo.CalcularCostoRescate(); // Calcula el costo operativo usando salarios, bonos y recargos.

            // Muestra el costo calculado en el formulario.
            txtCostoOperativo.setText( // Prepara el campo de texto que mostrara el costo.
                    String.format("%,.2f", costo)); // Da formato al costo con separadores y dos decimales.

            // Confirma el registro del nuevo equipo.
            JOptionPane.showMessageDialog(this, // Abre el mensaje que confirma el registro del equipo.
                    "Equipo registrado correctamente.\n" // Informa que el equipo se registro correctamente.
                    + "Identificador: " + equipo.getIdEquipo() // Agrega al mensaje el ID asignado al equipo.
                    + "\nCosto operativo: $"  // Agrega el titulo de costo operativo y el simbolo de dinero.
                    + String.format("%,.2f", costo)); // Muestra el costo con dos decimales y cierra la llamada.

        } catch (IllegalArgumentException ex) { // Captura errores al validar o registrar el nuevo equipo.

            // Muestra el mensaje del dato incorrecto.
            JOptionPane.showMessageDialog(this, // Prepara un mensaje con los datos del problema.
                    ex.getMessage(), // Incluye el detalle del error capturado.
                    "Error al registrar equipo", // Establece el titulo del mensaje de registro incorrecto.
                    JOptionPane.ERROR_MESSAGE); // Muestra el icono de error del dialogo.
        } // Cierra el bloque de instrucciones anterior.

    }//GEN-LAST:event_btnAgregarEquipoActionPerformed

    private void cmbEquiposRegistradosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbEquiposRegistradosActionPerformed
    // Muestra los datos del equipo seleccionado.
        mostrarEquipoSeleccionado(); // Carga en pantalla los datos del equipo que se selecciono.
    }//GEN-LAST:event_cmbEquiposRegistradosActionPerformed

    private void btnActualizarEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarEquipoActionPerformed
        
        // Intenta actualizar el equipo seleccionado.
        try { // Intenta actualizar el equipo y controlar errores.

            // Obtiene el equipo original.
            EquipoRescate anterior = obtenerEquipoSeleccionado(); // Busca el equipo original que se desea modificar.

            String id = anterior.getIdEquipo(); // Recupera su identificador para mantener el mismo ID.

            // Crea el equipo con los datos actualizados.
            EquipoRescate actualizado = // Declara la referencia a la version actualizada del equipo.
                    crearEquipoActualizado(id); // Construye el equipo actualizado conservando el ID.

            // Guarda los cambios en el sistema.
            DatosSistema.actualizarEquipo(actualizado); // Sustituye los datos anteriores del equipo dentro del sistema.

            // Actualiza la lista de equipos.
            cargarEquiposRegistrados(); // Recarga el desplegable con los equipos registrados.

            // Vuelve a seleccionar el equipo actualizado.
            cmbEquiposRegistrados.setSelectedItem(id); // Selecciona de nuevo el equipo que acaba de actualizarse.

            JOptionPane.showMessageDialog(this, // Prepara el cuadro que confirma la actualizacion.
                    "Equipo actualizado correctamente.\n" // Informa que el equipo fue actualizado correctamente.
                    + "Identificador: " + id); // Muestra el identificador del equipo modificado.

        } catch (IllegalArgumentException ex) { // Captura problemas de seleccion o validacion al actualizar.

            // Muestra los errores de seleccion o validacion.
            JOptionPane.showMessageDialog(this, // Abre el cuadro que mostrara el error.
                    ex.getMessage(), // Incluye el detalle del error producido.
                    "Error al actualizar equipo", // Coloca el titulo Error al actualizar equipo.
                    JOptionPane.ERROR_MESSAGE); // Muestra el icono de error correspondiente.
        } // Cierra el bloque de instrucciones anterior.

    }//GEN-LAST:event_btnActualizarEquipoActionPerformed

    private void btnEliminarEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarEquipoActionPerformed
        
        // Intenta eliminar el equipo seleccionado.
        try { // Intenta eliminar el equipo y controlar errores.

        // Busca el equipo registrado.
            EquipoRescate equipo = obtenerEquipoSeleccionado(); // Localiza el equipo elegido que podria eliminarse.

        // Solicita confirmacion.
            int respuesta = JOptionPane.showConfirmDialog( // Abre el cuadro para confirmar si se desea eliminar.
                    this, // Indica la ventana propietaria del mensaje.
                    "¿Desea eliminar el equipo " // Pregunta si se desea eliminar el equipo seleccionado.
                    + equipo.getNombreEquipo() + "?\n" // Muestra el nombre del equipo y prepara el salto de linea.
                    + "Identificador: " + equipo.getIdEquipo(), // Muestra el ID del equipo que se va a eliminar.
                    "Confirmar eliminacion", // Establece el titulo de la confirmacion de eliminacion.
                    JOptionPane.YES_NO_OPTION, // Muestra las opciones Si y No.
                    JOptionPane.WARNING_MESSAGE); // Utiliza el icono de advertencia.

       // Cancela si no se confirma.
            if (respuesta != JOptionPane.YES_OPTION) { // Comprueba si el usuario no confirmo la eliminacion.
                return; // Sale sin eliminar nada si no se confirmo.
            } // Cierra el bloque de instrucciones anterior.

            // Elimina solamente el equipo.
            DatosSistema.eliminarEquipo(equipo); // Retira el equipo seleccionado de la lista compartida.

       // Actualiza los controles.
            cargarEquiposRegistrados(); // Actualiza las opciones del desplegable de equipos.
            limpiarFormularioEquipo(); // Borra los datos del equipo eliminado del formulario.
            
            
       // Intenta guardar la eliminacion en el archivo TXT.
            try { // Intenta guardar la eliminacion en el archivo TXT.

                ArchivoEquipos.guardar(); // Guarda la lista actual de equipos en Equipos.txt.

                JOptionPane.showMessageDialog(this, // Abre el cuadro que confirma la eliminacion.
                        "Equipo eliminado correctamente."); // Muestra el mensaje de equipo eliminado correctamente.

            } catch (IOException ex) { // Captura los errores si no fue posible guardar la eliminacion.

                // Advierte si el cambio no quedo guardado.
                JOptionPane.showMessageDialog(this, // Abre un cuadro de advertencia por el fallo de escritura.
                        "El equipo fue eliminado de la lista, " // Informa que el equipo se elimino de la lista actual.
                        + "pero no se pudo guardar el cambio.\n" // Advierte que no fue posible guardar la eliminacion.
                        + "Al cargar podria aparecer nuevamente.\n" // Explica que el equipo podria reaparecer al cargar el archivo.
                        + ex.getMessage(), // Agrega los detalles concretos del problema.
                        "Error al guardar la eliminacion", // Establece el titulo del error al guardar la eliminacion.
                        JOptionPane.ERROR_MESSAGE); // Muestra el icono de error en el cuadro.
            } // Cierra el bloque de instrucciones anterior.


        } catch (IllegalArgumentException ex) { // Captura problemas de seleccion o validacion al eliminar.

            // Muestra el error correspondiente.
            JOptionPane.showMessageDialog(this, // Abre el cuadro de dialogo del error de eliminacion.
                    ex.getMessage(), // Incluye el texto del error capturado.
                    "Error al eliminar equipo", // Muestra el titulo del error al eliminar equipo.
                    JOptionPane.ERROR_MESSAGE); // Utiliza el icono de error.
        } // Cierra el bloque de instrucciones anterior.

    }//GEN-LAST:event_btnEliminarEquipoActionPerformed

    private void btnGuardarEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarEquipoActionPerformed
  // Intenta guardar los equipos registrados.
        try { // Intenta escribir los registros y controlar fallos de archivos.

            // Solicita confirmacion antes de guardar.
            int respuesta = JOptionPane.showConfirmDialog( // Abre un dialogo para confirmar que se guarden los equipos.
                    this, // Indica la ventana propietaria del dialogo.
                    "¿Desea guardar los equipos registrados?", // Pregunta si se desean guardar los equipos registrados.
                    "Confirmar guardado", // Coloca el titulo Confirmar guardado.
                    JOptionPane.YES_NO_OPTION); // Ofrece las opciones Si y No.

            // Cancela si el usuario no confirma.
            if (respuesta != JOptionPane.YES_OPTION) { // Comprueba si el usuario cancela el guardado.
                return; // Sale sin guardar cuando la respuesta no es afirmativa.
            } // Cierra el bloque de instrucciones anterior.

            // Guarda los equipos en Equipos.txt.
            ArchivoEquipos.guardar(); // Solicita escribir los equipos actuales en Equipos.txt.

            // Confirma que los datos fueron guardados.
            JOptionPane.showMessageDialog(this, // Abre un mensaje de confirmacion del guardado.
                    "Equipos guardados correctamente."); // Muestra el texto de guardado correcto.

        } catch (IOException ex) { // Captura un fallo ocurrido al escribir el archivo.

            // Muestra el error si no se pudo escribir el archivo.
            JOptionPane.showMessageDialog(this, // Abre el cuadro para mostrar el error de guardado.
                    "No se pudieron guardar los equipos.\n" // Muestra el mensaje principal de fallo al guardar.
                    + ex.getMessage(), // Agrega la explicacion del error capturado.
                    "Error al guardar", // Establece el titulo del error al guardar.
                    JOptionPane.ERROR_MESSAGE); // Utiliza el icono de error del cuadro.
        } // Cierra el bloque de instrucciones anterior.

    }//GEN-LAST:event_btnGuardarEquipoActionPerformed

    
    // Metodo para crear un equipo con los datos del formulario.
    private EquipoRescate crearEquipoDesdeFormulario() { // Inicia el metodo que crea un nuevo equipo a partir del formulario.

        // Obtiene los datos generales del equipo.
        String nombre = txtNombreEquipo.getText().trim(); // Obtiene el nombre y elimina sus espacios externos.
        String ciudad = txtCiudadAsignada.getText().trim(); // Obtiene la ciudad escrita sin los espacios exteriores.

        String emergencia = // Declara la variable del tipo de emergencia.
                (String) cmbTipoEmergencia.getSelectedItem(); // Obtiene la emergencia seleccionada del JComboBox.

        String amenaza = // Declara la variable del nivel de amenaza.
                (String) cmbNivelAmenaza.getSelectedItem(); // Obtiene el nivel de amenaza seleccionado.

        boolean tecnologia = chkTecnologiaEspecial.isSelected(); // Lee si el usuario activo el uso de tecnologia especial.

        // Comprueba que se haya ingresado el nombre.
        if (nombre.isEmpty()) { // Comprueba que el campo de nombre no este vacio.
            throw new IllegalArgumentException( // Lanza una excepcion para impedir continuar con un dato incorrecto.
                    "Debe ingresar el nombre del equipo."); // Indica que se debe ingresar un nombre.
        } // Cierra el bloque de instrucciones anterior.

        // Comprueba que el nombre tenga al menos 3 caracteres.
        if (nombre.length() < 3) { // Comprueba que el nombre tenga tres caracteres o mas.
            throw new IllegalArgumentException( // Lanza una excepcion para impedir continuar con un dato incorrecto.
                    "El nombre del equipo debe tener al menos 3 caracteres."); // Explica que el nombre debe tener un minimo de tres caracteres.
        } // Cierra el bloque de instrucciones anterior.

        // Comprueba que se haya ingresado la ciudad.
        if (ciudad.isEmpty()) { // Comprueba que se haya escrito la ciudad asignada.
            throw new IllegalArgumentException( // Lanza una excepcion para impedir continuar con un dato incorrecto.
                    "Debe ingresar la ciudad asignada."); // Indica que falta indicar la ciudad.
        } // Cierra el bloque de instrucciones anterior.

        // Comprueba que la ciudad tenga al menos 3 caracteres.
        if (ciudad.length() < 3) { // Comprueba si la ciudad tiene menos de tres caracteres.
            throw new IllegalArgumentException( // Lanza una excepcion para impedir continuar con un dato incorrecto.
                    "La ciudad asignada debe tener al menos 3 caracteres."); // Indica que el nombre de la ciudad debe tener tres caracteres como minimo.
        } // Cierra el bloque de instrucciones anterior.

        // Comprueba las opciones seleccionadas.
        if (emergencia == null || amenaza == null) { // Comprueba que ambos desplegables tengan una opcion seleccionada.
            throw new IllegalArgumentException( // Lanza una excepcion para impedir continuar con un dato incorrecto.
                    "Debe seleccionar la emergencia y el nivel de amenaza."); // Explica que falta seleccionar la emergencia o la amenaza.
        } // Cierra el bloque de instrucciones anterior.

        // Comprueba que se haya seleccionado algun integrante.
        if (integrantesSeleccionados.isEmpty()) { // Comprueba que la lista temporal no este vacia.
            throw new IllegalArgumentException( // Lanza una excepcion para impedir continuar con un dato incorrecto.
                    "Debe agregar al menos un superheroe al equipo."); // Indica que se necesita al menos un superheroe.
        } // Cierra el bloque de instrucciones anterior.

        // Comprueba que los integrantes sigan registrados.
        ArrayList<Superheroe> integrantes = new ArrayList<>(); // Crea la lista que recibira los superheroes que sigan registrados.

        for (Superheroe heroe : integrantesSeleccionados) { // Recorre uno por uno los integrantes seleccionados.

            Superheroe registrado = // Declara la referencia al integrante que buscara en el sistema.
                    DatosSistema.buscarSuperheroe(heroe.getIdHeroe()); // Consulta al heroe por su ID para comprobar que aun exista.

            if (registrado == null) { // Comprueba si uno de los heroes ya no esta registrado.
                throw new IllegalArgumentException( // Lanza una excepcion para impedir continuar con un dato incorrecto.
                        "Un integrante ya no existe en la academia."); // Indica que se encontro un integrante eliminado de la academia.
            } // Cierra el bloque de instrucciones anterior.

            integrantes.add(registrado); // Agrega a la lista la version vigente del heroe.
        } // Cierra el bloque de instrucciones anterior.

        // Crea el equipo con los datos validados.
        return new EquipoRescate( // Comienza a crear el equipo nuevo con los datos validados.
                nombre, // Envia el nombre del equipo al constructor.
                emergencia, // Envia el tipo de emergencia del equipo.
                integrantes, // Envia la lista de integrantes que siguen registrados.
                amenaza, // Envia el nivel de amenaza elegido.
                ciudad, // Envia la ciudad asignada que se escribio.
                tecnologia); // Envia el valor de tecnologia especial y termina la creacion.
    } // Finaliza este metodo o cierra la clase.

    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) { // Declara el metodo principal para ejecutar este formulario por separado.
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try { // Intenta configurar la apariencia visual de Swing.
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) { // Recorre los estilos visuales disponibles en el sistema.
                if ("Nimbus".equals(info.getName())) { // Comprueba si el estilo actual se llama Nimbus.
                    javax.swing.UIManager.setLookAndFeel(info.getClassName()); // Activa Nimbus como apariencia del formulario.
                    break; // Finaliza la busqueda porque ya encontro Nimbus.
                } // Cierra el bloque de instrucciones anterior.
            } // Cierra el bloque de instrucciones anterior.
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) { // Captura errores al activar Nimbus o al acceder a su clase.
            logger.log(java.util.logging.Level.SEVERE, null, ex); // Registra los detalles del error visual ocurrido.
        } // Cierra el bloque de instrucciones anterior.
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrmEquipos().setVisible(true)); // Programa que la ventana se abra en el hilo grafico de Swing.
    } // Finaliza este metodo o cierra la clase.

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizarEquipo; // Declara la variable de boton de actualizacion del equipo utilizada por NetBeans.
    private javax.swing.JButton btnAgregarEquipo; // Declara la variable de boton que registra el equipo utilizada por NetBeans.
    private javax.swing.JButton btnAgregarIntegrante; // Declara la variable de boton que agrega un integrante utilizada por NetBeans.
    private javax.swing.JButton btnCargarEquipo; // Declara la variable de boton que carga los equipos utilizada por NetBeans.
    private javax.swing.JButton btnEliminarEquipo; // Declara la variable de boton que elimina el equipo utilizada por NetBeans.
    private javax.swing.JButton btnGuardarEquipo; // Declara la variable de boton que guarda los equipos utilizada por NetBeans.
    private javax.swing.JButton btnNuevoEquipo; // Declara la variable de boton Nuevo equipo utilizada por NetBeans.
    private javax.swing.JButton btnQuitarIntegrante; // Declara la variable de boton que quita un integrante utilizada por NetBeans.
    private javax.swing.JButton btnVolver; // Declara la variable de boton Volver utilizada por NetBeans.
    private javax.swing.JCheckBox chkTecnologiaEspecial; // Declara la variable de casilla de tecnologia especial utilizada por NetBeans.
    private javax.swing.JComboBox<String> cmbEquiposRegistrados; // Declara la variable de selector de equipos registrados utilizada por NetBeans.
    private javax.swing.JComboBox<String> cmbNivelAmenaza; // Declara la variable de selector del nivel de amenaza utilizada por NetBeans.
    private javax.swing.JComboBox<String> cmbTipoEmergencia; // Declara la variable de selector del tipo de emergencia utilizada por NetBeans.
    private javax.swing.JLabel jLabel1; // Declara la variable de titulo principal del modulo de equipos utilizada por NetBeans.
    private javax.swing.JLabel jLabel10; // Declara la variable de titulo de la tabla de integrantes utilizada por NetBeans.
    private javax.swing.JLabel jLabel11; // Declara la variable de etiqueta del selector de equipos registrados utilizada por NetBeans.
    private javax.swing.JLabel jLabel3; // Declara la variable de etiqueta del nombre del equipo utilizada por NetBeans.
    private javax.swing.JLabel jLabel4; // Declara la variable de etiqueta del tipo de emergencia utilizada por NetBeans.
    private javax.swing.JLabel jLabel5; // Declara la variable de etiqueta del nivel de amenaza utilizada por NetBeans.
    private javax.swing.JLabel jLabel6; // Declara la variable de etiqueta de la ciudad asignada utilizada por NetBeans.
    private javax.swing.JLabel jLabel7; // Declara la variable de etiqueta de tecnologia especial utilizada por NetBeans.
    private javax.swing.JLabel jLabel8; // Declara la variable de etiqueta del costo operativo utilizada por NetBeans.
    private javax.swing.JLabel jLabel9; // Declara la variable de titulo de la tabla de superheroes registrados utilizada por NetBeans.
    private javax.swing.JScrollPane jScrollPane1; // Declara la variable de panel de desplazamiento de la tabla de disponibles utilizada por NetBeans.
    private javax.swing.JScrollPane jScrollPane2; // Declara la variable de panel de desplazamiento de integrantes utilizada por NetBeans.
    private javax.swing.JLabel lblIdEquipoValor; // Declara la variable de etiqueta que muestra el ID automatico utilizada por NetBeans.
    private javax.swing.JTable tblDisponibles; // Declara la variable de tabla de superheroes disponibles utilizada por NetBeans.
    private javax.swing.JTable tblIntegrantes; // Declara la variable de tabla de integrantes elegidos utilizada por NetBeans.
    private javax.swing.JTextField txtCiudadAsignada; // Declara la variable de campo de la ciudad asignada utilizada por NetBeans.
    private javax.swing.JTextField txtCostoOperativo; // Declara la variable de campo del costo operativo utilizada por NetBeans.
    private javax.swing.JTextField txtNombreEquipo; // Declara la variable de campo del nombre del equipo utilizada por NetBeans.
    // End of variables declaration//GEN-END:variables
} // Finaliza la clase FrmEquipos.
