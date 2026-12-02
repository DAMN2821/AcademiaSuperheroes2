
package logica; // Indica que la clase pertenece al paquete logica del proyecto.

// Clase hija que representa a los superheroes tecnologicos, hereda los atributos y metodos generales de Superheroe.
public class HeroeTecnologico extends Superheroe { // Declara la clase del heroe tecnologico, que hereda los datos y metodos de Superheroe.

    // Atributos propios del heroe tecnologico.
    private String nivelTecnologia; // Guarda el nivel de tecnologia que tiene este heroe.
    private int cantidadGadgets; // Guarda el numero de gadgets o dispositivos del heroe.

    // Constructor vacio, crea un heroe tecnologico con valores iniciales.
    public HeroeTecnologico() { // Inicia el constructor que crea un heroe tecnologico sin recibir datos.

        // Llama al constructor vacio de la clase padre.
        super(); // Ejecuta el constructor de Superheroe para asignar automaticamente un ID.

        nivelTecnologia = "Básico"; // Establece Basico como nivel inicial de tecnologia.
        cantidadGadgets = 0; // Establece que el heroe comienza con cero gadgets.
    } // Finaliza el constructor sin parametros.

    // Constructor completo, recibe los datos generales y tecnologicos del heroe.
    public HeroeTecnologico(String nombreHeroico, // Inicia el constructor completo y recibe el nombre heroico.
            String nombreReal, // Recibe el nombre real del superheroe.
            String estado, // Recibe el estado en que se encuentra el superheroe.
            double salarioMensual, // Recibe el salario mensual del superheroe.
            String nivelTecnologia, // Recibe el nivel de tecnologia que se desea asignar.
            int cantidadGadgets) { // Recibe la cantidad de gadgets y abre el constructor.

        // Envia los datos generales a la clase padre.
        super(nombreHeroico, nombreReal, estado, salarioMensual); // Llama al constructor de la clase padre para guardar y validar los datos generales.

        // Asigna los atributos propios del heroe tecnologico.
        setNivelTecnologia(nivelTecnologia); // Utiliza el setter para comprobar y guardar el nivel tecnologico.
        setCantidadGadgets(cantidadGadgets); // Utiliza el setter para validar y guardar la cantidad de gadgets.
    } // Finaliza el constructor completo.

    // Constructor para recuperar superheroes desde archivos, permite conservar el identificador original.
    public HeroeTecnologico(String idHeroe, // Inicia el constructor que recupera un heroe con su identificador original.
            String nombreHeroico, // Recibe el nombre heroico guardado anteriormente.
            String nombreReal, // Recibe el nombre real guardado anteriormente.
            String estado, // Recibe el estado recuperado del archivo.
            double salarioMensual, // Recibe el salario mensual recuperado del archivo.
            String nivelTecnologia, // Recibe el nivel tecnologico recuperado del archivo.
            int cantidadGadgets) { // Recibe la cantidad de gadgets recuperada y abre el constructor.

        // Recupera el identificador y los datos generales.
        super(idHeroe, nombreHeroico, nombreReal, // Envia el ID y los primeros datos generales al constructor de Superheroe.
                estado, salarioMensual); // Completa los datos generales del constructor de la clase padre.

        // Recupera los datos tecnologicos.
        setNivelTecnologia(nivelTecnologia); // Valida y guarda el nivel tecnologico que se recupero.
        setCantidadGadgets(cantidadGadgets); // Valida y guarda la cantidad de gadgets recuperada.
    } // Finaliza el constructor que permite recuperar heroes desde archivos.

    // METODOS GETTERS.
    // Permiten consultar los atributos tecnologicos.

    public String getNivelTecnologia() { // Inicia el metodo que permite consultar el nivel de tecnologia.
        return nivelTecnologia; // Devuelve el nivel tecnologico almacenado en este heroe.
    } // Finaliza el metodo que consulta el nivel de tecnologia.

    public int getCantidadGadgets() { // Inicia el metodo que permite consultar el numero de gadgets.
        return cantidadGadgets; // Devuelve la cantidad de gadgets almacenada.
    } // Finaliza el metodo que consulta la cantidad de gadgets.

    // METODOS SETTERS.
    // Permiten modificar y validar los atributos.

    public void setNivelTecnologia(String nivelTecnologia) { // Inicia el metodo que recibe un nivel tecnologico para validarlo.

        // Comprueba que se haya recibido un nivel.
        if (nivelTecnologia == null) { // Comprueba si no se recibio ningun valor para el nivel.
            throw new IllegalArgumentException( // Prepara un error porque no se indico ningun nivel de tecnologia.
                    "Debe seleccionar un nivel de tecnologia."); // Especifica el mensaje que explica el dato faltante.
        } // Finaliza la comprobacion de que se haya indicado un nivel.

        // Elimina espacios innecesarios.
        String nivel = nivelTecnologia.trim(); // Quita espacios al principio y al final del valor recibido.

        // Comprueba que sea uno de los niveles permitidos.
        if (nivel.equalsIgnoreCase("Básico")) { // Comprueba si el nivel es Basico sin distinguir mayusculas.

            this.nivelTecnologia = "Básico"; // Guarda la palabra Basico con su escritura establecida.

        } else if (nivel.equalsIgnoreCase("Intermedio")) { // Si no era Basico, comprueba si el nivel es Intermedio.

            this.nivelTecnologia = "Intermedio"; // Guarda Intermedio como nivel de tecnologia.

        } else if (nivel.equalsIgnoreCase("Avanzado")) { // Si no era ninguno de los anteriores, comprueba si es Avanzado.

            this.nivelTecnologia = "Avanzado"; // Guarda Avanzado como nivel de tecnologia.

        } else { // Entra en este bloque cuando el nivel no coincide con los tres permitidos.

            throw new IllegalArgumentException( // Prepara una excepcion para rechazar un nivel invalido.
                    "El nivel de tecnologia no es valido."); // Indica que el valor seleccionado no es uno de los niveles permitidos.
        } // Finaliza la validacion de los niveles disponibles.
    } // Finaliza el metodo que establece el nivel tecnologico.

    public void setCantidadGadgets(int cantidadGadgets) { // Inicia el metodo que recibe la cantidad de gadgets para validarla.

        // Comprueba que la cantidad no sea negativa.
        if (cantidadGadgets < 0) { // Comprueba si la cantidad de gadgets es menor que cero.
            throw new IllegalArgumentException( // Prepara una excepcion porque no se admite una cantidad negativa.
                    "La cantidad de gadgets no puede ser negativa."); // Indica al usuario que la cantidad de gadgets debe ser cero o mayor.
        } // Finaliza la validacion de la cantidad de gadgets.

        this.cantidadGadgets = cantidadGadgets; // Almacena la cantidad recibida despues de comprobar que sea valida.
    } // Finaliza el metodo que modifica la cantidad de gadgets.

    // METODO PARA CALCULAR LA BONIFICACION.
    // Sobrescribe el metodo abstracto de la clase padre.
    @Override // Indica que este metodo reemplaza el metodo abstracto de la clase padre.
    public double calcularBonificacion() { // Inicia el metodo que calcula y devuelve la bonificacion del heroe.

        // Variable para acumular la bonificacion.
        double bonificacion = 0; // Crea un acumulador de la bonificacion y comienza en cero.

        // Asigna el monto segun el nivel de tecnologia.
        switch (nivelTecnologia) { // Selecciona el calculo segun el valor guardado en nivelTecnologia.

            case "Básico": // Caso que se ejecuta cuando el nivel tecnologico es Basico.
                bonificacion = 200; // Establece una bonificacion inicial de 200 para el nivel Basico.
                break; // Termina este caso para evitar pasar a los siguientes.

            case "Intermedio": // Caso que se ejecuta cuando el nivel tecnologico es Intermedio.
                bonificacion = 500; // Establece una bonificacion inicial de 500 para el nivel Intermedio.
                break; // Termina el caso del nivel Intermedio.

            case "Avanzado": // Caso que se ejecuta cuando el nivel tecnologico es Avanzado.
                bonificacion = 900; // Establece una bonificacion inicial de 900 para el nivel Avanzado.
                break; // Termina el caso del nivel Avanzado.
        } // Finaliza la seleccion del nivel tecnologico.

        // Agrega 50 por cada gadget del superheroe.
        bonificacion += cantidadGadgets * 50; // Suma 50 por cada gadget al monto de bonificacion calculado.

        // Devuelve la bonificacion total.
        return bonificacion; // Devuelve la suma final del bono por nivel y por gadgets.
    } // Finaliza el metodo que calcula la bonificacion.

    // Metodo para mostrar la informacion del heroe tecnologico.
    @Override // Indica que se sobrescribe el metodo toString heredado.
    public String toString() { // Inicia el metodo que prepara la informacion del heroe como texto.

        return super.toString() // Comienza con los datos generales que devuelve toString de Superheroe.
                + "\nTipo de heroe: Tecnológico" // Agrega una nueva linea indicando que el tipo de heroe es Tecnologico.
                + "\nNivel de tecnologia: " + nivelTecnologia // Agrega una linea con el nivel de tecnologia del heroe.
                + "\nCantidad de gadgets: " + cantidadGadgets // Agrega una linea con la cantidad de gadgets del heroe.
                + "\nBonificacion: $" + calcularBonificacion(); // Agrega una linea con la bonificacion calculada y termina el texto.
    } // Finaliza el metodo que presenta los datos del heroe.
} // Finaliza la clase HeroeTecnologico.
