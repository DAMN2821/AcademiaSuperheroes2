
package logica;

// Clase hija que representa a los superheroes tecnologicos, hereda los atributos y metodos generales de Superheroe.
public class HeroeTecnologico extends Superheroe {

    // Atributos propios del heroe tecnologico.
    private String nivelTecnologia;
    private int cantidadGadgets;

    // Constructor vacio, crea un heroe tecnologico con valores iniciales.
    public HeroeTecnologico() {

        // Llama al constructor vacio de la clase padre.
        super();

        nivelTecnologia = "Básico";
        cantidadGadgets = 0;
    }

    // Constructor completo, recibe los datos generales y tecnologicos del heroe.
    public HeroeTecnologico(String nombreHeroico,
            String nombreReal,
            String estado,
            double salarioMensual,
            String nivelTecnologia,
            int cantidadGadgets) {

        // Envia los datos generales a la clase padre.
        super(nombreHeroico, nombreReal, estado, salarioMensual);

        // Asigna los atributos propios del heroe tecnologico.
        setNivelTecnologia(nivelTecnologia);
        setCantidadGadgets(cantidadGadgets);
    }

    // Constructor para recuperar superheroes desde archivos, permite conservar el identificador original.
    public HeroeTecnologico(String idHeroe,
            String nombreHeroico,
            String nombreReal,
            String estado,
            double salarioMensual,
            String nivelTecnologia,
            int cantidadGadgets) {

        // Recupera el identificador y los datos generales.
        super(idHeroe, nombreHeroico, nombreReal,
                estado, salarioMensual);

        // Recupera los datos tecnologicos.
        setNivelTecnologia(nivelTecnologia);
        setCantidadGadgets(cantidadGadgets);
    }

    // METODOS GETTERS.
    // Permiten consultar los atributos tecnologicos.

    public String getNivelTecnologia() {
        return nivelTecnologia;
    }

    public int getCantidadGadgets() {
        return cantidadGadgets;
    }

    // METODOS SETTERS.
    // Permiten modificar y validar los atributos.

    public void setNivelTecnologia(String nivelTecnologia) {

        // Comprueba que se haya recibido un nivel.
        if (nivelTecnologia == null) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un nivel de tecnologia.");
        }

        // Elimina espacios innecesarios.
        String nivel = nivelTecnologia.trim();

        // Comprueba que sea uno de los niveles permitidos.
        if (nivel.equalsIgnoreCase("Básico")) {

            this.nivelTecnologia = "Básico";

        } else if (nivel.equalsIgnoreCase("Intermedio")) {

            this.nivelTecnologia = "Intermedio";

        } else if (nivel.equalsIgnoreCase("Avanzado")) {

            this.nivelTecnologia = "Avanzado";

        } else {

            throw new IllegalArgumentException(
                    "El nivel de tecnologia no es valido.");
        }
    }

    public void setCantidadGadgets(int cantidadGadgets) {

        // Comprueba que la cantidad no sea negativa.
        if (cantidadGadgets < 0) {
            throw new IllegalArgumentException(
                    "La cantidad de gadgets no puede ser negativa.");
        }

        this.cantidadGadgets = cantidadGadgets;
    }

    // METODO PARA CALCULAR LA BONIFICACION.
    // Sobrescribe el metodo abstracto de la clase padre.
    @Override
    public double calcularBonificacion() {

        // Variable para acumular la bonificacion.
        double bonificacion = 0;

        // Asigna el monto segun el nivel de tecnologia.
        switch (nivelTecnologia) {

            case "Básico":
                bonificacion = 200;
                break;

            case "Intermedio":
                bonificacion = 500;
                break;

            case "Avanzado":
                bonificacion = 900;
                break;
        }

        // Agrega 50 por cada gadget del superheroe.
        bonificacion += cantidadGadgets * 50;

        // Devuelve la bonificacion total.
        return bonificacion;
    }

    // Metodo para mostrar la informacion del heroe tecnologico.
    @Override
    public String toString() {

        return super.toString()
                + "\nTipo de heroe: Tecnológico"
                + "\nNivel de tecnologia: " + nivelTecnologia
                + "\nCantidad de gadgets: " + cantidadGadgets
                + "\nBonificacion: $" + calcularBonificacion();
    }
}
