
package logica; // Indica que esta clase pertenece al paquete logica.

// Importamos ArrayList para almacenar los objetos.
import java.util.ArrayList; // Importa ArrayList para almacenar los superheroes y equipos en listas.

// Clase que administra las listas generales del sistema.
// Permite compartir los registros entre las ventanas.
public class DatosSistema { // Declara la clase que administra los registros compartidos del sistema.

    // Listas independientes para cada tipo de superheroe.
    private static final ArrayList<HeroeTecnologico> heroesTecnologicos // Declara una lista estatica y privada para los heroes tecnologicos.
            = new ArrayList<>(); // Crea la lista vacia donde se almacenaran los heroes tecnologicos.

    private static final ArrayList<HeroeMutante> heroesMutantes // Declara una lista estatica y privada para los heroes mutantes.
            = new ArrayList<>(); // Crea la lista vacia donde se almacenaran los heroes mutantes.

    private static final ArrayList<HeroeMagico> heroesMagicos // Declara una lista estatica y privada para los heroes magicos.
            = new ArrayList<>(); // Crea la lista vacia donde se almacenaran los heroes magicos.

    // Lista general de equipos de rescate.
    private static final ArrayList<EquipoRescate> equipos // Declara la lista estatica que compartiran los equipos de rescate.
            = new ArrayList<>(); // Inicializa la lista vacia de equipos.

    // Constructor privado, evita crear objetos innecesarios de esta clase.
    private DatosSistema() { // Inicia un constructor privado para impedir crear objetos de esta clase.
    } // Finaliza el constructor privado.

    // METODO PARA AGREGAR UN SUPERHEROE.
    // Guarda el heroe en la lista correspondiente a su tipo.
    public static void agregarSuperheroe(Superheroe heroe) { // Inicia el metodo estatico que registra un superheroe.

        // Comprueba que el objeto sea valido.
        if (heroe == null) { // Comprueba si el objeto recibido no contiene ningun heroe.
            throw new IllegalArgumentException( // Prepara una excepcion para rechazar un objeto nulo.
                    "El superheroe no puede ser nulo."); // Define el mensaje de error cuando el superheroe es nulo.
        } // Finaliza la comprobacion de objeto nulo.

        // Evita registrar identificadores repetidos.
        if (buscarSuperheroe(heroe.getIdHeroe()) != null) { // Busca si ya existe un superheroe con el mismo identificador.
            throw new IllegalArgumentException( // Prepara una excepcion para impedir registrar un ID repetido.
                    "Ya existe un superheroe con ese identificador."); // Indica que el identificador ya se encuentra registrado.
        } // Finaliza la validacion de identificadores repetidos.

        // Identifica el tipo real del superheroe.
        if (heroe instanceof HeroeTecnologico) { // Comprueba si el objeto corresponde a un heroe tecnologico.

            heroesTecnologicos.add((HeroeTecnologico) heroe); // Convierte el objeto al tipo tecnologico y lo agrega a su lista.

        } else if (heroe instanceof HeroeMutante) { // Si no es tecnologico, comprueba si se trata de un mutante.

            heroesMutantes.add((HeroeMutante) heroe); // Convierte el objeto al tipo mutante y lo agrega a su lista.

        } else if (heroe instanceof HeroeMagico) { // Si no coincide antes, comprueba si es un heroe magico.

            heroesMagicos.add((HeroeMagico) heroe); // Convierte el objeto al tipo magico y lo agrega a su lista.

        } else { // Se ejecuta cuando el objeto no pertenece a ninguno de los tres tipos.

            throw new IllegalArgumentException( // Prepara la excepcion que rechaza un tipo de heroe desconocido.
                    "El tipo de superheroe no es valido."); // Explica que el tipo de superheroe recibido no es valido.
        } // Termina la seleccion y validacion del tipo de heroe.
    } // Finaliza el metodo que agrega un superheroe.
    
    
    // Metodo para actualizar un superheroe registrado.
    // Conserva su ID y sus integrantes en los equipos.
    public static void actualizarSuperheroe(Superheroe nuevo) { // Inicia el metodo que actualiza los datos de un superheroe existente.

        if (nuevo == null) { // Comprueba si el nuevo objeto no fue proporcionado.
            throw new IllegalArgumentException( // Prepara una excepcion si se intenta actualizar un objeto nulo.
                    "Los datos del superheroe no son validos."); // Indica que los datos recibidos para actualizar son invalidos.
        } // Termina la comprobacion del objeto nuevo.

        // Comprueba que sea uno de los tres tipos permitidos.
        if (!(nuevo instanceof HeroeTecnologico) // Comprueba que el nuevo heroe no sea tecnologico.
                && !(nuevo instanceof HeroeMutante) // Comprueba ademas que tampoco sea mutante.
                && !(nuevo instanceof HeroeMagico)) { // Comprueba finalmente que tampoco sea magico; si ninguno coincide, entra al bloque.

            throw new IllegalArgumentException( // Prepara una excepcion cuando el tipo no pertenece a los permitidos.
                    "El tipo de superheroe no es valido."); // Indica que el tipo recibido no es valido.
        } // Finaliza la validacion del tipo del nuevo superheroe.

        // Busca el registro que se va a actualizar.
        Superheroe anterior = buscarSuperheroe(nuevo.getIdHeroe()); // Busca el registro anterior mediante el ID del heroe actualizado.

        if (anterior == null) { // Comprueba si no existe un heroe previo con ese identificador.
            throw new IllegalArgumentException( // Prepara una excepcion porque no se encontro el registro original.
                    "No se encontro el superheroe."); // Indica que el superheroe solicitado no existe.
        } // Finaliza la comprobacion de existencia del registro.

        // Retira la version anterior de su lista.
        heroesTecnologicos.remove(anterior); // Quita el objeto anterior de la lista de heroes tecnologicos, si estaba alli.
        heroesMutantes.remove(anterior); // Quita el objeto anterior de la lista de mutantes, si estaba alli.
        heroesMagicos.remove(anterior); // Quita el objeto anterior de la lista de magicos, si estaba alli.

        // Guarda la version actualizada en su lista correspondiente.
        if (nuevo instanceof HeroeTecnologico) { // Comprueba si la nueva version pertenece a los tecnologicos.

            heroesTecnologicos.add((HeroeTecnologico) nuevo); // Agrega la nueva version a la lista de tecnologicos.

        } else if (nuevo instanceof HeroeMutante) { // Si no es tecnologico, comprueba si pertenece a los mutantes.

            heroesMutantes.add((HeroeMutante) nuevo); // Agrega la nueva version a la lista de mutantes.

        } else if (nuevo instanceof HeroeMagico) { // Si no coincide antes, comprueba si es un heroe magico.

            heroesMagicos.add((HeroeMagico) nuevo); // Agrega la nueva version a la lista de heroes magicos.
        } // Finaliza la seleccion de la lista donde se guarda el nuevo objeto.

        // Actualiza las referencias del heroe en los equipos.
        for (EquipoRescate equipo : equipos) { // Recorre uno por uno los equipos registrados en memoria.

            ArrayList<Superheroe> integrantes = // Declara una referencia a la lista de integrantes del equipo actual.
                    equipo.getListaSuperheroes(); // Obtiene la lista de superheroes que integra el equipo.

            for (int i = 0; i < integrantes.size(); i++) { // Recorre las posiciones de los integrantes mediante un indice.

                if (integrantes.get(i) == anterior) { // Comprueba si la posicion contiene exactamente el objeto anterior.
                    integrantes.set(i, nuevo); // Reemplaza el objeto viejo por su version actualizada dentro del equipo.
                } // Termina la comprobacion del integrante actual.
            } // Termina el recorrido de los integrantes del equipo.
        } // Termina el recorrido de todos los equipos.
    } // Finaliza el metodo que actualiza un superheroe.


    // METODO PARA OBTENER TODOS LOS SUPERHEROES.
    // Reune los tres tipos en una sola lista temporal.
    public static ArrayList<Superheroe> obtenerSuperheroes() { // Inicia el metodo que devuelve una lista con todos los superheroes.

        ArrayList<Superheroe> lista = new ArrayList<>(); // Crea una lista temporal vacia de objetos Superheroe.

        lista.addAll(heroesTecnologicos); // Agrega a la lista temporal todos los heroes tecnologicos.
        lista.addAll(heroesMutantes); // Agrega a la lista temporal todos los mutantes.
        lista.addAll(heroesMagicos); // Agrega a la lista temporal todos los magicos.

        return lista; // Devuelve la lista temporal con los tres tipos reunidos.
    } // Finaliza el metodo que obtiene todos los superheroes.

    // METODO PARA BUSCAR UN SUPERHEROE.
    // Localiza un heroe mediante su identificador.
    public static Superheroe buscarSuperheroe(String id) { // Inicia el metodo que busca un superheroe mediante su identificador.

        if (id == null) { // Comprueba si el identificador recibido es nulo.
            return null; // Devuelve null porque no se puede buscar con un ID nulo.
        } // Finaliza la comprobacion del identificador nulo.

        // Recorre todos los superheroes registrados.
        for (Superheroe heroe : obtenerSuperheroes()) { // Recorre cada superheroe de la lista general reunida.

            if (heroe.getIdHeroe().equalsIgnoreCase(id.trim())) { // Compara el ID del heroe con el buscado sin distinguir mayusculas y quitando espacios.
                return heroe; // Devuelve el objeto que corresponde al identificador encontrado.
            } // Finaliza la comparacion del identificador actual.
        } // Termina el recorrido de los superheroes.

        // Devuelve null si no encuentra el registro.
        return null; // Devuelve null cuando ningun superheroe tiene el ID buscado.
    } // Finaliza el metodo que busca superheroes.

    // METODO PARA ELIMINAR UN SUPERHEROE.
    // Lo retira de su lista y de los equipos existentes.
    public static void eliminarSuperheroe(Superheroe heroe) { // Inicia el metodo que elimina un superheroe recibido.

        heroesTecnologicos.remove(heroe); // Intenta retirar el heroe de la lista de tecnologicos.
        heroesMutantes.remove(heroe); // Intenta retirar el heroe de la lista de mutantes.
        heroesMagicos.remove(heroe); // Intenta retirar el heroe de la lista de magicos.

        // Elimina al heroe de los equipos donde participa.
        for (EquipoRescate equipo : equipos) { // Recorre los equipos para actualizar sus integrantes.

            equipo.getListaSuperheroes().remove(heroe); // Elimina al superheroe de la lista de integrantes del equipo actual.
        } // Termina el recorrido de los equipos.
    } // Finaliza el metodo que elimina superheroes.

    // METODOS PARA CONSULTAR LAS LISTAS POR TIPO.
    // Devuelven copias de las listas registradas.

    public static ArrayList<HeroeTecnologico> obtenerHeroesTecnologicos() { // Inicia el metodo que consulta solamente los heroes tecnologicos.
        return new ArrayList<>(heroesTecnologicos); // Devuelve una lista nueva que copia los heroes tecnologicos registrados.
    } // Finaliza la consulta de heroes tecnologicos.

    public static ArrayList<HeroeMutante> obtenerHeroesMutantes() { // Inicia el metodo que consulta solamente los heroes mutantes.
        return new ArrayList<>(heroesMutantes); // Devuelve una copia de la lista de heroes mutantes registrados.
    } // Finaliza la consulta de heroes mutantes.

    public static ArrayList<HeroeMagico> obtenerHeroesMagicos() { // Inicia el metodo que consulta solamente los heroes magicos.
        return new ArrayList<>(heroesMagicos); // Devuelve una copia de la lista de heroes magicos registrados.
    } // Finaliza la consulta de heroes magicos.

    // METODO PARA AGREGAR UN EQUIPO.
    public static void agregarEquipo(EquipoRescate equipo) { // Inicia el metodo que registra un equipo de rescate.

        // Comprueba que el equipo sea valido.
        if (equipo == null) { // Comprueba si el objeto equipo recibido es nulo.
            throw new IllegalArgumentException( // Prepara una excepcion cuando no se recibio un equipo valido.
                    "El equipo no puede ser nulo."); // Indica que no puede registrarse un equipo nulo.
        } // Finaliza la comprobacion del equipo nulo.

        // Evita registrar identificadores repetidos.
        if (buscarEquipo(equipo.getIdEquipo()) != null) { // Busca si ya existe un equipo con ese mismo ID.
            throw new IllegalArgumentException( // Prepara una excepcion para impedir un ID de equipo repetido.
                    "Ya existe un equipo con ese identificador."); // Indica que el identificador ya fue utilizado por otro equipo.
        } // Finaliza la validacion del identificador del equipo.

        equipos.add(equipo); // Agrega el equipo validado a la lista general de equipos.
    } // Finaliza el metodo que registra equipos.
    
   
    // Metodo para actualizar un equipo registrado.
    public static void actualizarEquipo(EquipoRescate actualizado) { // Inicia el metodo que actualiza un equipo registrado.

        if (actualizado == null) { // Comprueba si el equipo actualizado no fue proporcionado.
            throw new IllegalArgumentException( // Prepara una excepcion si los datos del equipo son nulos.
                    "Los datos del equipo no son validos."); // Indica que no se recibieron datos validos para actualizar.
        } // Finaliza la comprobacion del objeto actualizado.

        // Busca el equipo mediante su identificador.
        for (int i = 0; i < equipos.size(); i++) { // Recorre cada posicion de la lista de equipos mediante un indice.

            if (equipos.get(i).getIdEquipo().equals( // Obtiene el ID del equipo ubicado en la posicion actual.
                    actualizado.getIdEquipo())) { // Lo compara con el identificador del equipo actualizado.

                // Reemplaza el equipo anterior por el actualizado.
                equipos.set(i, actualizado); // Reemplaza en esa posicion el equipo anterior por el nuevo.
                return; // Finaliza el metodo inmediatamente cuando encuentra y actualiza el equipo.
            } // Finaliza la comprobacion del equipo actual.
        } // Termina el recorrido de todos los equipos.

        // Informa si no se encontro el equipo.
        throw new IllegalArgumentException( // Prepara una excepcion cuando no se encontro el equipo para actualizar.
                "No se encontro el equipo que desea actualizar."); // Muestra el mensaje que indica que el equipo buscado no existe.
    } // Finaliza el metodo que actualiza equipos.
 

    // METODO PARA CONSULTAR TODOS LOS EQUIPOS.
    public static ArrayList<EquipoRescate> obtenerEquipos() { // Inicia el metodo que permite consultar todos los equipos.

        return new ArrayList<>(equipos); // Devuelve una copia de la lista general de equipos registrados.
    } // Finaliza el metodo que consulta los equipos.

    // METODO PARA BUSCAR UN EQUIPO POR ID.
    public static EquipoRescate buscarEquipo(String id) { // Inicia el metodo que busca un equipo mediante su ID.

        if (id == null) { // Comprueba si el identificador recibido es nulo.
            return null; // Devuelve null porque no hay identificador valido para buscar.
        } // Termina la comprobacion del ID nulo.

        // Recorre todos los equipos registrados.
        for (EquipoRescate equipo : equipos) { // Recorre cada equipo registrado en el sistema.

            if (equipo.getIdEquipo().equalsIgnoreCase(id.trim())) { // Compara el ID del equipo con el valor recibido sin distinguir mayusculas.
                return equipo; // Devuelve el equipo que coincide con el identificador buscado.
            } // Termina la comprobacion del ID de este equipo.
        } // Termina el recorrido de los equipos registrados.

        // Devuelve null si no encuentra el equipo.
        return null; // Devuelve null si no se encontro ningun equipo con ese ID.
    } // Finaliza el metodo que busca un equipo.

    // METODO PARA ELIMINAR UN EQUIPO.
    // Los superheroes permanecen registrados en la academia.
    public static void eliminarEquipo(EquipoRescate equipo) { // Inicia el metodo que elimina un equipo de rescate.

        equipos.remove(equipo); // Quita el equipo indicado de la lista de equipos registrados.
    } // Finaliza el metodo que elimina equipos sin borrar sus superheroes.
    

    // Metodo para reemplazar los superheroes al cargar archivos.
    // Evita duplicados y mantiene las referencias de los equipos.
    public static void reemplazarSuperheroes( // Inicia la declaracion del metodo que reemplaza los superheroes existentes.
            ArrayList<Superheroe> nuevos) { // Recibe una lista con los nuevos superheroes recuperados de archivos.

        if (nuevos == null) { // Comprueba si no se recibio una lista de superheroes.
            throw new IllegalArgumentException( // Prepara una excepcion para una lista cargada nula.
                    "La lista cargada no es valida."); // Indica que la lista recuperada no es valida.
        } // Termina la comprobacion de la lista recibida.

        // Prepara las listas independientes.
        ArrayList<HeroeTecnologico> tecnologicos = // Declara una lista temporal para clasificar los heroes tecnologicos.
                new ArrayList<>(); // Crea la lista temporal vacia de tecnologicos.

        ArrayList<HeroeMutante> mutantes = // Declara una lista temporal para clasificar los heroes mutantes.
                new ArrayList<>(); // Crea la lista temporal vacia de mutantes.

        ArrayList<HeroeMagico> magicos = // Declara una lista temporal para clasificar los heroes magicos.
                new ArrayList<>(); // Crea la lista temporal vacia de magicos.

        // Relaciona cada identificador con su objeto.
        java.util.HashMap<String, Superheroe> porId = // Declara un mapa que relacionara cada identificador con un Superheroe.
                new java.util.HashMap<>(); // Crea el mapa vacio donde se guardaran las parejas de ID y objeto.

        // Valida todos los registros antes de reemplazarlos.
        for (Superheroe heroe : nuevos) { // Recorre uno por uno los superheroes recuperados de los archivos.

            if (heroe == null // Comprueba si el superheroe actual es nulo.
                    || porId.containsKey(heroe.getIdHeroe())) { // Tambien comprueba si ya se encontro un heroe con el mismo ID.

                throw new IllegalArgumentException( // Prepara una excepcion cuando aparece un registro nulo o repetido.
                        "El archivo contiene superheroes nulos " // Comienza el mensaje que explica el problema de los registros cargados.
                        + "o identificadores repetidos."); // Completa el mensaje que indica superheroes nulos o ID repetidos.
            } // Finaliza la comprobacion del registro actual.

            // Clasifica los superheroes segun su tipo.
            if (heroe instanceof HeroeTecnologico) { // Comprueba si el heroe recuperado es tecnologico.

                tecnologicos.add((HeroeTecnologico) heroe); // Convierte el objeto al tipo tecnologico y lo guarda en su lista temporal.

            } else if (heroe instanceof HeroeMutante) { // Si no es tecnologico, comprueba si es mutante.

                mutantes.add((HeroeMutante) heroe); // Convierte el objeto al tipo mutante y lo guarda en su lista temporal.

            } else if (heroe instanceof HeroeMagico) { // Si no corresponde a los anteriores, comprueba si es magico.

                magicos.add((HeroeMagico) heroe); // Convierte el objeto al tipo magico y lo guarda en su lista temporal.

            } else { // Entra en este bloque si el heroe no pertenece a los tres tipos aceptados.

                throw new IllegalArgumentException( // Prepara una excepcion para el tipo de heroe desconocido.
                        "Tipo de superheroe no reconocido."); // Indica que se encontro un tipo de heroe no reconocido.
            } // Finaliza la clasificacion del tipo de heroe recuperado.

            porId.put(heroe.getIdHeroe(), heroe); // Asocia el ID del heroe con su objeto dentro del mapa.
        } // Termina el recorrido de los superheroes recuperados.

        // Reemplaza los registros actuales.
        heroesTecnologicos.clear(); // Elimina los heroes tecnologicos que estaban en memoria.
        heroesTecnologicos.addAll(tecnologicos); // Agrega a su lista definitiva todos los tecnologicos recuperados.

        heroesMutantes.clear(); // Elimina los heroes mutantes que estaban en memoria.
        heroesMutantes.addAll(mutantes); // Agrega a su lista definitiva todos los mutantes recuperados.

        heroesMagicos.clear(); // Elimina los heroes magicos que estaban en memoria.
        heroesMagicos.addAll(magicos); // Agrega a su lista definitiva todos los magicos recuperados.

        // Actualiza los integrantes de los equipos existentes.
        for (EquipoRescate equipo : equipos) { // Recorre los equipos que permanecen registrados en memoria.

            ArrayList<Superheroe> integrantes = // Declara una nueva lista para reconstruir los integrantes del equipo.
                    new ArrayList<>(); // Crea la lista temporal vacia para almacenar los integrantes existentes.

            for (Superheroe anterior : // Comienza un recorrido por cada heroe que pertenecia al equipo.
                    equipo.getListaSuperheroes()) { // Obtiene la lista anterior de integrantes del equipo actual.

                Superheroe recuperado = // Declara una referencia al heroe correspondiente recuperado del archivo.
                        porId.get(anterior.getIdHeroe()); // Busca en el mapa el objeto recuperado que tiene el mismo ID anterior.

                if (recuperado != null) { // Comprueba si el superheroe se encontro entre los datos cargados.
                    integrantes.add(recuperado); // Agrega el objeto recuperado a la nueva lista de integrantes.
                } // Finaliza la comprobacion de existencia del heroe recuperado.
            } // Termina el recorrido de los integrantes que tenia el equipo.

            // Conserva los integrantes que existen en los archivos.
            equipo.setListaSuperheroes(integrantes); // Reemplaza los integrantes del equipo por los que siguen registrados.
        } // Termina el recorrido de todos los equipos existentes.
    }     // Finaliza el metodo que reemplaza los superheroes cargados.
    

    // Metodo para reemplazar los equipos cargados desde el archivo.
    public static void reemplazarEquipos( // Inicia la declaracion del metodo que reemplaza los equipos actuales.
            ArrayList<EquipoRescate> nuevos) { // Recibe la lista de equipos recuperados desde el archivo.

        // Comprueba que la lista recibida sea valida.
        if (nuevos == null) { // Comprueba que se haya recibido una lista de equipos.
            throw new IllegalArgumentException( // Prepara una excepcion si la lista recibida es nula.
                    "La lista de equipos no es valida."); // Indica que no es posible usar una lista de equipos nula.
        } // Finaliza la comprobacion de la lista recibida.

        // Comprueba que no haya equipos repetidos.
        java.util.HashSet<String> codigos = // Declara un conjunto para controlar los ID de equipos repetidos.
                new java.util.HashSet<>(); // Crea el conjunto vacio de identificadores utilizados.

        for (EquipoRescate equipo : nuevos) { // Recorre cada equipo de la lista recuperada.

            if (equipo == null // Comprueba si el equipo recuperado es nulo.
                    || !codigos.add(equipo.getIdEquipo())) { // Tambien comprueba si el identificador del equipo ya esta en el conjunto.

                throw new IllegalArgumentException( // Prepara una excepcion por equipos nulos o identificadores repetidos.
                        "Existen equipos invalidos o repetidos."); // Indica que la lista recuperada contiene equipos invalidos o repetidos.
            } // Finaliza la validacion del equipo actual.
        } // Termina el recorrido de todos los equipos recuperados.

        // Elimina los registros actuales.
        equipos.clear(); // Elimina de memoria los equipos que habia antes de la carga.

        // Incorpora los equipos recuperados del archivo.
        equipos.addAll(nuevos); // Agrega a memoria todos los equipos validos recuperados del archivo.
    } // Finaliza el metodo que reemplaza los equipos registrados.
    
    
} // Finaliza la clase DatosSistema.


