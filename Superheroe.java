
package logica;

// Clase padre que representa a los superheroes de la academia, es abstracta porque las clases hijas calcularan sus bonificaciones.
public abstract class Superheroe {

    // Contador para generar identificadores consecutivos.
    private static int contador = 1;

    // Atributos generales de los superheroes.
    private final String idHeroe;
    private String nombreHeroico;
    private String nombreReal;
    private String estado;
    private double salarioMensual;

    // Constructor vacio.
    // Genera automaticamente el identificador del superheroe.
    public Superheroe() {

        // Genera codigos como HER-01, HER-02 y HER-03.
        idHeroe = String.format("HER-%02d", contador);

        // Aumenta el contador para el siguiente heroe.
        contador++;
    }

    // Constructor completo.
    // Recibe los datos generales del superheroe.
    public Superheroe(String nombreHeroico,
            String nombreReal,
            String estado,
            double salarioMensual) {

        // Genera primero el identificador automatico.
        this();

        // Asigna los datos utilizando los setters.
        setNombreHeroico(nombreHeroico);
        setNombreReal(nombreReal);
        setEstado(estado);
        setSalarioMensual(salarioMensual);
    }

    // Constructor para recuperar un superheroe desde un archivo.
    // Permite conservar su identificador original.
    protected Superheroe(String idHeroe,
            String nombreHeroico,
            String nombreReal,
            String estado,
            double salarioMensual) {

        // Comprueba que el identificador tenga el formato correcto.
        if (idHeroe == null || !idHeroe.matches("HER-\\d{2,}")) {
            throw new IllegalArgumentException(
                    "ID de superheroe invalido.");
        }

        // Conserva el identificador recuperado.
        this.idHeroe = idHeroe;

        // Obtiene la parte numerica del identificador.
        int numero = Integer.parseInt(idHeroe.substring(4));

        // Actualiza el contador para generar nuevos codigos.
        if (numero >= contador) {
            contador = numero + 1;
        }

        // Asigna los datos recuperados.
        setNombreHeroico(nombreHeroico);
        setNombreReal(nombreReal);
        setEstado(estado);
        setSalarioMensual(salarioMensual);
    }

    // METODOS GETTERS.
    // Permiten consultar los atributos del superheroe.

    public String getIdHeroe() {
        return idHeroe;
    }

    public String getNombreHeroico() {
        return nombreHeroico;
    }

    public String getNombreReal() {
        return nombreReal;
    }

    public String getEstado() {
        return estado;
    }

    public double getSalarioMensual() {
        return salarioMensual;
    }

    // METODOS SETTERS.
    // Permiten modificar y validar los atributos.

    public void setNombreHeroico(String nombreHeroico) {

        // Comprueba que tenga al menos tres caracteres.
        if (nombreHeroico == null
                || nombreHeroico.trim().length() < 3) {

            throw new IllegalArgumentException(
                    "El nombre heroico debe tener al menos 3 caracteres.");
        }

        this.nombreHeroico = nombreHeroico.trim();
    }

    public void setNombreReal(String nombreReal) {

        // Comprueba que tenga al menos tres caracteres.
        if (nombreReal == null
                || nombreReal.trim().length() < 3) {

            throw new IllegalArgumentException(
                    "El nombre real debe tener al menos 3 caracteres.");
        }

        this.nombreReal = nombreReal.trim();
    }

    public void setEstado(String estado) {

        // Comprueba que el estado sea uno de los permitidos.
        if (!"Disponible".equals(estado)
                && !"En misión".equals(estado)
                && !"Recuperación".equals(estado)) {

            throw new IllegalArgumentException(
                    "El estado seleccionado no es valido.");
        }

        this.estado = estado;
    }

    public void setSalarioMensual(double salarioMensual) {

        // Evita salarios negativos y valores numericos invalidos.
        if (!Double.isFinite(salarioMensual)
                || salarioMensual < 0) {

            throw new IllegalArgumentException(
                    "El salario mensual no es valido.");
        }

        this.salarioMensual = salarioMensual;
    }

    // METODO ABSTRACTO.
    // Cada tipo de superheroe desarrollara su propia bonificacion.
    public abstract double calcularBonificacion();

    // Metodo para mostrar la informacion general del superheroe.
    @Override
    public String toString() {

        return "ID: " + idHeroe
                + "\nNombre heroico: " + nombreHeroico
                + "\nNombre real: " + nombreReal
                + "\nEstado: " + estado
                + "\nSalario mensual: $" + salarioMensual;
    }
}
