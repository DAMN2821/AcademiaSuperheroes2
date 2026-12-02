
package logica; // Indica que esta clase pertenece al paquete logica del proyecto.

// Clase padre que representa a los superheroes de la academia, es abstracta porque las clases hijas calcularan sus bonificaciones.
public abstract class Superheroe { // Declara la clase padre abstracta; no se pueden crear objetos directamente de ella.

    // Contador para generar identificadores consecutivos.
    private static int contador = 1; // Lleva la cuenta de los ID que se asignaran a los nuevos superheroes, iniciando en 1.

    // Atributos generales de los superheroes.
    private final String idHeroe; // Guarda el identificador unico de cada heroe y evita que cambie despues de asignarlo.
    private String nombreHeroico; // Almacena el nombre que utiliza el heroe.
    private String nombreReal; // Almacena el nombre real del superheroe.
    private String estado; // Almacena el estado actual del heroe dentro de la academia.
    private double salarioMensual; // Guarda el salario mensual como un valor numerico con decimales.

    // Constructor vacio.
    // Genera automaticamente el identificador del superheroe.
    public Superheroe() { // Inicia el constructor sin parametros que genera el identificador automatico.

        // Genera codigos como HER-01, HER-02 y HER-03.
        idHeroe = String.format("HER-%02d", contador); // Forma el ID con HER-, seguido de un numero de al menos dos digitos.

        // Aumenta el contador para el siguiente heroe.
        contador++; // Aumenta el contador para que el proximo heroe reciba otro identificador.
    } // Finaliza el constructor sin parametros.

    // Constructor completo.
    // Recibe los datos generales del superheroe.
    public Superheroe(String nombreHeroico, // Inicia el constructor completo y recibe el nombre heroico.
            String nombreReal, // Recibe el nombre real que se asignara al objeto.
            String estado, // Recibe el estado inicial del superheroe.
            double salarioMensual) { // Recibe el salario mensual y abre el cuerpo del constructor.

        // Genera primero el identificador automatico.
        this(); // Ejecuta primero el constructor vacio para generar el ID automaticamente.

        // Asigna los datos utilizando los setters.
        setNombreHeroico(nombreHeroico); // Envia el nombre heroico al setter para validarlo y almacenarlo.
        setNombreReal(nombreReal); // Envia el nombre real al setter para validarlo y almacenarlo.
        setEstado(estado); // Envia el estado al setter para comprobar que este permitido.
        setSalarioMensual(salarioMensual); // Envia el salario al setter para comprobar que sea valido.
    } // Finaliza el constructor que recibe los datos generales.

    // Constructor para recuperar un superheroe desde un archivo.
    // Permite conservar su identificador original.
    protected Superheroe(String idHeroe, // Inicia el constructor protegido que recupera un heroe con su ID original.
            String nombreHeroico, // Recibe el nombre heroico recuperado del archivo.
            String nombreReal, // Recibe el nombre real recuperado del archivo.
            String estado, // Recibe el estado recuperado del archivo.
            double salarioMensual) { // Recibe el salario recuperado y abre el constructor.

        // Comprueba que el identificador tenga el formato correcto.
        if (idHeroe == null || !idHeroe.matches("HER-\\d{2,}")) { // Comprueba que el ID no sea nulo y tenga HER- seguido de al menos dos digitos.
            throw new IllegalArgumentException( // Prepara una excepcion cuando el identificador no cumple el formato.
                    "ID de superheroe invalido."); // Indica el mensaje que recibira quien intente cargar un ID incorrecto.
        } // Termina el bloque que rechaza un identificador incorrecto.

        // Conserva el identificador recuperado.
        this.idHeroe = idHeroe; // Asigna el ID recuperado al atributo definitivo del objeto.

        // Obtiene la parte numerica del identificador.
        int numero = Integer.parseInt(idHeroe.substring(4)); // Extrae los digitos despues de HER- y los convierte a numero entero.

        // Actualiza el contador para generar nuevos codigos.
        if (numero >= contador) { // Verifica si el numero recuperado alcanza o supera el contador actual.
            contador = numero + 1; // Coloca el contador en el numero siguiente para evitar ID repetidos.
        } // Finaliza la comprobacion del contador.

        // Asigna los datos recuperados.
        setNombreHeroico(nombreHeroico); // Valida y guarda el nombre heroico recuperado.
        setNombreReal(nombreReal); // Valida y guarda el nombre real recuperado.
        setEstado(estado); // Valida y guarda el estado recuperado.
        setSalarioMensual(salarioMensual); // Valida y guarda el salario mensual recuperado.
    } // Finaliza el constructor para recuperar superheroes.

    // METODOS GETTERS.
    // Permiten consultar los atributos del superheroe.

    public String getIdHeroe() { // Declara el metodo publico que permite consultar el ID del heroe.
        return idHeroe; // Devuelve el identificador que tiene guardado este objeto.
    } // Finaliza el metodo que consulta el ID.

    public String getNombreHeroico() { // Declara el metodo que permite consultar el nombre heroico.
        return nombreHeroico; // Devuelve el nombre heroico que se encuentra guardado.
    } // Finaliza el metodo que consulta el nombre heroico.

    public String getNombreReal() { // Declara el metodo que permite consultar el nombre real.
        return nombreReal; // Devuelve el nombre real que tiene guardado el heroe.
    } // Finaliza el metodo que consulta el nombre real.

    public String getEstado() { // Declara el metodo que permite consultar el estado.
        return estado; // Devuelve el estado actual del superheroe.
    } // Finaliza el metodo que consulta el estado.

    public double getSalarioMensual() { // Declara el metodo que permite consultar el salario mensual.
        return salarioMensual; // Devuelve el salario mensual almacenado en el objeto.
    } // Finaliza el metodo que consulta el salario mensual.

    // METODOS SETTERS.
    // Permiten modificar y validar los atributos.

    public void setNombreHeroico(String nombreHeroico) { // Inicia el metodo que recibe un nombre heroico para validarlo y guardarlo.

        // Comprueba que tenga al menos tres caracteres.
        if (nombreHeroico == null // Comprueba si el nombre recibido es nulo.
                || nombreHeroico.trim().length() < 3) { // Tambien comprueba si, quitando espacios externos, tiene menos de tres caracteres.

            throw new IllegalArgumentException( // Prepara una excepcion si no se cumple la longitud minima.
                    "El nombre heroico debe tener al menos 3 caracteres."); // Describe el problema que debe corregirse en el nombre heroico.
        } // Termina el bloque de validacion del nombre heroico.

        this.nombreHeroico = nombreHeroico.trim(); // Quita espacios al inicio y al final y guarda el nombre heroico valido.
    } // Finaliza el metodo que modifica el nombre heroico.

    public void setNombreReal(String nombreReal) { // Inicia el metodo que recibe y valida el nombre real.

        // Comprueba que tenga al menos tres caracteres.
        if (nombreReal == null // Comprueba si el nombre real es nulo.
                || nombreReal.trim().length() < 3) { // Tambien comprueba si tiene menos de tres caracteres sin espacios externos.

            throw new IllegalArgumentException( // Prepara la excepcion si el nombre real es demasiado corto o nulo.
                    "El nombre real debe tener al menos 3 caracteres."); // Muestra el motivo por el que el nombre real fue rechazado.
        } // Termina el bloque de validacion del nombre real.

        this.nombreReal = nombreReal.trim(); // Limpia espacios externos y guarda el nombre real validado.
    } // Finaliza el metodo que modifica el nombre real.

    public void setEstado(String estado) { // Inicia el metodo que recibe y verifica el estado del heroe.

        // Comprueba que el estado sea uno de los permitidos.
        if (!"Disponible".equals(estado) // Comprueba que el estado recibido no sea Disponible.
                && !"En misión".equals(estado) // Comprueba ademas que el estado no sea En mision.
                && !"Recuperación".equals(estado)) { // Comprueba ademas que el estado no sea Recuperacion; si ninguno coincide, entra al if.

            throw new IllegalArgumentException( // Prepara una excepcion para rechazar un estado no permitido.
                    "El estado seleccionado no es valido."); // Indica que el estado seleccionado no es valido.
        } // Termina el bloque que rechaza un estado no permitido.

        this.estado = estado; // Guarda el estado una vez que paso la validacion.
    } // Finaliza el metodo que modifica el estado.

    public void setSalarioMensual(double salarioMensual) { // Inicia el metodo que recibe el salario mensual del heroe.

        // Evita salarios negativos y valores numericos invalidos.
        if (!Double.isFinite(salarioMensual) // Comprueba que el salario sea un numero finito y no infinito ni NaN.
                || salarioMensual < 0) { // Tambien verifica que el salario no sea menor que cero.

            throw new IllegalArgumentException( // Prepara una excepcion si el salario resulta invalido.
                    "El salario mensual no es valido."); // Indica que el dato del salario mensual debe corregirse.
        } // Termina el bloque que rechaza un salario invalido.

        this.salarioMensual = salarioMensual; // Guarda el salario mensual cuando cumple las validaciones.
    } // Finaliza el metodo que modifica el salario.

    // METODO ABSTRACTO.
    // Cada tipo de superheroe desarrollara su propia bonificacion.
    public abstract double calcularBonificacion(); // Declara un metodo sin cuerpo que cada clase hija debe implementar para calcular su bono.

    // Metodo para mostrar la informacion general del superheroe.
    @Override // Indica que se reemplaza el metodo toString heredado de Object.
    public String toString() { // Inicia el metodo que convierte los datos generales del heroe en texto.

        return "ID: " + idHeroe // Comienza el texto mostrando el identificador del superheroe.
                + "\nNombre heroico: " + nombreHeroico // Agrega un salto de linea y el nombre heroico.
                + "\nNombre real: " + nombreReal // Agrega un salto de linea y el nombre real.
                + "\nEstado: " + estado // Agrega un salto de linea y el estado del heroe.
                + "\nSalario mensual: $" + salarioMensual; // Agrega un salto de linea y el salario mensual, y completa el texto a devolver.
    } // Finaliza el metodo que prepara la representacion en texto.
} // Finaliza la clase abstracta Superheroe.

