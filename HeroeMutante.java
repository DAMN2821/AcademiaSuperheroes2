
package logica;

// Clase hija que representa a los superheroes mutantes.
// Hereda los atributos y metodos generales de Superheroe.
public class HeroeMutante extends Superheroe {

    // Atributos propios del heroe mutante.
    private String tipoMutacion;
    private int controlPoder;

    // Constructor vacio.
    // Inicializa los atributos propios del mutante.
    public HeroeMutante() {

        // Llama al constructor de la clase padre.
        super();

        tipoMutacion = "Genética";
        controlPoder = 1;
    }

    // Constructor completo.
    // Recibe los datos generales y especificos del mutante.
    public HeroeMutante(String nombreHeroico,
            String nombreReal,
            String estado,
            double salarioMensual,
            String tipoMutacion,
            int controlPoder) {

        // Envia los datos generales a la clase padre.
        super(nombreHeroico, nombreReal, estado, salarioMensual);

        // Asigna los atributos propios del mutante.
        setTipoMutacion(tipoMutacion);
        setControlPoder(controlPoder);
    }

    // Constructor para recuperar superheroes desde archivos.
    // Conserva el identificador original del heroe.
    public HeroeMutante(String idHeroe,
            String nombreHeroico,
            String nombreReal,
            String estado,
            double salarioMensual,
            String tipoMutacion,
            int controlPoder) {

        // Recupera el ID y los datos generales.
        super(idHeroe, nombreHeroico, nombreReal,
                estado, salarioMensual);

        // Recupera los atributos del mutante.
        setTipoMutacion(tipoMutacion);
        setControlPoder(controlPoder);
    }

    // METODOS GETTERS.
    // Permiten consultar los atributos del mutante.

    public String getTipoMutacion() {
        return tipoMutacion;
    }

    public int getControlPoder() {
        return controlPoder;
    }

    // METODOS SETTERS.
    // Permiten modificar y validar los atributos.

    public void setTipoMutacion(String tipoMutacion) {

        // Comprueba que se haya indicado una mutacion.
        if (tipoMutacion == null) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un tipo de mutacion.");
        }

        // Elimina espacios innecesarios.
        String tipo = tipoMutacion.trim();

        // Comprueba que sea uno de los tipos permitidos.
        if (tipo.equalsIgnoreCase("Genética")) {

            this.tipoMutacion = "Genética";

        } else if (tipo.equalsIgnoreCase("Radioactiva")) {

            this.tipoMutacion = "Radioactiva";

        } else if (tipo.equalsIgnoreCase("Experimental")) {

            this.tipoMutacion = "Experimental";

        } else {

            throw new IllegalArgumentException(
                    "El tipo de mutacion no es valido.");
        }
    }

    public void setControlPoder(int controlPoder) {

        // Comprueba que el control este entre 1 y 100.
        if (controlPoder < 1 || controlPoder > 100) {
            throw new IllegalArgumentException(
                    "El control del poder debe estar entre 1 y 100.");
        }

        this.controlPoder = controlPoder;
    }

    // METODO PARA CALCULAR LA BONIFICACION.
    // Sobrescribe el metodo abstracto de Superheroe.
    @Override
    public double calcularBonificacion() {

        // Variable para acumular la bonificacion.
        double bonificacion = 0;

        // Calcula el monto segun el tipo de mutacion.
        switch (tipoMutacion) {

            case "Genética":
                bonificacion = 50;
                break;

            case "Radioactiva":
                bonificacion = 500;
                break;

            case "Experimental":
                bonificacion = 400;
                break;
        }

        // Agrega el monto segun el control del poder.
        if (controlPoder <= 30) {

            bonificacion += 150;

        } else if (controlPoder <= 70) {

            bonificacion += 450;

        } else {

            bonificacion += 900;
        }

        // Devuelve la bonificacion total del mutante.
        return bonificacion;
    }

    // Metodo para mostrar la informacion del heroe mutante.
    @Override
    public String toString() {

        return super.toString()
                + "\nTipo de heroe: Mutante"
                + "\nTipo de mutacion: " + tipoMutacion
                + "\nControl del poder: " + controlPoder
                + "\nBonificacion: $" + calcularBonificacion();
    }
}
