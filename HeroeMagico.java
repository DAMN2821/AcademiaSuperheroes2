
package logica;

// Clase hija que representa a los superheroes magicos.
// Hereda los atributos y metodos generales de Superheroe.
public class HeroeMagico extends Superheroe {

    // Atributos propios del heroe magico.
    private String tipoMagia;
    private int cantidadHechizos;

    // Constructor vacio.
    // Inicializa los atributos propios del heroe magico.
    public HeroeMagico() {

        // Llama al constructor vacio de la clase padre.
        super();

        tipoMagia = "Elemental";
        cantidadHechizos = 0;
    }

    // Constructor completo.
    // Recibe los datos generales y especificos del heroe.
    public HeroeMagico(String nombreHeroico,
            String nombreReal,
            String estado,
            double salarioMensual,
            String tipoMagia,
            int cantidadHechizos) {

        // Envia los datos generales a la clase padre.
        super(nombreHeroico, nombreReal, estado, salarioMensual);

        // Asigna y valida los atributos propios.
        setTipoMagia(tipoMagia);
        setCantidadHechizos(cantidadHechizos);
    }

    // Constructor utilizado al cargar datos desde archivos.
    // Permite conservar el identificador original.
    public HeroeMagico(String idHeroe,
            String nombreHeroico,
            String nombreReal,
            String estado,
            double salarioMensual,
            String tipoMagia,
            int cantidadHechizos) {

        // Recupera el ID y los datos generales.
        super(idHeroe, nombreHeroico, nombreReal,
                estado, salarioMensual);

        // Recupera los atributos del heroe magico.
        setTipoMagia(tipoMagia);
        setCantidadHechizos(cantidadHechizos);
    }

    // METODOS GETTERS.
    // Permiten consultar los atributos del heroe magico.

    public String getTipoMagia() {
        return tipoMagia;
    }

    public int getCantidadHechizos() {
        return cantidadHechizos;
    }

    // METODOS SETTERS.
    // Permiten modificar y validar los atributos.

    public void setTipoMagia(String tipoMagia) {

        // Comprueba que se haya indicado un tipo de magia.
        if (tipoMagia == null) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un tipo de magia.");
        }

        // Elimina espacios innecesarios.
        String tipo = tipoMagia.trim();

        // Comprueba que sea uno de los tipos permitidos.
        if (tipo.equalsIgnoreCase("Elemental")) {

            this.tipoMagia = "Elemental";

        } else if (tipo.equalsIgnoreCase("Oscura")) {

            this.tipoMagia = "Oscura";

        } else if (tipo.equalsIgnoreCase("Sagrada")) {

            this.tipoMagia = "Sagrada";

        } else {

            throw new IllegalArgumentException(
                    "El tipo de magia no es valido.");
        }
    }

    public void setCantidadHechizos(int cantidadHechizos) {

        // Evita registrar cantidades negativas de hechizos.
        if (cantidadHechizos < 0) {
            throw new IllegalArgumentException(
                    "La cantidad de hechizos no puede ser negativa.");
        }

        this.cantidadHechizos = cantidadHechizos;
    }

    // METODO PARA CALCULAR LA BONIFICACION.
    // Sobrescribe el metodo abstracto de Superheroe.
    @Override
    public double calcularBonificacion() {

        // Variable para acumular la bonificacion.
        double bonificacion = 0;

        // Determina el monto segun el tipo de magia.
        switch (tipoMagia) {

            case "Elemental":
                bonificacion = 150;
                break;

            case "Oscura":
                bonificacion = 500;
                break;

            case "Sagrada":
                bonificacion = 600;
                break;
        }

        // Agrega 35 por cada hechizo.
        bonificacion += cantidadHechizos * 35;

        // Devuelve la bonificacion total.
        return bonificacion;
    }

    // Metodo para mostrar la informacion del heroe magico.
    @Override
    public String toString() {

        return super.toString()
                + "\nTipo de heroe: Mágico"
                + "\nTipo de magia: " + tipoMagia
                + "\nCantidad de hechizos: " + cantidadHechizos
                + "\nBonificacion: $" + calcularBonificacion();
    }
}
