
package logica; // Indica que esta clase pertenece al paquete logica del proyecto.

// Clase hija que representa a los superheroes mutantes.
// Hereda los atributos y metodos generales de Superheroe.
public class HeroeMutante extends Superheroe { // Declara la clase HeroeMutante como hija de Superheroe para reutilizar sus atributos y metodos.

    // Atributos propios del heroe mutante.
    private String tipoMutacion; // Almacena el tipo de mutacion del heroe, como Genetica, Radioactiva o Experimental.
    private int controlPoder; // Almacena en un numero entero cuanto controla sus poderes el mutante.

    // Constructor vacio.
    // Inicializa los atributos propios del mutante.
    public HeroeMutante() { // Inicia el constructor que crea un mutante sin recibir valores por parametro.

        // Llama al constructor de la clase padre.
        super(); // Ejecuta el constructor de la clase padre y genera automaticamente el ID del heroe.

        tipoMutacion = "Genética"; // Establece Genetica como tipo de mutacion inicial del heroe.
        controlPoder = 1; // Establece el control del poder en 1 como valor inicial permitido.
    } // Termina el constructor sin parametros.

    // Constructor completo.
    // Recibe los datos generales y especificos del mutante.
    public HeroeMutante(String nombreHeroico, // Comienza el constructor completo y recibe el nombre heroico.
            String nombreReal, // Recibe el nombre real que tendra el superheroe.
            String estado, // Recibe el estado inicial del heroe.
            double salarioMensual, // Recibe el salario mensual del heroe como un valor decimal.
            String tipoMutacion, // Recibe el tipo de mutacion que se desea asignar.
            int controlPoder) { // Recibe el control del poder y abre el cuerpo del constructor.

        // Envia los datos generales a la clase padre.
        super(nombreHeroico, nombreReal, estado, salarioMensual); // Envia los datos generales a Superheroe para validarlos, guardarlos y generar el ID.

        // Asigna los atributos propios del mutante.
        setTipoMutacion(tipoMutacion); // Llama al setter que valida y guarda el tipo de mutacion recibido.
        setControlPoder(controlPoder); // Llama al setter que comprueba y guarda el control del poder.
    } // Finaliza el constructor que recibe todos los datos del mutante.

    // Constructor para recuperar superheroes desde archivos.
    // Conserva el identificador original del heroe.
    public HeroeMutante(String idHeroe, // Inicia el constructor usado al recuperar un heroe y recibe el ID original.
            String nombreHeroico, // Recibe el nombre heroico recuperado del archivo.
            String nombreReal, // Recibe el nombre real recuperado del archivo.
            String estado, // Recibe el estado que tenia el heroe al guardarse.
            double salarioMensual, // Recibe el salario mensual guardado anteriormente.
            String tipoMutacion, // Recibe el tipo de mutacion recuperado del archivo.
            int controlPoder) { // Recibe el nivel de control del poder y abre el constructor.

        // Recupera el ID y los datos generales.
        super(idHeroe, nombreHeroico, nombreReal, // Envia el ID original y los primeros datos generales al constructor de Superheroe.
                estado, salarioMensual); // Completa los parametros enviados al constructor de la clase padre.

        // Recupera los atributos del mutante.
        setTipoMutacion(tipoMutacion); // Valida y guarda el tipo de mutacion recuperado.
        setControlPoder(controlPoder); // Valida y guarda el nivel de control del poder recuperado.
    } // Finaliza el constructor que conserva el ID del archivo.

    // METODOS GETTERS.
    // Permiten consultar los atributos del mutante.

    public String getTipoMutacion() { // Declara el metodo publico que permite consultar el tipo de mutacion.
        return tipoMutacion; // Devuelve el tipo de mutacion almacenado en el objeto.
    } // Finaliza el metodo que consulta la mutacion.

    public int getControlPoder() { // Declara el metodo publico que permite consultar el control del poder.
        return controlPoder; // Devuelve el valor numerico del control del poder.
    } // Finaliza el metodo que consulta el control del poder.

    // METODOS SETTERS.
    // Permiten modificar y validar los atributos.

    public void setTipoMutacion(String tipoMutacion) { // Inicia el metodo que recibe un tipo de mutacion para validarlo y guardarlo.

        // Comprueba que se haya indicado una mutacion.
        if (tipoMutacion == null) { // Comprueba si no se recibio un tipo de mutacion.
            throw new IllegalArgumentException( // Prepara una excepcion cuando el tipo de mutacion es nulo.
                    "Debe seleccionar un tipo de mutacion."); // Define el mensaje que explica por que falta el tipo de mutacion.
        } // Finaliza la comprobacion del valor nulo.

        // Elimina espacios innecesarios.
        String tipo = tipoMutacion.trim(); // Elimina los espacios al inicio y al final de la mutacion recibida.

        // Comprueba que sea uno de los tipos permitidos.
        if (tipo.equalsIgnoreCase("Genética")) { // Comprueba si la mutacion es Genetica sin distinguir mayusculas y minusculas.

            this.tipoMutacion = "Genética"; // Guarda Genetica como valor del atributo, con la escritura esperada.

        } else if (tipo.equalsIgnoreCase("Radioactiva")) { // Si no es Genetica, comprueba si el tipo recibido es Radioactiva.

            this.tipoMutacion = "Radioactiva"; // Guarda Radioactiva como tipo de mutacion.

        } else if (tipo.equalsIgnoreCase("Experimental")) { // Si no coincide con las anteriores, comprueba si es Experimental.

            this.tipoMutacion = "Experimental"; // Guarda Experimental como tipo de mutacion.

        } else { // Se ejecuta cuando la mutacion no corresponde a ninguno de los valores permitidos.

            throw new IllegalArgumentException( // Prepara una excepcion para rechazar el tipo de mutacion incorrecto.
                    "El tipo de mutacion no es valido."); // Establece el mensaje que indica que el tipo de mutacion no es valido.
        } // Finaliza la seleccion de los tipos de mutacion permitidos.
    } // Finaliza el metodo que modifica el tipo de mutacion.

    public void setControlPoder(int controlPoder) { // Inicia el metodo que recibe el nivel de control del poder para validarlo.

        // Comprueba que el control este entre 1 y 100.
        if (controlPoder < 1 || controlPoder > 100) { // Comprueba si el valor es menor que 1 o mayor que 100.
            throw new IllegalArgumentException( // Prepara una excepcion cuando el valor esta fuera del rango permitido.
                    "El control del poder debe estar entre 1 y 100."); // Indica que el control del poder debe estar comprendido entre 1 y 100.
        } // Finaliza la comprobacion del rango permitido.

        this.controlPoder = controlPoder; // Guarda el nivel de control del poder una vez validado.
    } // Finaliza el metodo que modifica el control del poder.

    // METODO PARA CALCULAR LA BONIFICACION.
    // Sobrescribe el metodo abstracto de Superheroe.
    @Override // Indica que este metodo sobrescribe el metodo abstracto de la clase padre.
    public double calcularBonificacion() { // Inicia el metodo que calcula la bonificacion y devuelve su monto.

        // Variable para acumular la bonificacion.
        double bonificacion = 0; // Crea una variable para acumular la bonificacion comenzando en cero.

        // Calcula el monto segun el tipo de mutacion.
        switch (tipoMutacion) { // Selecciona el monto inicial de bonificacion segun la mutacion del heroe.

            case "Genética": // Identifica el caso en que la mutacion es Genetica.
                bonificacion = 50; // Asigna una bonificacion inicial de 50 para la mutacion Genetica.
                break; // Termina este caso para no continuar con las otras mutaciones.

            case "Radioactiva": // Identifica el caso en que la mutacion es Radioactiva.
                bonificacion = 500; // Asigna una bonificacion inicial de 500 para la mutacion Radioactiva.
                break; // Termina el caso de la mutacion Radioactiva.

            case "Experimental": // Identifica el caso en que la mutacion es Experimental.
                bonificacion = 400; // Asigna una bonificacion inicial de 400 para la mutacion Experimental.
                break; // Termina el caso de la mutacion Experimental.
        } // Finaliza el switch que calcula la bonificacion por mutacion.

        // Agrega el monto segun el control del poder.
        if (controlPoder <= 30) { // Comprueba si el control del poder esta entre 1 y 30.

            bonificacion += 150; // Suma 150 a la bonificacion cuando el control no supera 30.

        } else if (controlPoder <= 70) { // Si el control supera 30, comprueba si llega como maximo a 70.

            bonificacion += 450; // Suma 450 cuando el control del poder esta entre 31 y 70.

        } else { // Se ejecuta cuando el control del poder es superior a 70.

            bonificacion += 900; // Suma 900 cuando el control del poder esta entre 71 y 100.
        } // Finaliza las condiciones que agregan la bonificacion por control del poder.

        // Devuelve la bonificacion total del mutante.
        return bonificacion; // Devuelve el total obtenido al sumar el bono por mutacion y por control del poder.
    } // Finaliza el metodo que calcula la bonificacion del mutante.

    // Metodo para mostrar la informacion del heroe mutante.
    @Override // Indica que se sobrescribe el metodo toString heredado de la clase padre.
    public String toString() { // Inicia el metodo que representa los datos del mutante como texto.

        return super.toString() // Comienza el texto con los datos generales que devuelve Superheroe.
                + "\nTipo de heroe: Mutante" // Agrega una linea indicando que se trata de un heroe de tipo Mutante.
                + "\nTipo de mutacion: " + tipoMutacion // Agrega el tipo de mutacion actual del heroe.
                + "\nControl del poder: " + controlPoder // Agrega el numero que representa el control del poder.
                + "\nBonificacion: $" + calcularBonificacion(); // Agrega la bonificacion calculada y completa el texto que se devuelve.
    } // Finaliza el metodo que construye el texto del heroe.
} // Finaliza la clase HeroeMutante.
