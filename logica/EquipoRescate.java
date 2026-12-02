
package logica; // Indica que esta clase pertenece al paquete logica del proyecto.

// Importamos ArrayList para almacenar los superheroes del equipo.
import java.util.ArrayList; // Importa ArrayList para crear y manejar listas de superheroes.

// Clase que representa un equipo de rescate.
public class EquipoRescate { // Inicia la clase que representa un equipo de rescate.

    // Contador para generar identificadores consecutivos.
    private static int contador = 1; // Lleva la numeracion para generar nuevos ID consecutivos, empezando en uno.

    // Atributos del equipo de rescate.
    private final String idEquipo; // Guarda el codigo unico del equipo e impide reasignarlo despues de crearlo.
    private String nombreEquipo; // Guarda el nombre con el que se identifica el equipo de rescate.
    private String tipoEmergencia; // Guarda el tipo de emergencia que atendera el equipo.
    private ArrayList<Superheroe> listaSuperheroes; // Mantiene la lista de objetos Superheroe que forman el equipo.
    private String nivelAmenaza; // Almacena si la amenaza del rescate es Baja, Media o Alta.
    private String ciudadAsignada; // Almacena el nombre de la ciudad asignada al equipo.
    private boolean usoTecnologiaEspecial; // Indica con true o false si se utiliza tecnologia especial.

    // Constructor vacio.
    // Genera automaticamente el ID y crea la lista de integrantes.
    public EquipoRescate() { // Inicia el constructor sin parametros para preparar un equipo nuevo.

        // Genera codigos como EQU-01, EQU-02 y EQU-03.
        idEquipo = String.format("EQU-%02d", contador); // Genera el codigo EQU- seguido de un numero de al menos dos digitos.
        contador++; // Aumenta el contador para que el proximo equipo tenga otro ID.

        // Crea la lista vacia de superheroes.
        listaSuperheroes = new ArrayList<>(); // Crea una lista vacia para almacenar los integrantes del nuevo equipo.
    } // Termina el constructor sin parametros.

    // Constructor completo para registrar un equipo nuevo.
    public EquipoRescate(String nombreEquipo, // Inicia el constructor y recibe el nombre del equipo.
            String tipoEmergencia, // Recibe el tipo de emergencia del equipo.
            ArrayList<Superheroe> listaSuperheroes, // Recibe la lista de superheroes que integraran el equipo.
            String nivelAmenaza, // Recibe el nivel de amenaza de la emergencia.
            String ciudadAsignada, // Recibe la ciudad donde se asigna el equipo.
            boolean usoTecnologiaEspecial) { // Recibe si se utilizara tecnologia especial y abre el constructor.

        // Genera primero el identificador automatico.
        this(); // Llama al constructor vacio para generar el ID y crear la lista inicial.

        // Asigna los datos del equipo.
        setNombreEquipo(nombreEquipo); // Envia el nombre recibido al setter para validarlo y guardarlo.
        setTipoEmergencia(tipoEmergencia); // Envia el tipo de emergencia al setter correspondiente.
        setListaSuperheroes(listaSuperheroes); // Valida y copia la lista de integrantes mediante su setter.
        setNivelAmenaza(nivelAmenaza); // Valida y guarda el nivel de amenaza recibido.
        setCiudadAsignada(ciudadAsignada); // Valida y guarda el nombre de la ciudad asignada.
        setUsoTecnologiaEspecial(usoTecnologiaEspecial); // Guarda si el equipo utilizara tecnologia especial.
    } // Finaliza el constructor completo de equipos nuevos.

    // Constructor para recuperar equipos desde archivos.
    // Conserva el identificador original.
    public EquipoRescate(String idEquipo, // Inicia el constructor de carga y recibe el ID original del equipo.
            String nombreEquipo, // Recibe el nombre del equipo recuperado del archivo.
            String tipoEmergencia, // Recibe el tipo de emergencia recuperado del archivo.
            ArrayList<Superheroe> listaSuperheroes, // Recibe la lista de integrantes recuperada del archivo.
            String nivelAmenaza, // Recibe el nivel de amenaza guardado previamente.
            String ciudadAsignada, // Recibe la ciudad que estaba asignada al equipo.
            boolean usoTecnologiaEspecial) { // Recibe el valor de tecnologia especial y abre el constructor.

        // Valida el formato del identificador.
        if (idEquipo == null || !idEquipo.matches("EQU-\\d{2,}")) { // Comprueba que el ID no sea nulo y tenga EQU- con al menos dos digitos.
            throw new IllegalArgumentException( // Prepara una excepcion si el identificador no cumple el formato esperado.
                    "El identificador del equipo no es valido."); // Indica mediante un mensaje que el identificador del equipo es invalido.
        } // Finaliza la validacion del identificador original.

        // Recupera el identificador original.
        this.idEquipo = idEquipo; // Conserva en el objeto el identificador con el que se guardo el equipo.

        // Actualiza el contador para evitar repetir identificadores.
        int numero = Integer.parseInt(idEquipo.substring(4)); // Extrae la parte numerica del ID y la convierte a un numero entero.

        if (numero >= contador) { // Comprueba si ese numero alcanza o supera el contador actual.
            contador = numero + 1; // Actualiza el contador para que el siguiente ID no repita el recuperado.
        } // Finaliza la comprobacion y actualizacion del contador.

        // Recupera los datos del equipo.
        setNombreEquipo(nombreEquipo); // Valida y guarda el nombre del equipo que se recupero.
        setTipoEmergencia(tipoEmergencia); // Valida y guarda el tipo de emergencia recuperado.
        setListaSuperheroes(listaSuperheroes); // Valida y copia la lista de superheroes recuperada.
        setNivelAmenaza(nivelAmenaza); // Valida y guarda el nivel de amenaza recuperado.
        setCiudadAsignada(ciudadAsignada); // Valida y guarda la ciudad asignada recuperada.
        setUsoTecnologiaEspecial(usoTecnologiaEspecial); // Guarda si el equipo utilizaba tecnologia especial.
    } // Finaliza el constructor que recupera equipos con su ID original.

    // METODOS GETTERS.
    // Permiten consultar los atributos del equipo.

    public String getIdEquipo() { // Inicia el metodo publico que permite consultar el ID del equipo.
        return idEquipo; // Devuelve el identificador unico guardado en este objeto.
    } // Termina el metodo que consulta el ID.

    public String getNombreEquipo() { // Inicia el metodo que permite consultar el nombre del equipo.
        return nombreEquipo; // Devuelve el nombre que tiene almacenado el equipo.
    } // Termina el metodo que consulta el nombre.

    public String getTipoEmergencia() { // Inicia el metodo que permite consultar el tipo de emergencia.
        return tipoEmergencia; // Devuelve el tipo de emergencia almacenado.
    } // Termina el metodo que consulta la emergencia.

    public ArrayList<Superheroe> getListaSuperheroes() { // Inicia el metodo que permite consultar la lista de superheroes.
        return listaSuperheroes; // Devuelve la lista actual de integrantes del equipo.
    } // Termina el metodo que consulta los integrantes.

    public String getNivelAmenaza() { // Inicia el metodo que consulta el nivel de amenaza.
        return nivelAmenaza; // Devuelve el nivel de amenaza guardado.
    } // Termina el metodo que consulta el nivel de amenaza.

    public String getCiudadAsignada() { // Inicia el metodo que permite consultar la ciudad asignada.
        return ciudadAsignada; // Devuelve el nombre de la ciudad guardada.
    } // Termina el metodo que consulta la ciudad.

    public boolean isUsoTecnologiaEspecial() { // Inicia el metodo que consulta el uso de tecnologia especial.
        return usoTecnologiaEspecial; // Devuelve true si usa tecnologia especial y false si no la usa.
    } // Termina el metodo que consulta la tecnologia especial.

    // METODOS SETTERS.
    // Permiten actualizar y validar los atributos del equipo.

    public void setNombreEquipo(String nombreEquipo) { // Inicia el metodo que recibe un nombre de equipo para validarlo.

        // Comprueba que el nombre tenga al menos tres caracteres.
        if (nombreEquipo == null // Comprueba si el nombre recibido es nulo.
                || nombreEquipo.trim().length() < 3) { // Comprueba tambien si el nombre tiene menos de tres caracteres sin espacios externos.

            throw new IllegalArgumentException( // Prepara una excepcion cuando el nombre no cumple la longitud minima.
                    "El nombre del equipo debe tener al menos 3 caracteres."); // Explica que el nombre debe tener al menos tres caracteres.
        } // Termina la comprobacion del nombre del equipo.

        this.nombreEquipo = nombreEquipo.trim(); // Elimina espacios al principio y al final y guarda el nombre validado.
    } // Termina el metodo que actualiza el nombre.

    public void setTipoEmergencia(String tipoEmergencia) { // Inicia el metodo para validar y cambiar el tipo de emergencia.

        // Comprueba que se haya seleccionado una emergencia.
        if (tipoEmergencia == null) { // Comprueba si no se recibio un tipo de emergencia.
            throw new IllegalArgumentException( // Prepara una excepcion cuando falta seleccionar una emergencia.
                    "Debe seleccionar un tipo de emergencia."); // Indica que debe seleccionarse un tipo de emergencia.
        } // Termina la comprobacion de un valor nulo.

        String tipo = tipoEmergencia.trim(); // Quita los espacios al principio y al final de la emergencia recibida.

        // Permite solamente las emergencias del proyecto.
        if (tipo.equalsIgnoreCase("Desastres naturales")) { // Comprueba si la emergencia es Desastres naturales sin distinguir mayusculas.

            this.tipoEmergencia = "Desastres naturales"; // Guarda Desastres naturales como tipo de emergencia.

        } else if (tipo.equalsIgnoreCase("Invasión alienígena")) { // Si no era la anterior, comprueba si es Invasion alienigena.

            this.tipoEmergencia = "Invasión alienígena"; // Guarda Invasion alienigena como tipo de emergencia.

        } else if (tipo.equalsIgnoreCase("Amenaza nuclear")) { // Si no coincidio antes, comprueba si es Amenaza nuclear.

            this.tipoEmergencia = "Amenaza nuclear"; // Guarda Amenaza nuclear como tipo de emergencia.

        } else if (tipo.equalsIgnoreCase("Villano de alto riesgo")) { // Comprueba si la emergencia corresponde a Villano de alto riesgo.

            this.tipoEmergencia = "Villano de alto riesgo"; // Guarda Villano de alto riesgo como tipo de emergencia.

        } else { // Se ejecuta cuando ninguna de las cuatro emergencias coincide.

            throw new IllegalArgumentException( // Prepara una excepcion para rechazar una emergencia no permitida.
                    "El tipo de emergencia no es valido."); // Indica que el tipo de emergencia recibido no es valido.
        } // Finaliza las condiciones que validan los tipos de emergencia.
    } // Termina el metodo que actualiza el tipo de emergencia.

    public void setListaSuperheroes(ArrayList<Superheroe> listaSuperheroes) { // Inicia el metodo que recibe la lista de integrantes del equipo.

        // Comprueba que la lista recibida no sea nula.
        if (listaSuperheroes == null) { // Comprueba si la lista recibida es nula.
            throw new IllegalArgumentException( // Prepara una excepcion porque no se puede usar una lista nula.
                    "La lista de superheroes no puede ser nula."); // Indica que debe enviarse una lista valida de superheroes.
        } // Termina la validacion inicial de la lista.

        // Crea una copia para evitar integrantes repetidos.
        ArrayList<Superheroe> copia = new ArrayList<>(); // Crea una lista nueva para copiar los integrantes una vez validados.

        for (Superheroe heroe : listaSuperheroes) { // Recorre uno por uno los superheroes de la lista recibida.

            if (heroe == null || copia.contains(heroe)) { // Comprueba si el integrante es nulo o si ya esta en la copia.
                throw new IllegalArgumentException( // Prepara una excepcion si encuentra un integrante invalido o repetido.
                        "La lista contiene integrantes invalidos o repetidos."); // Indica que hay un integrante nulo o duplicado en la lista.
            } // Termina la comprobacion del integrante actual.

            copia.add(heroe); // Agrega el superheroe valido a la lista que se esta construyendo.
        } // Termina el recorrido de todos los superheroes recibidos.

        // Guarda la lista validada.
        this.listaSuperheroes = copia; // Guarda la copia de integrantes que ya paso las validaciones.
    } // Termina el metodo que cambia la lista de superheroes.

    public void setNivelAmenaza(String nivelAmenaza) { // Inicia el metodo que recibe y valida el nivel de amenaza.

        // Comprueba que se haya seleccionado un nivel.
        if (nivelAmenaza == null) { // Comprueba si no se recibio ningun nivel de amenaza.
            throw new IllegalArgumentException( // Prepara una excepcion cuando falta seleccionar el nivel.
                    "Debe seleccionar un nivel de amenaza."); // Indica que el usuario debe escoger un nivel de amenaza.
        } // Termina la comprobacion del valor nulo.

        String nivel = nivelAmenaza.trim(); // Elimina espacios al inicio y al final del nivel recibido.

        // Permite solamente los tres niveles establecidos.
        if (nivel.equalsIgnoreCase("Baja")) { // Comprueba si el nivel recibido es Baja sin distinguir mayusculas.

            this.nivelAmenaza = "Baja"; // Guarda Baja como nivel de amenaza del equipo.

        } else if (nivel.equalsIgnoreCase("Media")) { // Si no era Baja, comprueba si el nivel es Media.

            this.nivelAmenaza = "Media"; // Guarda Media como nivel de amenaza del equipo.

        } else if (nivel.equalsIgnoreCase("Alta")) { // Si no era Baja ni Media, comprueba si es Alta.

            this.nivelAmenaza = "Alta"; // Guarda Alta como nivel de amenaza del equipo.

        } else { // Se ejecuta cuando no coincide ninguno de los niveles permitidos.

            throw new IllegalArgumentException( // Prepara una excepcion para rechazar el nivel incorrecto.
                    "El nivel de amenaza no es valido."); // Indica que el nivel de amenaza seleccionado no es valido.
        } // Termina la comprobacion de los tres niveles posibles.
    } // Termina el metodo que establece el nivel de amenaza.

    public void setCiudadAsignada(String ciudadAsignada) { // Inicia el metodo que recibe y valida el nombre de una ciudad.

        // Comprueba que la ciudad tenga al menos tres caracteres.
        if (ciudadAsignada == null // Comprueba si el nombre de la ciudad es nulo.
                || ciudadAsignada.trim().length() < 3) { // Comprueba tambien si tiene menos de tres caracteres sin espacios externos.

            throw new IllegalArgumentException( // Prepara una excepcion si la ciudad es nula o demasiado corta.
                    "La ciudad debe tener al menos 3 caracteres."); // Indica que la ciudad debe tener al menos tres caracteres.
        } // Termina la validacion de la ciudad.

        this.ciudadAsignada = ciudadAsignada.trim(); // Elimina espacios externos y guarda el nombre de la ciudad.
    } // Termina el metodo que cambia la ciudad asignada.

    public void setUsoTecnologiaEspecial(boolean usoTecnologiaEspecial) { // Inicia el metodo que recibe si el equipo utiliza tecnologia especial.

        // Guarda si el equipo utiliza tecnologia especial.
        this.usoTecnologiaEspecial = usoTecnologiaEspecial; // Guarda true o false segun el valor recibido.
    } // Termina el metodo que establece la tecnologia especial.

    // METODO PARA CALCULAR EL COSTO DEL RESCATE.
    // Suma salarios, bonificaciones y recargos del equipo.
    public double CalcularCostoRescate() { // Inicia el metodo que calcula el costo operativo del equipo.

        // Variable para acumular el costo operativo.
        double costoTotal = 0; // Crea el acumulador del costo total y lo inicia en cero.

        // Recorre los superheroes del equipo.
        for (Superheroe heroe : listaSuperheroes) { // Recorre uno por uno los superheroes que integran el equipo.

            // Suma el salario mensual de cada integrante.
            costoTotal += heroe.getSalarioMensual(); // Suma el salario mensual del integrante al costo acumulado.

            // Suma la bonificacion segun el tipo de heroe.
            costoTotal += heroe.calcularBonificacion(); // Agrega la bonificacion del integrante calculada segun su tipo de heroe.
        } // Termina el recorrido de los integrantes del equipo.

        // Agrega el recargo segun el nivel de amenaza.
        if ("Baja".equalsIgnoreCase(nivelAmenaza)) { // Comprueba si el nivel de amenaza corresponde a Baja.

            costoTotal += 5000; // Suma 5000 al costo cuando la amenaza es Baja.

        } else if ("Media".equalsIgnoreCase(nivelAmenaza)) { // Si no era Baja, comprueba si la amenaza es Media.

            costoTotal += 15000; // Suma 15000 al costo cuando la amenaza es Media.

        } else if ("Alta".equalsIgnoreCase(nivelAmenaza)) { // Si no era Baja ni Media, comprueba si el nivel es Alta.

            costoTotal += 30000; // Suma 30000 al costo cuando la amenaza es Alta.
        } // Termina el bloque que agrega el costo por nivel de amenaza.

        // Agrega el recargo cuando utiliza tecnologia especial.
        if (usoTecnologiaEspecial) { // Comprueba si el equipo utiliza tecnologia especial.

            costoTotal += 10000; // Agrega 10000 al costo por usar tecnologia especial.
        } // Termina la comprobacion de tecnologia especial.

        // Agrega el recargo logistico cuando hay mas de 5 heroes.
        if (listaSuperheroes.size() > 5) { // Comprueba si el equipo tiene mas de cinco superheroes.

            costoTotal += 8000; // Agrega 8000 al costo como recargo logistico por mas de cinco integrantes.
        } // Termina la comprobacion de la cantidad de integrantes.

        // Devuelve el costo total calculado.
        return costoTotal; // Devuelve el costo operativo total que se calculo.
    } // Termina el metodo de calculo del costo del rescate.

    // Metodo para mostrar la informacion del equipo.
    @Override // Indica que este metodo reemplaza el toString heredado de Object.
    public String toString() { // Inicia el metodo que convierte los datos del equipo en un texto.

        return "ID: " + idEquipo // Comienza el texto mostrando el identificador del equipo.
                + "\nNombre del equipo: " + nombreEquipo // Agrega un salto de linea y el nombre del equipo.
                + "\nTipo de emergencia: " + tipoEmergencia // Agrega un salto de linea y el tipo de emergencia.
                + "\nNivel de amenaza: " + nivelAmenaza // Agrega un salto de linea y el nivel de amenaza.
                + "\nCiudad asignada: " + ciudadAsignada // Agrega un salto de linea y el nombre de la ciudad asignada.
                + "\nTecnologia especial: " // Agrega una nueva linea con el titulo de tecnologia especial.
                + "(usoTecnologiaEspecial ? "Si" : "No") // Escribe Si cuando el valor es true, o No cuando es false.
                + "\nCantidad de superheroes: " // Agrega el titulo que identifica la cantidad de superheroes.
                + listaSuperheroes.size() // Agrega el numero de integrantes presentes en la lista.
                + "\nCosto operativo: $" // Agrega el titulo del costo operativo y el simbolo de dinero.
                + String.format("%,.2f", CalcularCostoRescate()); // Calcula el costo y lo agrega al texto con dos decimales.
    } // Termina el metodo que muestra los datos del equipo como texto.
} // Termina la clase EquipoRescate.
