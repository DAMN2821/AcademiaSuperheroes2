
package archivos;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import logica.DatosSistema;
import logica.EquipoRescate;
import logica.Superheroe;

// Clase encargada de guardar y cargar los equipos de rescate.
public class ArchivoEquipos {

    // Carpeta donde se almacenan los archivos TXT.
    private static final Path CARPETA = Paths.get("datos");

    // Nombre del archivo de equipos.
    private static final String NOMBRE_ARCHIVO = "Equipos.txt";

    // Evita crear objetos innecesarios de esta clase.
    private ArchivoEquipos() {
    }

    // METODO PARA GUARDAR LOS EQUIPOS.
    public static void guardar() throws IOException {

        // Crea la carpeta de datos si no existe.
        Files.createDirectories(CARPETA);

        // Lista que contendra las lineas del archivo.
        ArrayList<String> lineas = new ArrayList<>();

        // Recorre todos los equipos registrados.
        for (EquipoRescate equipo : DatosSistema.obtenerEquipos()) {

            // Guarda los datos generales del equipo.
            lineas.add(equipo.getIdEquipo());
            lineas.add(equipo.getNombreEquipo());
            lineas.add(equipo.getTipoEmergencia());
            lineas.add(equipo.getNivelAmenaza());
            lineas.add(equipo.getCiudadAsignada());
            lineas.add(String.valueOf(
                    equipo.isUsoTecnologiaEspecial()));

            // Obtiene los integrantes del equipo.
            ArrayList<Superheroe> integrantes =
                    equipo.getListaSuperheroes();

            // Guarda la cantidad de integrantes.
            lineas.add(String.valueOf(integrantes.size()));

            // Prepara los identificadores de los integrantes.
            StringBuilder codigos = new StringBuilder();

            for (Superheroe heroe : integrantes) {

                if (codigos.length() > 0) {
                    codigos.append(",");
                }

                codigos.append(heroe.getIdHeroe());
            }

            // Guarda los ID separados por comas.
            // Utiliza "-" si el equipo quedo sin integrantes.
            lineas.add(codigos.length() == 0
                    ? "-" : codigos.toString());
        }

        // Escribe todos los equipos en el archivo TXT.
        Files.write(
                CARPETA.resolve(NOMBRE_ARCHIVO),
                lineas,
                StandardCharsets.UTF_8);
    }

    // METODO PARA CARGAR LOS EQUIPOS.
    public static void cargar() throws IOException {

        Path ruta = CARPETA.resolve(NOMBRE_ARCHIVO);

        // Comprueba que el archivo exista.
        if (!Files.exists(ruta)) {
            throw new IOException(
                    "No se encontro Equipos. "
                    + "Primero debe guardar los equipos.");
        }

        // Lee todas las lineas del archivo.
        List<String> lineas =
                Files.readAllLines(ruta, StandardCharsets.UTF_8);

        // Cada equipo ocupa ocho lineas.
        if (lineas.size() % 8 != 0) {
            throw new IOException(
                    "El archivo Equipos tiene un formato incorrecto.");
        }

        // Almacena temporalmente los equipos recuperados.
        ArrayList<EquipoRescate> recuperados = new ArrayList<>();

        // Controla los identificadores repetidos.
        HashSet<String> idsEquipos = new HashSet<>();

        // Recorre los registros de ocho lineas en ocho lineas.
        for (int i = 0; i < lineas.size(); i += 8) {

            try {

                // Recupera los datos generales del equipo.
                String id = lineas.get(i).trim();
                String nombre = lineas.get(i + 1);
                String emergencia = lineas.get(i + 2);
                String amenaza = lineas.get(i + 3);
                String ciudad = lineas.get(i + 4);

                // Recupera el uso de tecnologia especial.
                String textoTecnologia =
                        lineas.get(i + 5).trim();

                if (!textoTecnologia.equals("true")
                        && !textoTecnologia.equals("false")) {

                    throw new IllegalArgumentException(
                            "El valor de tecnologia especial no es valido.");
                }

                boolean tecnologia =
                        Boolean.parseBoolean(textoTecnologia);

                // Recupera la cantidad de integrantes.
                int cantidad =
                        Integer.parseInt(lineas.get(i + 6).trim());

                if (cantidad < 0) {
                    throw new IllegalArgumentException(
                            "La cantidad de integrantes no es valida.");
                }

                // Recupera los identificadores de los integrantes.
                String textoIds = lineas.get(i + 7).trim();

                String[] codigos = textoIds.equals("-")
                        ? new String[0] : textoIds.split(",", -1);

                // Comprueba que coincida la cantidad guardada.
                if (codigos.length != cantidad) {
                    throw new IllegalArgumentException(
                            "La cantidad de integrantes no coincide.");
                }

                // Crea la lista de integrantes recuperados.
                ArrayList<Superheroe> integrantes =
                        new ArrayList<>();

                HashSet<String> idsIntegrantes = new HashSet<>();

                for (String codigo : codigos) {

                    String idHeroe = codigo.trim();

                    // Comprueba que no haya integrantes repetidos.
                    if (!idsIntegrantes.add(idHeroe)) {
                        throw new IllegalArgumentException(
                                "Hay integrantes repetidos.");
                    }

                    // Busca el superheroe previamente cargado.
                    Superheroe heroe =
                            DatosSistema.buscarSuperheroe(idHeroe);

                    if (heroe == null) {
                        throw new IllegalArgumentException(
                                "No se encontro al superheroe "
                                + idHeroe
                                + ". Cargue primero los superheroes.");
                    }

                    integrantes.add(heroe);
                }

                // Comprueba que el equipo no este repetido.
                if (!idsEquipos.add(id)) {
                    throw new IllegalArgumentException(
                            "Hay identificadores de equipos repetidos.");
                }

                // Reconstruye el equipo conservando su ID.
                EquipoRescate equipo = new EquipoRescate(
                        id,
                        nombre,
                        emergencia,
                        integrantes,
                        amenaza,
                        ciudad,
                        tecnologia);

                recuperados.add(equipo);

            } catch (IllegalArgumentException ex) {

                // Informa exactamente cual registro tiene problemas.
                throw new IOException(
                        "Error en el equipo numero "
                        + (i / 8 + 1) + ": "
                        + ex.getMessage(), ex);
            }
        }

        // Reemplaza los equipos solo cuando todos son validos.
        DatosSistema.reemplazarEquipos(recuperados);
    }
}
