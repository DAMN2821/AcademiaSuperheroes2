
package archivos; // Indica que esta clase pertenece al paquete archivos del proyecto.

import java.io.IOException; // Importa IOException para controlar errores al leer o escribir archivos.
import java.nio.charset.StandardCharsets; // Importa StandardCharsets para indicar que los archivos de texto usan UTF-8.
import java.nio.file.Files; // Importa Files para crear carpetas, escribir archivos y leer su contenido.
import java.nio.file.Path; // Importa Path para representar las rutas de carpetas y archivos.
import java.nio.file.Paths; // Importa Paths para construir la ruta de la carpeta donde se guardan los datos.
import java.util.ArrayList; // Importa ArrayList para manejar listas de superheroes y lineas de texto.
import java.util.List; // Importa List para recibir las lineas leidas desde cada archivo.

import logica.DatosSistema; // Importa DatosSistema para consultar y reemplazar los superheroes registrados.
import logica.Superheroe; // Importa la clase padre Superheroe para trabajar con los tres tipos de heroes.
import logica.HeroeTecnologico; // Importa la clase HeroeTecnologico para guardar y reconstruir heroes tecnologicos.
import logica.HeroeMutante; // Importa la clase HeroeMutante para guardar y reconstruir heroes mutantes.
import logica.HeroeMagico; // Importa la clase HeroeMagico para guardar y reconstruir heroes magicos.

// Clase encargada de guardar y cargar los superheroes.
public class ArchivoSuperheroes { // Inicia la clase encargada de guardar y cargar los datos de superheroes.

    // Carpeta donde se almacenaran los archivos TXT.
    private static final Path CARPETA = Paths.get("datos"); // Define la carpeta datos como ubicacion comun de los archivos TXT.

    // Evita crear objetos innecesarios de esta clase.
    private ArchivoSuperheroes() { // Inicia el constructor privado que impide crear objetos de esta clase.
    } // Termina el constructor privado sin realizar ninguna operacion.

    // Guarda los superheroes en tres archivos independientes.
    public static void guardar() throws IOException { // Inicia el metodo para guardar los tres tipos de heroes; puede generar errores de archivos.

        Files.createDirectories(CARPETA); // Crea la carpeta datos si todavia no existe, evitando errores al guardar.

        guardarArchivo("HeroeTecnologico.txt", // Comienza a guardar los heroes tecnologicos en su archivo correspondiente.
                DatosSistema.obtenerHeroesTecnologicos()); // Obtiene la lista de heroes tecnologicos que se enviara al metodo de guardado.

        guardarArchivo("HeroeMutante.txt", // Comienza a guardar los heroes mutantes en el archivo HeroeMutante.txt.
                DatosSistema.obtenerHeroesMutantes()); // Obtiene la lista de heroes mutantes que se enviara al metodo de guardado.

        guardarArchivo("HeroeMagico.txt", // Comienza a guardar los heroes magicos en el archivo HeroeMagico.txt.
                DatosSistema.obtenerHeroesMagicos()); // Obtiene la lista de heroes magicos y completa la llamada de guardado.
    } // Finaliza el metodo que guarda los tres archivos de superheroes.

    // Guarda los datos de cada heroe en siete lineas.
    private static void guardarArchivo(String nombre, // Inicia el metodo privado que recibe el nombre de un archivo y la lista que guardara.
            ArrayList<? extends Superheroe> heroes) throws IOException { // Acepta listas de Superheroe o de sus clases hijas y permite informar errores de escritura.

        ArrayList<String> lineas = new ArrayList<>(); // Crea una lista vacia para reunir las lineas que se escribiran en el TXT.

        for (Superheroe heroe : heroes) { // Recorre uno por uno los superheroes que contiene la lista recibida.

            // Guarda los datos generales.
            lineas.add(heroe.getIdHeroe()); // Agrega el ID del heroe como primera linea de su registro.
            lineas.add(heroe.getNombreHeroico()); // Agrega el nombre heroico como segundo dato del registro.
            lineas.add(heroe.getNombreReal()); // Agrega el nombre real como tercer dato del registro.
            lineas.add(heroe.getEstado()); // Agrega el estado actual como cuarto dato del registro.
            lineas.add(String.valueOf(heroe.getSalarioMensual())); // Convierte el salario mensual a texto y lo agrega como quinto dato.

            // Guarda los datos propios del tipo de heroe.
            if (heroe instanceof HeroeTecnologico) { // Comprueba si el heroe actual pertenece a la clase HeroeTecnologico.

                HeroeTecnologico tecnologico = // Declara una variable especifica para trabajar con los datos del heroe tecnologico.
                        (HeroeTecnologico) heroe; // Convierte la referencia general del heroe a HeroeTecnologico.

                lineas.add(tecnologico.getNivelTecnologia()); // Guarda el nivel de tecnologia como sexto dato del heroe tecnologico.
                lineas.add(String.valueOf( // Comienza a convertir la cantidad de gadgets a texto para guardarla.
                        tecnologico.getCantidadGadgets())); // Obtiene la cantidad de gadgets y la agrega como septimo dato.

            } else if (heroe instanceof HeroeMutante) { // Si no era tecnologico, comprueba si el heroe actual es mutante.

                HeroeMutante mutante = (HeroeMutante) heroe; // Convierte el objeto Superheroe a HeroeMutante para acceder a sus atributos propios.

                lineas.add(mutante.getTipoMutacion()); // Guarda el tipo de mutacion como sexto dato del heroe mutante.
                lineas.add(String.valueOf( // Comienza la conversion del control del poder a texto para guardarlo.
                        mutante.getControlPoder())); // Obtiene el control del poder y lo agrega como septimo dato.

            } else if (heroe instanceof HeroeMagico) { // Si no coincide con los anteriores, comprueba si el heroe es magico.

                HeroeMagico magico = (HeroeMagico) heroe; // Convierte la referencia del heroe a HeroeMagico para consultar sus datos.

                lineas.add(magico.getTipoMagia()); // Guarda el tipo de magia como sexto dato del heroe magico.
                lineas.add(String.valueOf( // Comienza a convertir la cantidad de hechizos a texto para guardarla.
                        magico.getCantidadHechizos())); // Obtiene la cantidad de hechizos y la agrega como septimo dato.
            } // Termina la condicion que distingue los tres tipos de superheroes.
        } // Termina el recorrido de los superheroes que se van a guardar.

        // Escribe la informacion en el archivo correspondiente.
        Files.write(CARPETA.resolve(nombre), // Indica la ruta completa del archivo TXT donde se escribiran los datos.
                lineas, StandardCharsets.UTF_8); // Escribe todas las lineas reunidas utilizando la codificacion UTF-8.
    } // Termina el metodo privado que escribe un archivo de superheroes.

    // Carga los tres archivos de superheroes.
    public static void cargar() throws IOException { // Inicia el metodo que recupera los datos desde los tres archivos TXT.

        ArrayList<Superheroe> recuperados = new ArrayList<>(); // Crea una lista temporal para reunir todos los superheroes recuperados.

        // Recupera los registros de cada tipo.
        recuperados.addAll( // Comienza a incorporar a la lista los heroes leidos desde el primer archivo.
                leerArchivo("HeroeTecnologico.txt", "Tecnológico")); // Lee HeroeTecnologico.txt y reconstruye los heroes del tipo Tecnologico.

        recuperados.addAll( // Comienza a incorporar los heroes mutantes a la lista temporal.
                leerArchivo("HeroeMutante.txt", "Mutante")); // Lee HeroeMutante.txt y reconstruye los objetos del tipo Mutante.

        recuperados.addAll( // Comienza a incorporar los heroes magicos a la lista temporal.
                leerArchivo("HeroeMagico.txt", "Mágico")); // Lee HeroeMagico.txt y reconstruye los objetos del tipo Magico.

        // Reemplaza los registros cuando termina la lectura.
        DatosSistema.reemplazarSuperheroes(recuperados); // Reemplaza los registros anteriores solo despues de reunir los heroes cargados.
    } // Termina el metodo publico que carga los tres archivos de superheroes.

    // Lee un archivo y reconstruye sus superheroes.
    private static ArrayList<Superheroe> leerArchivo( // Inicia el metodo que leera un TXT y devolvera los superheroes reconstruidos.
            String nombre, String tipo) throws IOException { // Recibe el nombre del archivo y el tipo de heroe; puede informar errores de lectura.

        Path ruta = CARPETA.resolve(nombre); // Forma la ruta del archivo uniendo la carpeta datos con el nombre recibido.

        // Comprueba que el archivo exista.
        if (!Files.exists(ruta)) { // Comprueba si el archivo solicitado no existe en la ruta indicada.
            throw new IOException( // Prepara una excepcion para avisar que no puede encontrarse el archivo.
                    "No se encontro " + nombre // Comienza el mensaje indicando el nombre del archivo que falta.
                    + ". Primero debe guardar los superheroes."); // Completa el mensaje y explica que primero deben guardarse los superheroes.
        } // Termina la comprobacion de existencia del archivo.

        List<String> lineas = // Declara la lista que almacenara el contenido leido del archivo.
                Files.readAllLines(ruta, StandardCharsets.UTF_8); // Lee todas las lineas del TXT utilizando la codificacion UTF-8.

        // Cada registro debe contener exactamente siete datos.
        if (lineas.size() % 7 != 0) { // Comprueba que la cantidad de lineas sea multiplo de siete, como exige cada registro.
            throw new IOException( // Prepara una excepcion cuando el archivo tiene datos faltantes o sobrantes.
                    "El archivo " + nombre // Comienza el mensaje que identifica el archivo con problemas de formato.
                    + " esta incompleto o tiene un formato incorrecto."); // Completa el mensaje explicando que el contenido esta incompleto o mal formado.
        } // Finaliza la comprobacion de la cantidad correcta de lineas.

        ArrayList<Superheroe> resultado = new ArrayList<>(); // Crea una lista vacia para almacenar los superheroes reconstruidos del archivo.

        // Recupera los registros de siete lineas en siete lineas.
        for (int i = 0; i < lineas.size(); i += 7) { // Avanza de siete en siete lineas para leer cada registro de un superheroe.

            try { // Inicia el bloque que intenta convertir los datos y reconstruir cada heroe.

                String id = lineas.get(i); // Obtiene el identificador del heroe en la primera linea de su registro.
                String nombreHeroico = lineas.get(i + 1); // Obtiene el nombre heroico en la segunda linea del registro.
                String nombreReal = lineas.get(i + 2); // Obtiene el nombre real en la tercera linea del registro.
                String estado = lineas.get(i + 3); // Obtiene el estado del heroe en la cuarta linea del registro.

                double salario = // Declara la variable que recibira el salario mensual del heroe.
                        Double.parseDouble(lineas.get(i + 4)); // Lee el quinto dato y lo convierte de texto a numero decimal.

                String caracteristica = lineas.get(i + 5); // Lee el sexto dato, que corresponde a la caracteristica del tipo de heroe.

                int valor = // Declara la variable entera que recibira el ultimo dato del registro.
                        Integer.parseInt(lineas.get(i + 6)); // Lee el septimo dato y lo convierte de texto a numero entero.

                // Reconstruye el objeto del tipo correspondiente.
                if (tipo.equals("Tecnológico")) { // Comprueba si el archivo corresponde al tipo de heroe Tecnologico.

                    resultado.add(new HeroeTecnologico( // Comienza a crear un HeroeTecnologico y agregarlo a la lista de resultados.
                            id, nombreHeroico, nombreReal, // Entrega el ID y los nombres recuperados al constructor del heroe tecnologico.
                            estado, salario, caracteristica, valor)); // Completa los parametros generales y tecnologicos del objeto recuperado.

                } else if (tipo.equals("Mutante")) { // Si no es tecnologico, comprueba si se esta leyendo un heroe Mutante.

                    resultado.add(new HeroeMutante( // Comienza a crear un HeroeMutante y agregarlo a la lista recuperada.
                            id, nombreHeroico, nombreReal, // Entrega el ID y los nombres recuperados al constructor del heroe mutante.
                            estado, salario, caracteristica, valor)); // Completa el estado, salario y datos propios del mutante recuperado.

                } else { // Se ejecuta cuando el tipo no es Tecnologico ni Mutante.

                    resultado.add(new HeroeMagico( // Comienza a crear un HeroeMagico y agregarlo a la lista de resultados.
                            id, nombreHeroico, nombreReal, // Entrega el ID y los nombres recuperados al constructor del heroe magico.
                            estado, salario, caracteristica, valor)); // Completa los parametros generales y propios del heroe magico recuperado.
                } // Finaliza la seleccion de la clase de heroe que se debe reconstruir.

            } catch (IllegalArgumentException ex) { // Captura errores al convertir datos o al validar los objetos reconstruidos.

                // Informa el registro que contiene datos incorrectos.
                throw new IOException( // Prepara una excepcion de archivo que explicara en que registro ocurrio el error.
                        "Registro " + (i / 7 + 1) // Calcula el numero del registro afectado y lo incluye en el mensaje.
                        + " incorrecto en " + nombre // Agrega al mensaje el nombre del archivo que contiene el error.
                        + ": " + ex.getMessage(), ex); // Agrega la causa del error y conserva la excepcion original para su consulta.
            } // Termina el bloque de manejo de errores de lectura y reconstruccion.
        } // Finaliza el recorrido de todos los registros del archivo.

        return resultado; // Devuelve la lista de superheroes reconstruidos desde este TXT.
    } // Termina el metodo privado que lee los superheroes de un archivo.
} // Termina la clase ArchivoSuperheroes.
