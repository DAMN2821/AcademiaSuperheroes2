
package logica;

// Importamos ArrayList para almacenar los objetos.
import java.util.ArrayList;

// Clase que administra las listas generales del sistema.
// Permite compartir los registros entre las ventanas.
public class DatosSistema {

    // Listas independientes para cada tipo de superheroe.
    private static final ArrayList<HeroeTecnologico> heroesTecnologicos
            = new ArrayList<>();

    private static final ArrayList<HeroeMutante> heroesMutantes
            = new ArrayList<>();

    private static final ArrayList<HeroeMagico> heroesMagicos
            = new ArrayList<>();

    // Lista general de equipos de rescate.
    private static final ArrayList<EquipoRescate> equipos
            = new ArrayList<>();

    // Constructor privado, evita crear objetos innecesarios de esta clase.
    private DatosSistema() {
    }

    // METODO PARA AGREGAR UN SUPERHEROE.
    // Guarda el heroe en la lista correspondiente a su tipo.
    public static void agregarSuperheroe(Superheroe heroe) {

        // Comprueba que el objeto sea valido.
        if (heroe == null) {
            throw new IllegalArgumentException(
                    "El superheroe no puede ser nulo.");
        }

        // Evita registrar identificadores repetidos.
        if (buscarSuperheroe(heroe.getIdHeroe()) != null) {
            throw new IllegalArgumentException(
                    "Ya existe un superheroe con ese identificador.");
        }

        // Identifica el tipo real del superheroe.
        if (heroe instanceof HeroeTecnologico) {

            heroesTecnologicos.add((HeroeTecnologico) heroe);

        } else if (heroe instanceof HeroeMutante) {

            heroesMutantes.add((HeroeMutante) heroe);

        } else if (heroe instanceof HeroeMagico) {

            heroesMagicos.add((HeroeMagico) heroe);

        } else {

            throw new IllegalArgumentException(
                    "El tipo de superheroe no es valido.");
        }
    }
    
    
    // Metodo para actualizar un superheroe registrado.
    // Conserva su ID y sus integrantes en los equipos.
    public static void actualizarSuperheroe(Superheroe nuevo) {

        if (nuevo == null) {
            throw new IllegalArgumentException(
                    "Los datos del superheroe no son validos.");
        }

        // Comprueba que sea uno de los tres tipos permitidos.
        if (!(nuevo instanceof HeroeTecnologico)
                && !(nuevo instanceof HeroeMutante)
                && !(nuevo instanceof HeroeMagico)) {

            throw new IllegalArgumentException(
                    "El tipo de superheroe no es valido.");
        }

        // Busca el registro que se va a actualizar.
        Superheroe anterior = buscarSuperheroe(nuevo.getIdHeroe());

        if (anterior == null) {
            throw new IllegalArgumentException(
                    "No se encontro el superheroe.");
        }

        // Retira la version anterior de su lista.
        heroesTecnologicos.remove(anterior);
        heroesMutantes.remove(anterior);
        heroesMagicos.remove(anterior);

        // Guarda la version actualizada en su lista correspondiente.
        if (nuevo instanceof HeroeTecnologico) {

            heroesTecnologicos.add((HeroeTecnologico) nuevo);

        } else if (nuevo instanceof HeroeMutante) {

            heroesMutantes.add((HeroeMutante) nuevo);

        } else if (nuevo instanceof HeroeMagico) {

            heroesMagicos.add((HeroeMagico) nuevo);
        }

        // Actualiza las referencias del heroe en los equipos.
        for (EquipoRescate equipo : equipos) {

            ArrayList<Superheroe> integrantes =
                    equipo.getListaSuperheroes();

            for (int i = 0; i < integrantes.size(); i++) {

                if (integrantes.get(i) == anterior) {
                    integrantes.set(i, nuevo);
                }
            }
        }
    }


    // METODO PARA OBTENER TODOS LOS SUPERHEROES.
    // Reune los tres tipos en una sola lista temporal.
    public static ArrayList<Superheroe> obtenerSuperheroes() {

        ArrayList<Superheroe> lista = new ArrayList<>();

        lista.addAll(heroesTecnologicos);
        lista.addAll(heroesMutantes);
        lista.addAll(heroesMagicos);

        return lista;
    }

    // METODO PARA BUSCAR UN SUPERHEROE.
    // Localiza un heroe mediante su identificador.
    public static Superheroe buscarSuperheroe(String id) {

        if (id == null) {
            return null;
        }

        // Recorre todos los superheroes registrados.
        for (Superheroe heroe : obtenerSuperheroes()) {

            if (heroe.getIdHeroe().equalsIgnoreCase(id.trim())) {
                return heroe;
            }
        }

        // Devuelve null si no encuentra el registro.
        return null;
    }

    // METODO PARA ELIMINAR UN SUPERHEROE.
    // Lo retira de su lista y de los equipos existentes.
    public static void eliminarSuperheroe(Superheroe heroe) {

        heroesTecnologicos.remove(heroe);
        heroesMutantes.remove(heroe);
        heroesMagicos.remove(heroe);

        // Elimina al heroe de los equipos donde participa.
        for (EquipoRescate equipo : equipos) {

            equipo.getListaSuperheroes().remove(heroe);
        }
    }

    // METODOS PARA CONSULTAR LAS LISTAS POR TIPO.
    // Devuelven copias de las listas registradas.

    public static ArrayList<HeroeTecnologico> obtenerHeroesTecnologicos() {
        return new ArrayList<>(heroesTecnologicos);
    }

    public static ArrayList<HeroeMutante> obtenerHeroesMutantes() {
        return new ArrayList<>(heroesMutantes);
    }

    public static ArrayList<HeroeMagico> obtenerHeroesMagicos() {
        return new ArrayList<>(heroesMagicos);
    }

    // METODO PARA AGREGAR UN EQUIPO.
    public static void agregarEquipo(EquipoRescate equipo) {

        // Comprueba que el equipo sea valido.
        if (equipo == null) {
            throw new IllegalArgumentException(
                    "El equipo no puede ser nulo.");
        }

        // Evita registrar identificadores repetidos.
        if (buscarEquipo(equipo.getIdEquipo()) != null) {
            throw new IllegalArgumentException(
                    "Ya existe un equipo con ese identificador.");
        }

        equipos.add(equipo);
    }
    
   
    // Metodo para actualizar un equipo registrado.
    public static void actualizarEquipo(EquipoRescate actualizado) {

        if (actualizado == null) {
            throw new IllegalArgumentException(
                    "Los datos del equipo no son validos.");
        }

        // Busca el equipo mediante su identificador.
        for (int i = 0; i < equipos.size(); i++) {

            if (equipos.get(i).getIdEquipo().equals(
                    actualizado.getIdEquipo())) {

                // Reemplaza el equipo anterior por el actualizado.
                equipos.set(i, actualizado);
                return;
            }
        }

        // Informa si no se encontro el equipo.
        throw new IllegalArgumentException(
                "No se encontro el equipo que desea actualizar.");
    }
 

    // METODO PARA CONSULTAR TODOS LOS EQUIPOS.
    public static ArrayList<EquipoRescate> obtenerEquipos() {

        return new ArrayList<>(equipos);
    }

    // METODO PARA BUSCAR UN EQUIPO POR ID.
    public static EquipoRescate buscarEquipo(String id) {

        if (id == null) {
            return null;
        }

        // Recorre todos los equipos registrados.
        for (EquipoRescate equipo : equipos) {

            if (equipo.getIdEquipo().equalsIgnoreCase(id.trim())) {
                return equipo;
            }
        }

        // Devuelve null si no encuentra el equipo.
        return null;
    }

    // METODO PARA ELIMINAR UN EQUIPO.
    // Los superheroes permanecen registrados en la academia.
    public static void eliminarEquipo(EquipoRescate equipo) {

        equipos.remove(equipo);
    }
    

    // Metodo para reemplazar los superheroes al cargar archivos.
    // Evita duplicados y mantiene las referencias de los equipos.
    public static void reemplazarSuperheroes(
            ArrayList<Superheroe> nuevos) {

        if (nuevos == null) {
            throw new IllegalArgumentException(
                    "La lista cargada no es valida.");
        }

        // Prepara las listas independientes.
        ArrayList<HeroeTecnologico> tecnologicos =
                new ArrayList<>();

        ArrayList<HeroeMutante> mutantes =
                new ArrayList<>();

        ArrayList<HeroeMagico> magicos =
                new ArrayList<>();

        // Relaciona cada identificador con su objeto.
        java.util.HashMap<String, Superheroe> porId =
                new java.util.HashMap<>();

        // Valida todos los registros antes de reemplazarlos.
        for (Superheroe heroe : nuevos) {

            if (heroe == null
                    || porId.containsKey(heroe.getIdHeroe())) {

                throw new IllegalArgumentException(
                        "El archivo contiene superheroes nulos "
                        + "o identificadores repetidos.");
            }

            // Clasifica los superheroes segun su tipo.
            if (heroe instanceof HeroeTecnologico) {

                tecnologicos.add((HeroeTecnologico) heroe);

            } else if (heroe instanceof HeroeMutante) {

                mutantes.add((HeroeMutante) heroe);

            } else if (heroe instanceof HeroeMagico) {

                magicos.add((HeroeMagico) heroe);

            } else {

                throw new IllegalArgumentException(
                        "Tipo de superheroe no reconocido.");
            }

            porId.put(heroe.getIdHeroe(), heroe);
        }

        // Reemplaza los registros actuales.
        heroesTecnologicos.clear();
        heroesTecnologicos.addAll(tecnologicos);

        heroesMutantes.clear();
        heroesMutantes.addAll(mutantes);

        heroesMagicos.clear();
        heroesMagicos.addAll(magicos);

        // Actualiza los integrantes de los equipos existentes.
        for (EquipoRescate equipo : equipos) {

            ArrayList<Superheroe> integrantes =
                    new ArrayList<>();

            for (Superheroe anterior :
                    equipo.getListaSuperheroes()) {

                Superheroe recuperado =
                        porId.get(anterior.getIdHeroe());

                if (recuperado != null) {
                    integrantes.add(recuperado);
                }
            }

            // Conserva los integrantes que existen en los archivos.
            equipo.setListaSuperheroes(integrantes);
        }
    }    
    

    // Metodo para reemplazar los equipos cargados desde el archivo.
    public static void reemplazarEquipos(
            ArrayList<EquipoRescate> nuevos) {

        // Comprueba que la lista recibida sea valida.
        if (nuevos == null) {
            throw new IllegalArgumentException(
                    "La lista de equipos no es valida.");
        }

        // Comprueba que no haya equipos repetidos.
        java.util.HashSet<String> codigos =
                new java.util.HashSet<>();

        for (EquipoRescate equipo : nuevos) {

            if (equipo == null
                    || !codigos.add(equipo.getIdEquipo())) {

                throw new IllegalArgumentException(
                        "Existen equipos invalidos o repetidos.");
            }
        }

        // Elimina los registros actuales.
        equipos.clear();

        // Incorpora los equipos recuperados del archivo.
        equipos.addAll(nuevos);
    }
    
    
}


