
package logica;

// Importamos ArrayList para almacenar los superheroes del equipo.
import java.util.ArrayList;

// Clase que representa un equipo de rescate.
public class EquipoRescate {

    // Contador para generar identificadores consecutivos.
    private static int contador = 1;

    // Atributos del equipo de rescate.
    private final String idEquipo;
    private String nombreEquipo;
    private String tipoEmergencia;
    private ArrayList<Superheroe> listaSuperheroes;
    private String nivelAmenaza;
    private String ciudadAsignada;
    private boolean usoTecnologiaEspecial;

    // Constructor vacio.
    // Genera automaticamente el ID y crea la lista de integrantes.
    public EquipoRescate() {

        // Genera codigos como EQU-01, EQU-02 y EQU-03.
        idEquipo = String.format("EQU-%02d", contador);
        contador++;

        // Crea la lista vacia de superheroes.
        listaSuperheroes = new ArrayList<>();
    }

    // Constructor completo para registrar un equipo nuevo.
    public EquipoRescate(String nombreEquipo,
            String tipoEmergencia,
            ArrayList<Superheroe> listaSuperheroes,
            String nivelAmenaza,
            String ciudadAsignada,
            boolean usoTecnologiaEspecial) {

        // Genera primero el identificador automatico.
        this();

        // Asigna los datos del equipo.
        setNombreEquipo(nombreEquipo);
        setTipoEmergencia(tipoEmergencia);
        setListaSuperheroes(listaSuperheroes);
        setNivelAmenaza(nivelAmenaza);
        setCiudadAsignada(ciudadAsignada);
        setUsoTecnologiaEspecial(usoTecnologiaEspecial);
    }

    // Constructor para recuperar equipos desde archivos.
    // Conserva el identificador original.
    public EquipoRescate(String idEquipo,
            String nombreEquipo,
            String tipoEmergencia,
            ArrayList<Superheroe> listaSuperheroes,
            String nivelAmenaza,
            String ciudadAsignada,
            boolean usoTecnologiaEspecial) {

        // Valida el formato del identificador.
        if (idEquipo == null || !idEquipo.matches("EQU-\\d{2,}")) {
            throw new IllegalArgumentException(
                    "El identificador del equipo no es valido.");
        }

        // Recupera el identificador original.
        this.idEquipo = idEquipo;

        // Actualiza el contador para evitar repetir identificadores.
        int numero = Integer.parseInt(idEquipo.substring(4));

        if (numero >= contador) {
            contador = numero + 1;
        }

        // Recupera los datos del equipo.
        setNombreEquipo(nombreEquipo);
        setTipoEmergencia(tipoEmergencia);
        setListaSuperheroes(listaSuperheroes);
        setNivelAmenaza(nivelAmenaza);
        setCiudadAsignada(ciudadAsignada);
        setUsoTecnologiaEspecial(usoTecnologiaEspecial);
    }

    // METODOS GETTERS.
    // Permiten consultar los atributos del equipo.

    public String getIdEquipo() {
        return idEquipo;
    }

    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public String getTipoEmergencia() {
        return tipoEmergencia;
    }

    public ArrayList<Superheroe> getListaSuperheroes() {
        return listaSuperheroes;
    }

    public String getNivelAmenaza() {
        return nivelAmenaza;
    }

    public String getCiudadAsignada() {
        return ciudadAsignada;
    }

    public boolean isUsoTecnologiaEspecial() {
        return usoTecnologiaEspecial;
    }

    // METODOS SETTERS.
    // Permiten actualizar y validar los atributos del equipo.

    public void setNombreEquipo(String nombreEquipo) {

        // Comprueba que el nombre tenga al menos tres caracteres.
        if (nombreEquipo == null
                || nombreEquipo.trim().length() < 3) {

            throw new IllegalArgumentException(
                    "El nombre del equipo debe tener al menos 3 caracteres.");
        }

        this.nombreEquipo = nombreEquipo.trim();
    }

    public void setTipoEmergencia(String tipoEmergencia) {

        // Comprueba que se haya seleccionado una emergencia.
        if (tipoEmergencia == null) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un tipo de emergencia.");
        }

        String tipo = tipoEmergencia.trim();

        // Permite solamente las emergencias del proyecto.
        if (tipo.equalsIgnoreCase("Desastres naturales")) {

            this.tipoEmergencia = "Desastres naturales";

        } else if (tipo.equalsIgnoreCase("Invasión alienígena")) {

            this.tipoEmergencia = "Invasión alienígena";

        } else if (tipo.equalsIgnoreCase("Amenaza nuclear")) {

            this.tipoEmergencia = "Amenaza nuclear";

        } else if (tipo.equalsIgnoreCase("Villano de alto riesgo")) {

            this.tipoEmergencia = "Villano de alto riesgo";

        } else {

            throw new IllegalArgumentException(
                    "El tipo de emergencia no es valido.");
        }
    }

    public void setListaSuperheroes(ArrayList<Superheroe> listaSuperheroes) {

        // Comprueba que la lista recibida no sea nula.
        if (listaSuperheroes == null) {
            throw new IllegalArgumentException(
                    "La lista de superheroes no puede ser nula.");
        }

        // Crea una copia para evitar integrantes repetidos.
        ArrayList<Superheroe> copia = new ArrayList<>();

        for (Superheroe heroe : listaSuperheroes) {

            if (heroe == null || copia.contains(heroe)) {
                throw new IllegalArgumentException(
                        "La lista contiene integrantes invalidos o repetidos.");
            }

            copia.add(heroe);
        }

        // Guarda la lista validada.
        this.listaSuperheroes = copia;
    }

    public void setNivelAmenaza(String nivelAmenaza) {

        // Comprueba que se haya seleccionado un nivel.
        if (nivelAmenaza == null) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un nivel de amenaza.");
        }

        String nivel = nivelAmenaza.trim();

        // Permite solamente los tres niveles establecidos.
        if (nivel.equalsIgnoreCase("Baja")) {

            this.nivelAmenaza = "Baja";

        } else if (nivel.equalsIgnoreCase("Media")) {

            this.nivelAmenaza = "Media";

        } else if (nivel.equalsIgnoreCase("Alta")) {

            this.nivelAmenaza = "Alta";

        } else {

            throw new IllegalArgumentException(
                    "El nivel de amenaza no es valido.");
        }
    }

    public void setCiudadAsignada(String ciudadAsignada) {

        // Comprueba que la ciudad tenga al menos tres caracteres.
        if (ciudadAsignada == null
                || ciudadAsignada.trim().length() < 3) {

            throw new IllegalArgumentException(
                    "La ciudad debe tener al menos 3 caracteres.");
        }

        this.ciudadAsignada = ciudadAsignada.trim();
    }

    public void setUsoTecnologiaEspecial(boolean usoTecnologiaEspecial) {

        // Guarda si el equipo utiliza tecnologia especial.
        this.usoTecnologiaEspecial = usoTecnologiaEspecial;
    }

    // METODO PARA CALCULAR EL COSTO DEL RESCATE.
    // Suma salarios, bonificaciones y recargos del equipo.
    public double CalcularCostoRescate() {

        // Variable para acumular el costo operativo.
        double costoTotal = 0;

        // Recorre los superheroes del equipo.
        for (Superheroe heroe : listaSuperheroes) {

            // Suma el salario mensual de cada integrante.
            costoTotal += heroe.getSalarioMensual();

            // Suma la bonificacion segun el tipo de heroe.
            costoTotal += heroe.calcularBonificacion();
        }

        // Agrega el recargo segun el nivel de amenaza.
        if ("Baja".equalsIgnoreCase(nivelAmenaza)) {

            costoTotal += 5000;

        } else if ("Media".equalsIgnoreCase(nivelAmenaza)) {

            costoTotal += 15000;

        } else if ("Alta".equalsIgnoreCase(nivelAmenaza)) {

            costoTotal += 30000;
        }

        // Agrega el recargo cuando utiliza tecnologia especial.
        if (usoTecnologiaEspecial) {

            costoTotal += 10000;
        }

        // Agrega el recargo logistico cuando hay mas de 5 heroes.
        if (listaSuperheroes.size() > 5) {

            costoTotal += 8000;
        }

        // Devuelve el costo total calculado.
        return costoTotal;
    }

    // Metodo para mostrar la informacion del equipo.
    @Override
    public String toString() {

        return "ID: " + idEquipo
                + "\nNombre del equipo: " + nombreEquipo
                + "\nTipo de emergencia: " + tipoEmergencia
                + "\nNivel de amenaza: " + nivelAmenaza
                + "\nCiudad asignada: " + ciudadAsignada
                + "\nTecnologia especial: "
                + (usoTecnologiaEspecial ? "Si" : "No")
                + "\nCantidad de superheroes: "
                + listaSuperheroes.size()
                + "\nCosto operativo: $"
                + String.format("%,.2f", CalcularCostoRescate());
    }
}
