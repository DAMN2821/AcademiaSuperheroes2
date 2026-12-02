
package archivos;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import logica.DatosSistema;
import logica.Superheroe;
import logica.HeroeTecnologico;
import logica.HeroeMutante;
import logica.HeroeMagico;

// Clase encargada de guardar y cargar los superheroes.
public class ArchivoSuperheroes {

    // Carpeta donde se almacenaran los archivos TXT.
    private static final Path CARPETA = Paths.get("datos");

    // Evita crear objetos innecesarios de esta clase.
    private ArchivoSuperheroes() {
    }

    // Guarda los superheroes en tres archivos independientes.
    public static void guardar() throws IOException {

        Files.createDirectories(CARPETA);

        guardarArchivo("HeroeTecnologico.txt",
                DatosSistema.obtenerHeroesTecnologicos());

        guardarArchivo("HeroeMutante.txt",
                DatosSistema.obtenerHeroesMutantes());

        guardarArchivo("HeroeMagico.txt",
                DatosSistema.obtenerHeroesMagicos());
    }

    // Guarda los datos de cada heroe en siete lineas.
    private static void guardarArchivo(String nombre,
            ArrayList<? extends Superheroe> heroes) throws IOException {

        ArrayList<String> lineas = new ArrayList<>();

        for (Superheroe heroe : heroes) {

            // Guarda los datos generales.
            lineas.add(heroe.getIdHeroe());
            lineas.add(heroe.getNombreHeroico());
            lineas.add(heroe.getNombreReal());
            lineas.add(heroe.getEstado());
            lineas.add(String.valueOf(heroe.getSalarioMensual()));

            // Guarda los datos propios del tipo de heroe.
            if (heroe instanceof HeroeTecnologico) {

                HeroeTecnologico tecnologico =
                        (HeroeTecnologico) heroe;

                lineas.add(tecnologico.getNivelTecnologia());
                lineas.add(String.valueOf(
                        tecnologico.getCantidadGadgets()));

            } else if (heroe instanceof HeroeMutante) {

                HeroeMutante mutante = (HeroeMutante) heroe;

                lineas.add(mutante.getTipoMutacion());
                lineas.add(String.valueOf(
                        mutante.getControlPoder()));

            } else if (heroe instanceof HeroeMagico) {

                HeroeMagico magico = (HeroeMagico) heroe;

                lineas.add(magico.getTipoMagia());
                lineas.add(String.valueOf(
                        magico.getCantidadHechizos()));
            }
        }

        // Escribe la informacion en el archivo correspondiente.
        Files.write(CARPETA.resolve(nombre),
                lineas, StandardCharsets.UTF_8);
    }

    // Carga los tres archivos de superheroes.
    public static void cargar() throws IOException {

        ArrayList<Superheroe> recuperados = new ArrayList<>();

        // Recupera los registros de cada tipo.
        recuperados.addAll(
                leerArchivo("HeroeTecnologico.txt", "Tecnológico"));

        recuperados.addAll(
                leerArchivo("HeroeMutante.txt", "Mutante"));

        recuperados.addAll(
                leerArchivo("HeroeMagico.txt", "Mágico"));

        // Reemplaza los registros cuando termina la lectura.
        DatosSistema.reemplazarSuperheroes(recuperados);
    }

    // Lee un archivo y reconstruye sus superheroes.
    private static ArrayList<Superheroe> leerArchivo(
            String nombre, String tipo) throws IOException {

        Path ruta = CARPETA.resolve(nombre);

        // Comprueba que el archivo exista.
        if (!Files.exists(ruta)) {
            throw new IOException(
                    "No se encontro " + nombre
                    + ". Primero debe guardar los superheroes.");
        }

        List<String> lineas =
                Files.readAllLines(ruta, StandardCharsets.UTF_8);

        // Cada registro debe contener exactamente siete datos.
        if (lineas.size() % 7 != 0) {
            throw new IOException(
                    "El archivo " + nombre
                    + " esta incompleto o tiene un formato incorrecto.");
        }

        ArrayList<Superheroe> resultado = new ArrayList<>();

        // Recupera los registros de siete lineas en siete lineas.
        for (int i = 0; i < lineas.size(); i += 7) {

            try {

                String id = lineas.get(i);
                String nombreHeroico = lineas.get(i + 1);
                String nombreReal = lineas.get(i + 2);
                String estado = lineas.get(i + 3);

                double salario =
                        Double.parseDouble(lineas.get(i + 4));

                String caracteristica = lineas.get(i + 5);

                int valor =
                        Integer.parseInt(lineas.get(i + 6));

                // Reconstruye el objeto del tipo correspondiente.
                if (tipo.equals("Tecnológico")) {

                    resultado.add(new HeroeTecnologico(
                            id, nombreHeroico, nombreReal,
                            estado, salario, caracteristica, valor));

                } else if (tipo.equals("Mutante")) {

                    resultado.add(new HeroeMutante(
                            id, nombreHeroico, nombreReal,
                            estado, salario, caracteristica, valor));

                } else {

                    resultado.add(new HeroeMagico(
                            id, nombreHeroico, nombreReal,
                            estado, salario, caracteristica, valor));
                }

            } catch (IllegalArgumentException ex) {

                // Informa el registro que contiene datos incorrectos.
                throw new IOException(
                        "Registro " + (i / 7 + 1)
                        + " incorrecto en " + nombre
                        + ": " + ex.getMessage(), ex);
            }
        }

        return resultado;
    }
}
