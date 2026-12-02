
package archivos; // Indica que esta clase pertenece al paquete archivos del proyecto.

import java.io.IOException; // Importa IOException para informar problemas al leer o escribir archivos.
import java.nio.charset.StandardCharsets; // Importa StandardCharsets para utilizar la codificacion UTF-8 en los textos.
import java.nio.file.Files; // Importa Files para crear carpetas, leer archivos y escribir su contenido.
import java.nio.file.Path; // Importa Path para representar la ruta de un archivo o carpeta.
import java.nio.file.Paths; // Importa Paths para construir la ubicacion donde se guardan los equipos.
import java.util.ArrayList; // Importa ArrayList para manejar listas de equipos, integrantes y lineas.
import java.util.HashSet; // Importa HashSet para evitar identificadores repetidos.
import java.util.List; // Importa List para manejar todas las lineas leidas del archivo.

import logica.DatosSistema; // Permite consultar y reemplazar los registros almacenados en DatosSistema.
import logica.EquipoRescate; // Importa la clase que representa cada equipo de rescate.
import logica.Superheroe; // Importa la clase padre de los heroes integrantes de cada equipo.

// Clase encargada de guardar y cargar los equipos de rescate.
public class ArchivoEquipos { // Declara la clase que administra la escritura y lectura de Equipos.txt.

    // Carpeta donde se almacenan los archivos TXT.
    private static final Path CARPETA = Paths.get("datos"); // Establece datos como carpeta donde se guardaran los archivos.

    // Nombre del archivo de equipos.
    private static final String NOMBRE_ARCHIVO = "Equipos.txt"; // Guarda el nombre del archivo de equipos como una constante.

    // Evita crear objetos innecesarios de esta clase.
    private ArchivoEquipos() { // Inicia el constructor privado para impedir crear objetos de esta clase.
    } // Finaliza el constructor privado.

    // METODO PARA GUARDAR LOS EQUIPOS.
    public static void guardar() throws IOException { // Declara el metodo estatico que guarda los equipos y puede lanzar una IOException.

        // Crea la carpeta de datos si no existe.
        Files.createDirectories(CARPETA); // Crea la carpeta datos si todavia no existe.

        // Lista que contendra las lineas del archivo.
        ArrayList<String> lineas = new ArrayList<>(); // Crea una lista vacia donde se preparara cada linea del archivo.

        // Recorre todos los equipos registrados.
        for (EquipoRescate equipo : DatosSistema.obtenerEquipos()) { // Recorre uno por uno todos los equipos registrados en memoria.

            // Guarda los datos generales del equipo.
            lineas.add(equipo.getIdEquipo()); // Agrega el identificador como primer dato del equipo.
            lineas.add(equipo.getNombreEquipo()); // Agrega el nombre del equipo a la lista de lineas.
            lineas.add(equipo.getTipoEmergencia()); // Guarda el tipo de emergencia correspondiente al equipo.
            lineas.add(equipo.getNivelAmenaza()); // Guarda el nivel de amenaza que tiene asignado el equipo.
            lineas.add(equipo.getCiudadAsignada()); // Agrega la ciudad asignada como otro dato del registro.
            lineas.add(String.valueOf( // Comienza a convertir a texto el valor de tecnologia especial.
                    equipo.isUsoTecnologiaEspecial())); // Obtiene true o false y lo agrega a las lineas del archivo.

            // Obtiene los integrantes del equipo.
            ArrayList<Superheroe> integrantes = // Declara la lista que contendra los heroes integrantes de este equipo.
                    equipo.getListaSuperheroes(); // Obtiene de este equipo su lista actual de superheroes.

            // Guarda la cantidad de integrantes.
            lineas.add(String.valueOf(integrantes.size())); // Convierte a texto la cantidad de integrantes y la guarda.

            // Prepara los identificadores de los integrantes.
            StringBuilder codigos = new StringBuilder(); // Crea un objeto para reunir los ID de los integrantes en un solo texto.

            for (Superheroe heroe : integrantes) { // Recorre cada superheroe que forma parte del equipo actual.

                if (codigos.length() > 0) { // Comprueba si ya se habia agregado algun identificador al texto.
                    codigos.append(","); // Agrega una coma para separar el siguiente ID del anterior.
                } // Finaliza la condicion que agrega la coma separadora.

                codigos.append(heroe.getIdHeroe()); // Agrega al texto el identificador del superheroe actual.
            } // Termina el recorrido de integrantes de este equipo.

            // Guarda los ID separados por comas.
            // Utiliza "-" si el equipo quedo sin integrantes.
            lineas.add(codigos.length() == 0 // Comprueba si el texto de identificadores esta vacio.
                    ? "-" : codigos.toString()); // Guarda un guion si no hay integrantes; en otro caso guarda sus ID separados por comas.
        } // Termina el recorrido del equipo y comienza el siguiente si existe.

        // Escribe todos los equipos en el archivo TXT.
        Files.write( // Inicia la escritura de los datos reunidos en el archivo TXT.
                CARPETA.resolve(NOMBRE_ARCHIVO), // Indica la ruta formada por la carpeta datos y Equipos.txt.
                lineas, // Envia las lineas que contienen los registros de todos los equipos.
                StandardCharsets.UTF_8); // Escribe las lineas con codificacion UTF-8 y termina la llamada.
    } // Finaliza el metodo que guarda los equipos.

    // METODO PARA CARGAR LOS EQUIPOS.
    public static void cargar() throws IOException { // Declara el metodo que recupera equipos desde el TXT y puede lanzar IOException.

        Path ruta = CARPETA.resolve(NOMBRE_ARCHIVO); // Construye la ruta completa del archivo Equipos.txt.

        // Comprueba que el archivo exista.
        if (!Files.exists(ruta)) { // Comprueba si el archivo de equipos no existe en esa ruta.
            throw new IOException( // Prepara una excepcion de lectura cuando no encuentra el archivo.
                    "No se encontro Equipos. " // Empieza el mensaje de error indicando que no encontro el archivo de equipos.
                    + "Primero debe guardar los equipos."); // Completa el mensaje que solicita guardar los equipos primero.
        } // Termina la comprobacion de existencia del archivo.

        // Lee todas las lineas del archivo.
        List<String> lineas = // Declara la lista que almacenara las lineas recuperadas del TXT.
                Files.readAllLines(ruta, StandardCharsets.UTF_8); // Lee todas las lineas del archivo utilizando codificacion UTF-8.

        // Cada equipo ocupa ocho lineas.
        if (lineas.size() % 8 != 0) { // Comprueba que el total de lineas sea multiplo de ocho.
            throw new IOException( // Prepara una excepcion si el archivo tiene registros incompletos.
                    "El archivo Equipos tiene un formato incorrecto."); // Describe el error de formato del archivo de equipos.
        } // Termina la validacion de cantidad de lineas.

        // Almacena temporalmente los equipos recuperados.
        ArrayList<EquipoRescate> recuperados = new ArrayList<>(); // Crea una lista temporal vacia para los equipos reconstruidos.

        // Controla los identificadores repetidos.
        HashSet<String> idsEquipos = new HashSet<>(); // Crea un conjunto que ayudara a detectar ID de equipo repetidos.

        // Recorre los registros de ocho lineas en ocho lineas.
        for (int i = 0; i < lineas.size(); i += 8) { // Avanza de ocho en ocho lineas, porque cada equipo utiliza ocho datos.

            try { // Inicia el bloque que intenta leer y validar un registro.

                // Recupera los datos generales del equipo.
                String id = lineas.get(i).trim(); // Lee el ID del equipo y elimina los espacios externos.
                String nombre = lineas.get(i + 1); // Obtiene el nombre del equipo desde la segunda linea de su registro.
                String emergencia = lineas.get(i + 2); // Recupera el tipo de emergencia que tenia guardado el equipo.
                String amenaza = lineas.get(i + 3); // Recupera el nivel de amenaza del equipo.
                String ciudad = lineas.get(i + 4); // Recupera la ciudad asignada al equipo.

                // Recupera el uso de tecnologia especial.
                String textoTecnologia = // Declara la variable que recibira el valor textual de tecnologia especial.
                        lineas.get(i + 5).trim(); // Lee el valor y elimina los espacios en blanco de sus extremos.

                if (!textoTecnologia.equals("true") // Comprueba si el texto es distinto de true.
                        && !textoTecnologia.equals("false")) { // Y tambien distinto de false; rechaza cualquier otro valor.

                    throw new IllegalArgumentException( // Prepara una excepcion porque el valor de tecnologia es incorrecto.
                            "El valor de tecnologia especial no es valido."); // Especifica el mensaje que describe el valor no permitido.
                } // Termina la validacion del texto true o false.

                boolean tecnologia = // Declara la variable booleana que indicara si el equipo usa tecnologia.
                        Boolean.parseBoolean(textoTecnologia); // Convierte el texto true o false en un valor booleano.

                // Recupera la cantidad de integrantes.
                int cantidad = // Declara la variable donde se almacenara la cantidad de integrantes.
                        Integer.parseInt(lineas.get(i + 6).trim()); // Lee la cantidad guardada y la convierte de texto a entero.

                if (cantidad < 0) { // Comprueba si la cantidad de integrantes es negativa.
                    throw new IllegalArgumentException( // Prepara una excepcion para rechazar esa cantidad invalida.
                            "La cantidad de integrantes no es valida."); // Indica mediante un mensaje que la cantidad no es valida.
                } // Termina la validacion de la cantidad de integrantes.

                // Recupera los identificadores de los integrantes.
                String textoIds = lineas.get(i + 7).trim(); // Recupera los ID de los integrantes de la ultima linea del equipo.

                String[] codigos = textoIds.equals("-") // Comprueba si se guardo un guion en lugar de identificadores.
                        ? new String[0] : textoIds.split(",", -1); // Usa un arreglo vacio para el guion o divide los ID por comas, conservando elementos vacios.

                // Comprueba que coincida la cantidad guardada.
                if (codigos.length != cantidad) { // Comprueba si el numero de ID coincide con la cantidad guardada.
                    throw new IllegalArgumentException( // Prepara una excepcion porque las cantidades no coinciden.
                            "La cantidad de integrantes no coincide."); // Define el mensaje que informa la diferencia de integrantes.
                } // Termina la comparacion entre cantidad e identificadores.

                // Crea la lista de integrantes recuperados.
                ArrayList<Superheroe> integrantes = // Declara una lista para reconstruir los superheroes del equipo.
                        new ArrayList<>(); // Crea la lista inicialmente vacia de integrantes recuperados.

                HashSet<String> idsIntegrantes = new HashSet<>(); // Crea un conjunto para detectar ID de integrantes repetidos.

                for (String codigo : codigos) { // Recorre uno por uno los identificadores leidos del registro.

                    String idHeroe = codigo.trim(); // Elimina los espacios alrededor del ID del heroe actual.

                    // Comprueba que no haya integrantes repetidos.
                    if (!idsIntegrantes.add(idHeroe)) { // Intenta agregar el ID al conjunto y comprueba si ya estaba registrado.
                        throw new IllegalArgumentException( // Prepara una excepcion cuando encuentra un integrante repetido.
                                "Hay integrantes repetidos."); // Indica que existen identificadores duplicados entre los integrantes.
                    } // Termina la comprobacion del ID repetido.

                    // Busca el superheroe previamente cargado.
                    Superheroe heroe = // Declara la referencia al superheroe que se intentara recuperar.
                            DatosSistema.buscarSuperheroe(idHeroe); // Busca en DatosSistema el objeto asociado al ID del integrante.

                    if (heroe == null) { // Comprueba si no se encontro ese superheroe registrado.
                        throw new IllegalArgumentException( // Prepara una excepcion porque el equipo tiene un ID sin heroe disponible.
                                "No se encontro al superheroe " // Empieza el mensaje indicando que no se encontro al superheroe.
                                + idHeroe // Agrega al mensaje el ID del heroe que falta.
                                + ". Cargue primero los superheroes."); // Indica que deben cargarse los superheroes antes que los equipos.
                    } // Finaliza la comprobacion de existencia del superheroe.

                    integrantes.add(heroe); // Agrega a la lista el objeto Superheroe encontrado.
                } // Finaliza el recorrido de los ID de integrantes.

                // Comprueba que el equipo no este repetido.
                if (!idsEquipos.add(id)) { // Intenta registrar el ID del equipo y detecta si ya aparecio antes.
                    throw new IllegalArgumentException( // Prepara una excepcion por identificadores de equipos repetidos.
                            "Hay identificadores de equipos repetidos."); // Indica que el archivo contiene equipos con ID duplicados.
                } // Finaliza la comprobacion del ID del equipo.

                // Reconstruye el equipo conservando su ID.
                EquipoRescate equipo = new EquipoRescate( // Comienza la construccion del equipo utilizando los datos recuperados.
                        id, // Envia el identificador original para conservarlo.
                        nombre, // Envia el nombre del equipo recuperado.
                        emergencia, // Envia el tipo de emergencia recuperado.
                        integrantes, // Envia la lista de superheroes reconstruida.
                        amenaza, // Envia el nivel de amenaza asignado.
                        ciudad, // Envia la ciudad que estaba asignada al equipo.
                        tecnologia); // Envia el valor de tecnologia especial y termina de crear el objeto.

                recuperados.add(equipo); // Agrega el equipo reconstruido a la lista temporal.

            } catch (IllegalArgumentException ex) { // Captura errores de conversion o de validacion durante la lectura.

                // Informa exactamente cual registro tiene problemas.
                throw new IOException( // Prepara una IOException que identificara el registro con problemas.
                        "Error en el equipo numero " // Empieza el mensaje indicando que hubo un error en un equipo.
                        + (i / 8 + 1) + ": " // Calcula el numero de equipo y lo incorpora al mensaje.
                        + ex.getMessage(), ex); // Agrega el detalle del error y conserva la excepcion original.
            } // Finaliza el bloque de control de errores del registro.
        } // Termina el recorrido de todos los equipos guardados.

        // Reemplaza los equipos solo cuando todos son validos.
        DatosSistema.reemplazarEquipos(recuperados); // Reemplaza los equipos de memoria solo despues de recuperar toda la lista.
    } // Finaliza el metodo que carga los equipos.
} // Finaliza la clase ArchivoEquipos.
