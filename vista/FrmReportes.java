/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista; // Indica que este formulario pertenece al paquete vista.

import logica.Superheroe; // Permite usar la clase padre de los tres tipos de superheroes.
import logica.HeroeTecnologico; // Importa la clase especifica de los heroes tecnologicos.
import logica.HeroeMutante; // Importa la clase que representa a los superheroes mutantes.
import logica.HeroeMagico; // Importa la clase que representa a los superheroes magicos.
import logica.EquipoRescate; // Importa la clase que representa a los equipos de rescate.
import logica.DatosSistema; // Permite consultar los registros de superheroes y equipos en memoria.

import javax.swing.JOptionPane; // Permite mostrar ventanas con mensajes y errores al usuario.


/**
 *
 * @author edani
 */
public class FrmReportes extends javax.swing.JFrame { // Declara la ventana de reportes y hereda las funciones graficas de JFrame.
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmReportes.class.getName()); // Crea un registrador para informar posibles errores de esta ventana.

    /**
     * Creates new form FrmReportes
     */
    public FrmReportes() { // Inicia el constructor que se ejecuta al crear el formulario de reportes.
        initComponents(); // Crea y coloca los componentes visuales definidos en NetBeans.
           
        // Centra la ventana en la pantalla.
        setLocationRelativeTo(null); // Centra la ventana de reportes en la pantalla.

        // Prepara el area donde se mostraran los reportes.
        txtResultados.setEditable(false); // Impide que el usuario escriba directamente en el area de resultados.
        txtResultados.setLineWrap(true); // Permite que los renglones largos se ajusten al ancho disponible.
        txtResultados.setWrapStyleWord(true); // Evita cortar palabras al ajustar el contenido del area de resultados.

        // Muestra un mensaje inicial.
        txtResultados.setText( // Comienza a establecer el texto inicial en el area de resultados.
                "Seleccione una opcion para generar un reporte."); // Termina el mensaje que invita al usuario a seleccionar un reporte.
        } // Finaliza el constructor del formulario.
    
    
    // Identifica el tipo real de un superheroe.
    private String obtenerTipoHeroe(Superheroe heroe) { // Inicia el metodo que identifica de que clase hija es un superheroe.

        if (heroe instanceof HeroeTecnologico) { // Comprueba si el objeto recibido es un heroe tecnologico.
            return "Tecnológico"; // Devuelve el texto Tecnologico para identificar ese tipo de heroe.

        } else if (heroe instanceof HeroeMutante) { // Si no era tecnologico, comprueba si el objeto es un mutante.
            return "Mutante"; // Devuelve Mutante como nombre del tipo encontrado.

        } else if (heroe instanceof HeroeMagico) { // Si no era mutante, comprueba si el objeto es un heroe magico.
            return "Mágico"; // Devuelve Magico como nombre del tipo encontrado.
        } // Finaliza la comprobacion del ultimo tipo.

        return "Sin definir"; // Devuelve un valor predeterminado si no se identifica ninguna clase hija.
    } // Finaliza el metodo que identifica el tipo de superheroe.

    // Prepara la informacion completa de un superheroe.
    private String datosSuperheroe(Superheroe heroe) { // Inicia el metodo que prepara el texto con los datos de un superheroe.

        StringBuilder datos = new StringBuilder(); // Crea un acumulador de texto para formar el reporte del heroe.

        // Agrega los datos generales del heroe.
        datos.append("ID: ").append(heroe.getIdHeroe()).append("\n"); // Agrega al reporte el ID del heroe y un salto de linea.
        datos.append("Nombre heroico: ") // Comienza a agregar el titulo del nombre heroico al reporte.
                .append(heroe.getNombreHeroico()).append("\n"); // Completa la linea incluyendo el nombre heroico consultado mediante su getter.
        datos.append("Nombre real: ") // Comienza a agregar el titulo del nombre real.
                .append(heroe.getNombreReal()).append("\n"); // Incluye el nombre real y termina esa linea del reporte.
        datos.append("Tipo: ") // Comienza a agregar el titulo del tipo de superheroe.
                .append(obtenerTipoHeroe(heroe)).append("\n"); // Obtiene el tipo de heroe y lo agrega al texto con un salto de linea.
        datos.append("Estado: ") // Comienza a agregar el titulo del estado actual.
                .append(heroe.getEstado()).append("\n"); // Obtiene el estado del heroe y termina la linea correspondiente.

        datos.append("Salario mensual: $") // Comienza a agregar el titulo del salario mensual y el signo de dinero.
                .append(String.format("%,.2f", // Prepara el formato numerico con separadores y dos cifras decimales.
                        heroe.getSalarioMensual())).append("\n"); // Obtiene el salario, lo formatea y lo incorpora al reporte.

        // Muestra los datos propios de cada tipo de heroe.
        if (heroe instanceof HeroeTecnologico) { // Comprueba si este heroe es de tipo tecnologico.

            HeroeTecnologico tecnologico = // Declara una referencia para consultar atributos propios de un heroe tecnologico.
                    (HeroeTecnologico) heroe; // Convierte la referencia general a HeroeTecnologico para acceder a sus metodos.

            datos.append("Nivel tecnológico: ") // Agrega el titulo del nivel tecnologico al reporte.
                    .append(tecnologico.getNivelTecnologia()).append("\n"); // Obtiene el nivel de tecnologia y agrega un salto de linea.

            datos.append("Cantidad de gadgets: ") // Comienza a agregar el titulo de la cantidad de gadgets.
                    .append(tecnologico.getCantidadGadgets()).append("\n"); // Obtiene la cantidad de gadgets y termina esa linea del reporte.

        } else if (heroe instanceof HeroeMutante) { // Si no era tecnologico, comprueba si el heroe es mutante.

            HeroeMutante mutante = (HeroeMutante) heroe; // Convierte el objeto al tipo mutante para acceder a sus atributos especificos.

            datos.append("Tipo de mutación: ") // Agrega el titulo correspondiente al tipo de mutacion.
                    .append(mutante.getTipoMutacion()).append("\n"); // Obtiene el tipo de mutacion y lo coloca en el reporte.

            datos.append("Control del poder: ") // Comienza a agregar el titulo del control del poder.
                    .append(mutante.getControlPoder()).append("\n"); // Obtiene el valor de control del poder y agrega un salto de linea.

        } else if (heroe instanceof HeroeMagico) { // Si no era de los tipos anteriores, comprueba si es magico.

            HeroeMagico magico = (HeroeMagico) heroe; // Convierte la referencia a HeroeMagico para consultar sus datos especificos.

            datos.append("Tipo de magia: ") // Comienza la linea que muestra el tipo de magia del heroe.
                    .append(magico.getTipoMagia()).append("\n"); // Obtiene el tipo de magia y lo agrega al reporte.

            datos.append("Cantidad de hechizos: ") // Comienza la linea de informacion sobre la cantidad de hechizos.
                    .append(magico.getCantidadHechizos()).append("\n"); // Obtiene el numero de hechizos y termina la linea.
        } // Finaliza las condiciones que distinguen los tres tipos de heroes.

        // Calcula la bonificacion mediante polimorfismo.
        datos.append("Bonificación: $") // Comienza a agregar el titulo y el signo de dinero de la bonificacion.
                .append(String.format("%,.2f", // Establece el formato de la bonificacion con dos decimales.
                        heroe.calcularBonificacion())).append("\n"); // Llama al calculo correspondiente a la clase real del heroe y agrega su resultado.

        datos.append("----------------------------------------\n"); // Agrega una linea separadora para distinguir un heroe del siguiente.

        return datos.toString(); // Devuelve todo el texto preparado para este superheroe.
    } // Finaliza el metodo que prepara la informacion de un heroe.

    // Prepara la informacion completa de un equipo.
    private String datosEquipo(EquipoRescate equipo) { // Inicia el metodo que prepara el texto con la informacion de un equipo.

        StringBuilder datos = new StringBuilder(); // Crea un acumulador de texto vacio para los datos del equipo.

        // Muestra los datos generales del equipo.
        datos.append("ID: ") // Comienza la linea donde se mostrara el ID del equipo.
                .append(equipo.getIdEquipo()).append("\n"); // Obtiene el identificador y lo agrega al reporte.

        datos.append("Nombre: ") // Comienza la linea correspondiente al nombre del equipo.
                .append(equipo.getNombreEquipo()).append("\n"); // Obtiene el nombre del equipo y lo agrega al texto.

        datos.append("Emergencia: ") // Agrega el titulo del tipo de emergencia del equipo.
                .append(equipo.getTipoEmergencia()).append("\n"); // Obtiene la emergencia asignada y termina la linea del reporte.

        datos.append("Nivel de amenaza: ") // Comienza la linea que mostrara el nivel de amenaza.
                .append(equipo.getNivelAmenaza()).append("\n"); // Obtiene el nivel de amenaza y lo agrega al reporte.

        datos.append("Ciudad: ") // Comienza la linea donde se mostrara la ciudad asignada.
                .append(equipo.getCiudadAsignada()).append("\n"); // Obtiene la ciudad del equipo y la incorpora al texto.

        datos.append("Tecnología especial: ") // Comienza la linea donde se indicara si utiliza tecnologia especial.
                .append(equipo.isUsoTecnologiaEspecial() // Consulta el valor verdadero o falso de tecnologia especial.
                        ? "Sí" : "No").append("\n"); // Escribe Si cuando utiliza tecnologia especial y No cuando no la utiliza.

        // Muestra los integrantes registrados en el equipo.
        datos.append("Integrantes:\n"); // Agrega un subtitulo para enumerar los integrantes del equipo.

        for (Superheroe heroe : equipo.getListaSuperheroes()) { // Recorre uno por uno los superheroes de la lista de integrantes del equipo.

            datos.append(" - ") // Comienza una linea con guion para representar a un integrante.
                    .append(heroe.getIdHeroe()) // Agrega el identificador del superheroe actual.
                    .append(" | ") // Agrega una barra para separar el ID del nombre heroico.
                    .append(heroe.getNombreHeroico()) // Obtiene y agrega el nombre heroico del integrante actual.
                    .append("\n"); // Termina la linea del integrante mediante un salto de linea.
        } // Termina el recorrido de los integrantes del equipo.

        // Calcula el costo actual del rescate.
        datos.append("Costo operativo: $") // Comienza la linea con el titulo del costo operativo.
                .append(String.format("%,.2f", // Prepara el formato del monto con separadores y dos decimales.
                        equipo.CalcularCostoRescate())).append("\n"); // Calcula el costo del rescate y lo incorpora al reporte del equipo.

        datos.append("----------------------------------------\n"); // Agrega una linea separadora al final de los datos de este equipo.

        return datos.toString(); // Devuelve el texto con toda la informacion reunida del equipo.
    } // Finaliza el metodo que prepara el texto del equipo.

    // Muestra el resultado de un reporte en el formulario.
    private void mostrarResultado(String contenido) { // Inicia el metodo que muestra en la ventana el contenido de un reporte.

        txtResultados.setText(contenido); // Coloca el texto recibido dentro del area de resultados.

        // Regresa al inicio del texto.
        txtResultados.setCaretPosition(0); // Mueve el cursor al inicio del texto para mostrar la primera parte del reporte.
    } // Finaliza el metodo que presenta el reporte.

    
    // REPORTE 1: Muestra todos los superheroes registrados.
    private void reporteTodosHeroes() { // Inicia el primer reporte, encargado de mostrar todos los superheroes.

        StringBuilder reporte = new StringBuilder(); // Crea un acumulador de texto para construir este reporte.
        reporte.append("REPORTE DE TODOS LOS SUPERHÉROES\n\n"); // Agrega el titulo principal del reporte de todos los superheroes.

        int cantidad = 0; // Inicializa el contador de superheroes mostrados en cero.

        // Recorre todos los superheroes de la academia.
        for (Superheroe heroe : DatosSistema.obtenerSuperheroes()) { // Recorre todos los superheroes registrados en DatosSistema.

            reporte.append(datosSuperheroe(heroe)); // Agrega al reporte los datos completos del heroe actual.
            cantidad++; // Incrementa el contador de superheroes procesados.
        } // Termina de recorrer los superheroes registrados.

        if (cantidad == 0) { // Comprueba si no se encontro ningun superheroe.
            reporte.append("No hay superhéroes registrados."); // Agrega un aviso cuando no hay registros para mostrar.
        } // Finaliza la comprobacion de lista vacia.

        mostrarResultado(reporte.toString()); // Envia el reporte completo al area de resultados del formulario.
    } // Finaliza el primer reporte.

    // REPORTE 2: Busca un superheroe por identificador.
    private void reporteBuscarHeroe() { // Inicia el segundo reporte, que busca un superheroe por su ID.

        // Obtiene el identificador escrito por el usuario.
        String id = txtBuscarId.getText().trim(); // Lee el ID escrito en el formulario y elimina espacios de sus extremos.

        if (id.isEmpty()) { // Comprueba si el usuario dejo vacio el campo del identificador.
            throw new IllegalArgumentException( // Prepara una excepcion para impedir la busqueda sin identificador.
                    "Debe ingresar el ID del superhéroe."); // Indica al usuario que debe escribir el ID del heroe.
        } // Finaliza la comprobacion del campo vacio.

        StringBuilder reporte = new StringBuilder(); // Crea el acumulador de texto del reporte de busqueda.
        reporte.append("BÚSQUEDA DE SUPERHÉROE POR ID\n\n"); // Agrega el titulo del reporte de busqueda por identificador.

        boolean encontrado = false; // Declara una variable que inicialmente indica que no se encontro el heroe.

        // Busca el identificador recorriendo los registros.
        for (Superheroe heroe : DatosSistema.obtenerSuperheroes()) { // Recorre la lista de superheroes para buscar el ID indicado.

            if (heroe.getIdHeroe().equalsIgnoreCase(id)) { // Compara el ID actual con el escrito, sin distinguir mayusculas y minusculas.

                reporte.append(datosSuperheroe(heroe)); // Agrega los datos del heroe cuyo identificador coincide.
                encontrado = true; // Marca que se encontro un registro con ese ID.
                break; // Termina el ciclo porque el heroe solicitado ya fue encontrado.
            } // Finaliza la condicion que compara los identificadores.
        } // Termina el recorrido utilizado para buscar al heroe.

        if (!encontrado) { // Comprueba si el heroe no fue encontrado durante el recorrido.
            reporte.append("No se encontró el superhéroe con ID: ") // Comienza un aviso de que no se encontro el identificador solicitado.
                    .append(id); // Agrega al aviso el ID que habia escrito el usuario.
        } // Finaliza la condicion que muestra el aviso de busqueda sin resultados.

        mostrarResultado(reporte.toString()); // Muestra los resultados de la busqueda en el formulario.
    } // Finaliza el segundo reporte.

    // REPORTE 3: Muestra los superheroes de un tipo especifico.
    private void reporteHeroesPorTipo() { // Inicia el tercer reporte, encargado de filtrar heroes por tipo.

        String tipo = (String) cmbTipoHeroe.getSelectedItem(); // Obtiene el tipo de heroe seleccionado en el JComboBox.

        if (tipo == null) { // Comprueba si no existe una opcion de tipo seleccionada.
            throw new IllegalArgumentException( // Prepara una excepcion si el usuario no selecciono un tipo valido.
                    "Seleccione un tipo de superhéroe."); // Indica que debe seleccionarse un tipo de superheroe.
        } // Finaliza la comprobacion del tipo seleccionado.

        StringBuilder reporte = new StringBuilder(); // Crea un acumulador de texto para el reporte filtrado.
        reporte.append("SUPERHÉROES DEL TIPO: ") // Comienza el encabezado con el tipo de superheroes solicitado.
                .append(tipo).append("\n\n"); // Agrega el tipo seleccionado y dos saltos de linea al encabezado.

        int cantidad = 0; // Inicializa el contador de superheroes que cumplen el filtro.

        // Recorre la lista y filtra por el tipo seleccionado.
        for (Superheroe heroe : DatosSistema.obtenerSuperheroes()) { // Recorre todos los superheroes para comparar su tipo con el seleccionado.

            if (obtenerTipoHeroe(heroe).equals(tipo)) { // Comprueba si el tipo del heroe actual coincide con el filtro.

                reporte.append(datosSuperheroe(heroe)); // Agrega al reporte los datos completos del heroe que coincide.
                cantidad++; // Aumenta el contador de superheroes encontrados.
            } // Finaliza la comprobacion del tipo del heroe.
        } // Termina el recorrido de los superheroes.

        if (cantidad == 0) { // Comprueba si ningun heroe coincide con el tipo indicado.
            reporte.append("No hay superhéroes de este tipo."); // Agrega un aviso de que no hay superheroes de ese tipo.
        } // Finaliza la comprobacion de resultados vacios.

        mostrarResultado(reporte.toString()); // Muestra el resultado del filtro dentro del formulario.
    } // Finaliza el tercer reporte.

    
    // REPORTE 4: Muestra todos los equipos registrados.
    private void reporteTodosEquipos() { // Inicia el cuarto reporte, que muestra todos los equipos registrados.

        StringBuilder reporte = new StringBuilder(); // Crea el acumulador de texto del reporte general de equipos.
        reporte.append("REPORTE DE TODOS LOS EQUIPOS\n\n"); // Agrega el titulo del reporte de todos los equipos.

        int cantidad = 0; // Inicializa el contador de equipos mostrados en cero.

        // Recorre todos los equipos de rescate.
        for (EquipoRescate equipo : DatosSistema.obtenerEquipos()) { // Recorre todos los equipos que estan registrados en DatosSistema.

            reporte.append(datosEquipo(equipo)); // Agrega al reporte los datos completos del equipo actual.
            cantidad++; // Incrementa la cantidad de equipos que se han recorrido.
        } // Termina el recorrido de todos los equipos.

        if (cantidad == 0) { // Comprueba si la lista de equipos esta vacia.
            reporte.append("No hay equipos registrados."); // Muestra un aviso cuando no existen equipos registrados.
        } // Finaliza la comprobacion de lista vacia.

        mostrarResultado(reporte.toString()); // Muestra el reporte completo de equipos en el formulario.
    } // Finaliza el cuarto reporte.

    // REPORTE 5: Muestra el equipo de mayor costo operativo.
    private void reporteEquipoMayorCosto() { // Inicia el quinto reporte, que busca el equipo con mayor costo operativo.

        EquipoRescate mayor = null; // Declara una referencia que inicialmente no apunta a ningun equipo.
        double costoMayor = 0; // Inicializa en cero el costo mas alto encontrado.

        // Compara el costo operativo de todos los equipos.
        for (EquipoRescate equipo : DatosSistema.obtenerEquipos()) { // Recorre los equipos registrados para comparar sus costos.

            double costo = equipo.CalcularCostoRescate(); // Calcula el costo operativo del equipo que se esta revisando.

            if (mayor == null || costo > costoMayor) { // Comprueba si es el primer equipo o si su costo supera el mayor encontrado.

                mayor = equipo; // Conserva el equipo actual como el de mayor costo hasta el momento.
                costoMayor = costo; // Actualiza el valor del costo maximo encontrado.
            } // Finaliza la condicion que compara los costos.
        } // Termina el recorrido de los equipos registrados.

        StringBuilder reporte = new StringBuilder(); // Crea el acumulador de texto para el resultado de mayor costo.
        reporte.append("EQUIPO DE MAYOR COSTO OPERATIVO\n\n"); // Agrega el titulo del reporte de equipo de mayor costo.

        if (mayor == null) { // Comprueba si no se encontro ningun equipo durante el recorrido.

            reporte.append("No hay equipos registrados."); // Muestra un aviso cuando no hay equipos registrados.

        } else { // Entra a este bloque cuando si existe un equipo registrado.

            // Muestra el equipo con el costo mas alto.
            reporte.append(datosEquipo(mayor)); // Agrega los datos del equipo que tiene el mayor costo operativo.
        } // Finaliza la condicion de existencia del equipo de mayor costo.

        mostrarResultado(reporte.toString()); // Muestra en pantalla el resultado del reporte.
    } // Finaliza el quinto reporte.

    // REPORTE 6: Busca equipos por tipo de emergencia.
    private void reporteEquiposPorEmergencia() { // Inicia el sexto reporte, que busca equipos segun su emergencia.

        String emergencia = // Declara una variable para guardar el tipo de emergencia seleccionado.
                (String) cmbTipoEmergencia.getSelectedItem(); // Obtiene el texto seleccionado en el JComboBox de emergencias.

        if (emergencia == null) { // Comprueba si no se selecciono ninguna emergencia.
            throw new IllegalArgumentException( // Prepara una excepcion para impedir filtrar sin emergencia.
                    "Seleccione un tipo de emergencia."); // Indica que se debe elegir un tipo de emergencia.
        } // Finaliza la validacion de la opcion seleccionada.

        StringBuilder reporte = new StringBuilder(); // Crea el acumulador de texto para el filtro de equipos.

        reporte.append("EQUIPOS POR TIPO DE EMERGENCIA\n"); // Agrega el titulo del reporte por tipo de emergencia.
        reporte.append("Emergencia: ") // Comienza el subtitulo donde se mostrara la emergencia seleccionada.
                .append(emergencia).append("\n\n"); // Agrega la emergencia elegida y dos saltos de linea.

        int cantidad = 0; // Inicializa el contador de equipos que cumplen el filtro.

        // Recorre los equipos y compara su emergencia.
        for (EquipoRescate equipo : DatosSistema.obtenerEquipos()) { // Recorre todos los equipos de rescate registrados en memoria.

            if (equipo.getTipoEmergencia() // Obtiene el tipo de emergencia del equipo actual para compararlo.
                    .equalsIgnoreCase(emergencia)) { // Compara la emergencia del equipo con la elegida sin distinguir mayusculas.

                reporte.append(datosEquipo(equipo)); // Agrega el equipo al reporte si corresponde a esa emergencia.
                cantidad++; // Aumenta el contador de equipos encontrados.
            } // Finaliza la comprobacion del tipo de emergencia actual.
        } // Termina el recorrido de los equipos registrados.

        if (cantidad == 0) { // Comprueba si no se encontro ningun equipo del tipo seleccionado.
            reporte.append( // Comienza a agregar el aviso de que no hay equipos coincidentes.
                    "No se encontraron equipos para esta emergencia."); // Completa el mensaje que informa que no hay equipos para esa emergencia.
        } // Finaliza la comprobacion de resultados vacios.

        mostrarResultado(reporte.toString()); // Muestra el reporte de emergencias en el area de resultados.
    } // Finaliza el sexto y ultimo reporte.

    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked") // Indica al compilador que no muestre determinadas advertencias de tipos durante la creacion del formulario.
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() { // Inicia el metodo generado por NetBeans que construye y organiza los componentes graficos.

        lblTitulo = new javax.swing.JLabel(); // Crea el componente de la interfaz: etiqueta con el titulo de la ventana de reportes.
        txtBuscarId = new javax.swing.JTextField(); // Crea el componente de la interfaz: campo donde el usuario escribe el identificador del heroe.
        jLabel1 = new javax.swing.JLabel(); // Crea el componente de la interfaz: etiqueta que identifica el campo de ID del heroe.
        jLabel2 = new javax.swing.JLabel(); // Crea el componente de la interfaz: etiqueta que identifica el filtro de tipo de heroe.
        cmbTipoHeroe = new javax.swing.JComboBox<>(); // Crea el componente de la interfaz: lista desplegable donde se selecciona el tipo de heroe.
        jLabel3 = new javax.swing.JLabel(); // Crea el componente de la interfaz: etiqueta que identifica el filtro de emergencia.
        cmbTipoEmergencia = new javax.swing.JComboBox<>(); // Crea el componente de la interfaz: lista desplegable con los cuatro tipos de emergencia.
        jScrollPane1 = new javax.swing.JScrollPane(); // Crea el componente de la interfaz: contenedor con desplazamiento para el texto de resultados.
        txtResultados = new javax.swing.JTextArea(); // Crea el componente de la interfaz: area de texto donde se muestran los reportes.
        jLabel4 = new javax.swing.JLabel(); // Crea el componente de la interfaz: etiqueta que identifica el area de resultados.
        btnTodosHeroes = new javax.swing.JButton(); // Crea el componente de la interfaz: boton para consultar todos los superheroes.
        btnBuscarHeroe = new javax.swing.JButton(); // Crea el componente de la interfaz: boton para buscar un heroe por identificador.
        btnFiltrarTipo = new javax.swing.JButton(); // Crea el componente de la interfaz: boton para filtrar superheroes por tipo.
        jLabel5 = new javax.swing.JLabel(); // Crea el componente de la interfaz: subtitulo que identifica los reportes de superheroes.
        jLabel6 = new javax.swing.JLabel(); // Crea el componente de la interfaz: subtitulo que identifica los reportes de equipos.
        btnTodosEquipos = new javax.swing.JButton(); // Crea el componente de la interfaz: boton que muestra todos los equipos de rescate.
        btnMayorCosto = new javax.swing.JButton(); // Crea el componente de la interfaz: boton que busca el equipo de mayor costo.
        btnFiltrarEmergencia = new javax.swing.JButton(); // Crea el componente de la interfaz: boton que filtra equipos por tipo de emergencia.
        btnVolver = new javax.swing.JButton(); // Crea el componente de la interfaz: boton que regresa al menu principal.

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE); // Hace que cerrar esta ventana termine la aplicacion, como esta configurado en el codigo original.

        lblTitulo.setText("MÓDULO DE REPORTES"); // Establece el texto visible del componente: etiqueta con el titulo de la ventana de reportes.

        jLabel1.setText("ID del héroe"); // Establece el texto visible del componente: etiqueta que identifica el campo de ID del heroe.

        jLabel2.setText("Tipo de héroe"); // Establece el texto visible del componente: etiqueta que identifica el filtro de tipo de heroe.

        cmbTipoHeroe.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tecnológico", "Mutante", "Mágico" })); // Configura los tres tipos de heroes disponibles en el selector.

        jLabel3.setText("Tipo de emergencia"); // Establece el texto visible del componente: etiqueta que identifica el filtro de emergencia.

        cmbTipoEmergencia.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Desastres naturales", "Invasión alienígena", "Amenaza nuclear", "Villano de alto riesgo" })); // Configura las cuatro emergencias que puede seleccionar el usuario.

        txtResultados.setColumns(20); // Establece un ancho inicial de veinte columnas para el area de texto.
        txtResultados.setRows(5); // Establece cinco filas como tamano inicial del area de texto.
        jScrollPane1.setViewportView(txtResultados); // Coloca el area de resultados dentro del contenedor desplazable.

        jLabel4.setText("Resultados del reporte"); // Establece el texto visible del componente: etiqueta que identifica el area de resultados.

        btnTodosHeroes.setText("Todos los héroes"); // Establece el texto visible del componente: boton para consultar todos los superheroes.
        btnTodosHeroes.addActionListener(this::btnTodosHeroesActionPerformed); // Relaciona el clic de btnTodosHeroes con su metodo btnTodosHeroesActionPerformed.

        btnBuscarHeroe.setText("Buscar por ID"); // Establece el texto visible del componente: boton para buscar un heroe por identificador.
        btnBuscarHeroe.addActionListener(this::btnBuscarHeroeActionPerformed); // Relaciona el clic de btnBuscarHeroe con su metodo btnBuscarHeroeActionPerformed.

        btnFiltrarTipo.setText("Filtrar por tipo"); // Establece el texto visible del componente: boton para filtrar superheroes por tipo.
        btnFiltrarTipo.addActionListener(this::btnFiltrarTipoActionPerformed); // Relaciona el clic de btnFiltrarTipo con su metodo btnFiltrarTipoActionPerformed.

        jLabel5.setText("Reportes de superhéroes"); // Establece el texto visible del componente: subtitulo que identifica los reportes de superheroes.

        jLabel6.setText("Reportes de equipos"); // Establece el texto visible del componente: subtitulo que identifica los reportes de equipos.

        btnTodosEquipos.setText("Todos los equipos"); // Establece el texto visible del componente: boton que muestra todos los equipos de rescate.
        btnTodosEquipos.addActionListener(this::btnTodosEquiposActionPerformed); // Relaciona el clic de btnTodosEquipos con su metodo btnTodosEquiposActionPerformed.

        btnMayorCosto.setText("Equipo de mayor costo"); // Establece el texto visible del componente: boton que busca el equipo de mayor costo.
        btnMayorCosto.addActionListener(this::btnMayorCostoActionPerformed); // Relaciona el clic de btnMayorCosto con su metodo btnMayorCostoActionPerformed.

        btnFiltrarEmergencia.setText("Filtrar por emergencia"); // Establece el texto visible del componente: boton que filtra equipos por tipo de emergencia.
        btnFiltrarEmergencia.addActionListener(this::btnFiltrarEmergenciaActionPerformed); // Relaciona el clic de btnFiltrarEmergencia con su metodo btnFiltrarEmergenciaActionPerformed.

        btnVolver.setText("Volver"); // Establece el texto visible del componente: boton que regresa al menu principal.
        btnVolver.addActionListener(this::btnVolverActionPerformed); // Relaciona el clic de btnVolver con su metodo btnVolverActionPerformed.

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane()); // Crea el administrador GroupLayout para acomodar los componentes del formulario.
        getContentPane().setLayout(layout); // Asigna el administrador de posiciones al contenido de la ventana.
        layout.setHorizontalGroup( // Comienza la configuracion de posiciones horizontales del formulario.
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Agrupa componentes alineados en paralelo dentro del diseno.
            .addGroup(layout.createSequentialGroup() // Agrega un grupo interno que organiza varios componentes de la ventana.
                .addContainerGap() // Agrega un margen de separacion junto al borde del formulario.
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Agrega un grupo interno que organiza varios componentes de la ventana.
                    .addGroup(layout.createSequentialGroup() // Agrega un grupo interno que organiza varios componentes de la ventana.
                        .addComponent(btnTodosEquipos) // Coloca en el diseno horizontal el btnTodosEquipos (boton que muestra todos los equipos de rescate).
                        .addGap(18, 18, 18) // Deja un espacio de separacion entre componentes del formulario.
                        .addComponent(btnMayorCosto) // Coloca en el diseno horizontal el btnMayorCosto (boton que busca el equipo de mayor costo).
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE) // Deja una separacion recomendada por Swing entre controles.
                        .addComponent(btnFiltrarEmergencia)) // Coloca en el diseno horizontal el btnFiltrarEmergencia (boton que filtra equipos por tipo de emergencia).
                    .addGroup(layout.createSequentialGroup() // Agrega un grupo interno que organiza varios componentes de la ventana.
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Agrega un grupo interno que organiza varios componentes de la ventana.
                            .addGroup(layout.createSequentialGroup() // Agrega un grupo interno que organiza varios componentes de la ventana.
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Agrega un grupo interno que organiza varios componentes de la ventana.
                                    .addComponent(jLabel1) // Coloca en el diseno horizontal el jLabel1 (etiqueta que identifica el campo de ID del heroe).
                                    .addComponent(txtBuscarId, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)) // Coloca en el diseno horizontal el txtBuscarId (campo donde el usuario escribe el identificador del heroe).
                                .addGap(40, 40, 40) // Deja un espacio de separacion entre componentes del formulario.
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Agrega un grupo interno que organiza varios componentes de la ventana.
                                    .addGroup(layout.createSequentialGroup() // Agrega un grupo interno que organiza varios componentes de la ventana.
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Agrega un grupo interno que organiza varios componentes de la ventana.
                                            .addComponent(btnBuscarHeroe) // Coloca en el diseno horizontal el btnBuscarHeroe (boton para buscar un heroe por identificador).
                                            .addComponent(lblTitulo) // Coloca en el diseno horizontal el lblTitulo (etiqueta con el titulo de la ventana de reportes).
                                            .addComponent(jLabel2)) // Coloca en el diseno horizontal el jLabel2 (etiqueta que identifica el filtro de tipo de heroe).
                                        .addGap(21, 21, 21) // Deja un espacio de separacion entre componentes del formulario.
                                        .addComponent(btnFiltrarTipo)) // Coloca en el diseno horizontal el btnFiltrarTipo (boton para filtrar superheroes por tipo).
                                    .addComponent(cmbTipoHeroe, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))) // Coloca en el diseno horizontal el cmbTipoHeroe (lista desplegable donde se selecciona el tipo de heroe).
                            .addComponent(jLabel6) // Coloca en el diseno horizontal el jLabel6 (subtitulo que identifica los reportes de equipos).
                            .addComponent(jLabel4) // Coloca en el diseno horizontal el jLabel4 (etiqueta que identifica el area de resultados).
                            .addGroup(layout.createSequentialGroup() // Agrega un grupo interno que organiza varios componentes de la ventana.
                                .addGap(314, 314, 314) // Deja un espacio de separacion entre componentes del formulario.
                                .addComponent(btnVolver)) // Coloca en el diseno horizontal el btnVolver (boton que regresa al menu principal).
                            .addComponent(jLabel5) // Coloca en el diseno horizontal el jLabel5 (subtitulo que identifica los reportes de superheroes).
                            .addComponent(btnTodosHeroes) // Coloca en el diseno horizontal el btnTodosHeroes (boton para consultar todos los superheroes).
                            .addGroup(layout.createSequentialGroup() // Agrega un grupo interno que organiza varios componentes de la ventana.
                                .addComponent(jLabel3) // Coloca en el diseno horizontal el jLabel3 (etiqueta que identifica el filtro de emergencia).
                                .addGap(18, 18, 18) // Deja un espacio de separacion entre componentes del formulario.
                                .addComponent(cmbTipoEmergencia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)) // Coloca en el diseno horizontal el cmbTipoEmergencia (lista desplegable con los cuatro tipos de emergencia).
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)) // Coloca en el diseno horizontal el jScrollPane1 (contenedor con desplazamiento para el texto de resultados).
                        .addGap(0, 0, Short.MAX_VALUE))) // Deja un espacio de separacion entre componentes del formulario.
                .addContainerGap()) // Agrega un margen de separacion junto al borde del formulario.
        ); // Termina de configurar las posiciones horizontales.
        layout.setVerticalGroup( // Comienza la configuracion de posiciones verticales del formulario.
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Agrupa componentes alineados en paralelo dentro del diseno.
            .addGroup(layout.createSequentialGroup() // Agrega un grupo interno que organiza varios componentes de la ventana.
                .addContainerGap() // Agrega un margen de separacion junto al borde del formulario.
                .addComponent(lblTitulo) // Coloca en el diseno vertical el lblTitulo (etiqueta con el titulo de la ventana de reportes).
                .addGap(10, 10, 10) // Deja un espacio de separacion entre componentes del formulario.
                .addComponent(jLabel5) // Coloca en el diseno vertical el jLabel5 (subtitulo que identifica los reportes de superheroes).
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED) // Deja una separacion recomendada por Swing entre controles.
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Agrega un grupo interno que organiza varios componentes de la ventana.
                    .addComponent(btnTodosHeroes) // Coloca en el diseno vertical el btnTodosHeroes (boton para consultar todos los superheroes).
                    .addComponent(btnBuscarHeroe) // Coloca en el diseno vertical el btnBuscarHeroe (boton para buscar un heroe por identificador).
                    .addComponent(btnFiltrarTipo)) // Coloca en el diseno vertical el btnFiltrarTipo (boton para filtrar superheroes por tipo).
                .addGap(18, 18, 18) // Deja un espacio de separacion entre componentes del formulario.
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Agrega un grupo interno que organiza varios componentes de la ventana.
                    .addComponent(jLabel1) // Coloca en el diseno vertical el jLabel1 (etiqueta que identifica el campo de ID del heroe).
                    .addComponent(jLabel2)) // Coloca en el diseno vertical el jLabel2 (etiqueta que identifica el filtro de tipo de heroe).
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED) // Deja una separacion recomendada por Swing entre controles.
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Agrega un grupo interno que organiza varios componentes de la ventana.
                    .addComponent(txtBuscarId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca en el diseno vertical el txtBuscarId (campo donde el usuario escribe el identificador del heroe).
                    .addComponent(cmbTipoHeroe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)) // Coloca en el diseno vertical el cmbTipoHeroe (lista desplegable donde se selecciona el tipo de heroe).
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED) // Deja una separacion recomendada por Swing entre controles.
                .addComponent(jLabel6) // Coloca en el diseno vertical el jLabel6 (subtitulo que identifica los reportes de equipos).
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED) // Deja una separacion recomendada por Swing entre controles.
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Agrega un grupo interno que organiza varios componentes de la ventana.
                    .addComponent(btnTodosEquipos) // Coloca en el diseno vertical el btnTodosEquipos (boton que muestra todos los equipos de rescate).
                    .addComponent(btnMayorCosto) // Coloca en el diseno vertical el btnMayorCosto (boton que busca el equipo de mayor costo).
                    .addComponent(btnFiltrarEmergencia)) // Coloca en el diseno vertical el btnFiltrarEmergencia (boton que filtra equipos por tipo de emergencia).
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED) // Deja una separacion recomendada por Swing entre controles.
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Agrega un grupo interno que organiza varios componentes de la ventana.
                    .addGroup(layout.createSequentialGroup() // Agrega un grupo interno que organiza varios componentes de la ventana.
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Agrega un grupo interno que organiza varios componentes de la ventana.
                            .addComponent(jLabel3) // Coloca en el diseno vertical el jLabel3 (etiqueta que identifica el filtro de emergencia).
                            .addComponent(cmbTipoEmergencia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)) // Coloca en el diseno vertical el cmbTipoEmergencia (lista desplegable con los cuatro tipos de emergencia).
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED) // Deja una separacion recomendada por Swing entre controles.
                        .addComponent(jLabel4) // Coloca en el diseno vertical el jLabel4 (etiqueta que identifica el area de resultados).
                        .addGap(18, 18, 18) // Deja un espacio de separacion entre componentes del formulario.
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca en el diseno vertical el jScrollPane1 (contenedor con desplazamiento para el texto de resultados).
                        .addGap(0, 30, Short.MAX_VALUE)) // Deja un espacio de separacion entre componentes del formulario.
                    .addGroup(layout.createSequentialGroup() // Agrega un grupo interno que organiza varios componentes de la ventana.
                        .addGap(0, 0, Short.MAX_VALUE) // Deja un espacio de separacion entre componentes del formulario.
                        .addComponent(btnVolver))) // Coloca en el diseno vertical el btnVolver (boton que regresa al menu principal).
                .addContainerGap()) // Agrega un margen de separacion junto al borde del formulario.
        ); // Termina de configurar las posiciones verticales.

        pack(); // Ajusta el tamano de la ventana segun los componentes agregados.
    }// </editor-fold>//GEN-END:initComponents

    private void btnTodosHeroesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTodosHeroesActionPerformed
     // Muestra todos los superheroes.
        reporteTodosHeroes(); // Ejecuta el metodo que muestra todos los superheroes registrados.
    }//GEN-LAST:event_btnTodosHeroesActionPerformed

    private void btnBuscarHeroeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarHeroeActionPerformed
    // Busca un superheroe y controla los errores.
        try { // Inicia el intento de busqueda y permite controlar errores de entrada.

            reporteBuscarHeroe(); // Ejecuta la busqueda del superheroe mediante el ID ingresado.

        } catch (IllegalArgumentException ex) { // Captura errores de validacion, como buscar sin escribir un identificador.

            JOptionPane.showMessageDialog(this, // Comienza a mostrar una ventana con la explicacion del error.
                    ex.getMessage(), // Obtiene el detalle del error que produjo la excepcion.
                    "Error en la búsqueda", // Establece el titulo de la ventana de error de busqueda.
                    JOptionPane.ERROR_MESSAGE); // Indica que el mensaje aparezca con el icono de error.
        }     // Termina el bloque que muestra el error de la busqueda.
    }//GEN-LAST:event_btnBuscarHeroeActionPerformed

    private void btnFiltrarTipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarTipoActionPerformed
    // Genera el reporte del tipo seleccionado.
            try { // Inicia el intento de generar el filtro por tipo de heroe.

                reporteHeroesPorTipo(); // Ejecuta el reporte que consulta heroes del tipo seleccionado.

            } catch (IllegalArgumentException ex) { // Captura las excepciones de validacion del filtro.

                JOptionPane.showMessageDialog(this, // Comienza a mostrar el mensaje correspondiente al error.
                        ex.getMessage(), // Obtiene el detalle de la excepcion producida.
                        "Error en el filtro", // Establece el titulo de la ventana de error del filtro.
                        JOptionPane.ERROR_MESSAGE); // Indica que se muestre el icono de error.
            } // Finaliza el bloque de control de errores del filtro.
    }//GEN-LAST:event_btnFiltrarTipoActionPerformed

    private void btnTodosEquiposActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTodosEquiposActionPerformed
      // Muestra todos los equipos de rescate.
          reporteTodosEquipos(); // Ejecuta el metodo que genera el reporte de todos los equipos.
    }//GEN-LAST:event_btnTodosEquiposActionPerformed

    private void btnMayorCostoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMayorCostoActionPerformed
      // Muestra el equipo con el mayor costo operativo.
           reporteEquipoMayorCosto(); // Ejecuta la comparacion de costos para mostrar el equipo mas caro.
    }//GEN-LAST:event_btnMayorCostoActionPerformed

    private void btnFiltrarEmergenciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarEmergenciaActionPerformed
       // Busca los equipos de la emergencia seleccionada.
            try { // Inicia el bloque que intenta ejecutar el filtro de emergencia.

                reporteEquiposPorEmergencia(); // Genera el reporte con los equipos de la emergencia seleccionada.

            } catch (IllegalArgumentException ex) { // Captura errores de validacion del filtro de emergencias.

                JOptionPane.showMessageDialog(this, // Comienza a mostrar un cuadro de dialogo con el error.
                        ex.getMessage(), // Coloca en el cuadro el mensaje de la excepcion.
                        "Error en el filtro", // Establece el titulo que identifica el error de filtro.
                        JOptionPane.ERROR_MESSAGE); // Indica que se use el icono de error.
            } // Finaliza el bloque que controla errores del filtro.
    }//GEN-LAST:event_btnFiltrarEmergenciaActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
         // Abre nuevamente el menu principal.
            FrmPrincipal principal = new FrmPrincipal(); // Crea una nueva instancia de la ventana del menu principal.
            principal.setVisible(true); // Hace visible la ventana principal que se acaba de crear.

            // Cierra la ventana de reportes.
            dispose(); // Cierra la ventana actual de reportes.
    }//GEN-LAST:event_btnVolverActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) { // Declara el metodo principal que permite ejecutar este formulario directamente.
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try { // Inicia el bloque para intentar configurar la apariencia visual Nimbus.
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) { // Recorre las apariencias de Swing que estan instaladas en el sistema.
                if ("Nimbus".equals(info.getName())) { // Comprueba si una de las apariencias disponibles se llama Nimbus.
                    javax.swing.UIManager.setLookAndFeel(info.getClassName()); // Aplica el estilo visual Nimbus al formulario.
                    break; // Termina el recorrido cuando se encontro y aplico Nimbus.
                } // Finaliza la comprobacion del nombre Nimbus.
            } // Termina el recorrido de apariencias instaladas.
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) { // Captura errores de configuracion o incompatibilidad del estilo.
            logger.log(java.util.logging.Level.SEVERE, null, ex); // Registra el problema con nivel grave para facilitar su diagnostico.
        } // Finaliza el control de posibles errores al elegir el estilo.
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrmReportes().setVisible(true)); // Programa la apertura del formulario en el hilo de eventos de Swing.
    } // Finaliza el metodo principal de FrmReportes.

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscarHeroe; // Declara la referencia al componente: boton para buscar un heroe por identificador.
    private javax.swing.JButton btnFiltrarEmergencia; // Declara la referencia al componente: boton que filtra equipos por tipo de emergencia.
    private javax.swing.JButton btnFiltrarTipo; // Declara la referencia al componente: boton para filtrar superheroes por tipo.
    private javax.swing.JButton btnMayorCosto; // Declara la referencia al componente: boton que busca el equipo de mayor costo.
    private javax.swing.JButton btnTodosEquipos; // Declara la referencia al componente: boton que muestra todos los equipos de rescate.
    private javax.swing.JButton btnTodosHeroes; // Declara la referencia al componente: boton para consultar todos los superheroes.
    private javax.swing.JButton btnVolver; // Declara la referencia al componente: boton que regresa al menu principal.
    private javax.swing.JComboBox<String> cmbTipoEmergencia; // Declara la referencia al componente: lista desplegable con los cuatro tipos de emergencia.
    private javax.swing.JComboBox<String> cmbTipoHeroe; // Declara la referencia al componente: lista desplegable donde se selecciona el tipo de heroe.
    private javax.swing.JLabel jLabel1; // Declara la referencia al componente: etiqueta que identifica el campo de ID del heroe.
    private javax.swing.JLabel jLabel2; // Declara la referencia al componente: etiqueta que identifica el filtro de tipo de heroe.
    private javax.swing.JLabel jLabel3; // Declara la referencia al componente: etiqueta que identifica el filtro de emergencia.
    private javax.swing.JLabel jLabel4; // Declara la referencia al componente: etiqueta que identifica el area de resultados.
    private javax.swing.JLabel jLabel5; // Declara la referencia al componente: subtitulo que identifica los reportes de superheroes.
    private javax.swing.JLabel jLabel6; // Declara la referencia al componente: subtitulo que identifica los reportes de equipos.
    private javax.swing.JScrollPane jScrollPane1; // Declara la referencia al componente: contenedor con desplazamiento para el texto de resultados.
    private javax.swing.JLabel lblTitulo; // Declara la referencia al componente: etiqueta con el titulo de la ventana de reportes.
    private javax.swing.JTextField txtBuscarId; // Declara la referencia al componente: campo donde el usuario escribe el identificador del heroe.
    private javax.swing.JTextArea txtResultados; // Declara la referencia al componente: area de texto donde se muestran los reportes.
    // End of variables declaration//GEN-END:variables
} // Finaliza la clase FrmReportes.
