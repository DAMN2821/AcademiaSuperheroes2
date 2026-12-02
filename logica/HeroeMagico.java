
package logica; // Indica que la clase pertenece al paquete logica del proyecto.

// Clase hija que representa a los superheroes magicos.
// Hereda los atributos y metodos generales de Superheroe.
public class HeroeMagico extends Superheroe { // Declara la clase HeroeMagico, que hereda los atributos y metodos generales de Superheroe.

    // Atributos propios del heroe magico.
    private String tipoMagia; // Almacena el tipo de magia asignado al superheroe.
    private int cantidadHechizos; // Almacena la cantidad de hechizos que puede utilizar el heroe.

    // Constructor vacio.
    // Inicializa los atributos propios del heroe magico.
    public HeroeMagico() { // Inicia el constructor que crea un heroe magico sin recibir parametros.

        // Llama al constructor vacio de la clase padre.
        super(); // Ejecuta el constructor vacio de Superheroe para generar su ID automaticamente.

        tipoMagia = "Elemental"; // Asigna Elemental como tipo de magia inicial.
        cantidadHechizos = 0; // Establece que el heroe comienza con cero hechizos.
    } // Finaliza el constructor sin parametros.

    // Constructor completo.
    // Recibe los datos generales y especificos del heroe.
    public HeroeMagico(String nombreHeroico, // Inicia el constructor completo y recibe el nombre heroico.
            String nombreReal, // Recibe el nombre real del superheroe.
            String estado, // Recibe el estado actual que se asignara al heroe.
            double salarioMensual, // Recibe el salario mensual del heroe como un numero decimal.
            String tipoMagia, // Recibe el tipo de magia que se desea asignar.
            int cantidadHechizos) { // Recibe la cantidad de hechizos y abre el cuerpo del constructor.

        // Envia los datos generales a la clase padre.
        super(nombreHeroico, nombreReal, estado, salarioMensual); // Llama al constructor de la clase padre para generar el ID y validar los datos generales.

        // Asigna y valida los atributos propios.
        setTipoMagia(tipoMagia); // Llama al setter que valida y guarda el tipo de magia recibido.
        setCantidadHechizos(cantidadHechizos); // Llama al setter que valida y guarda la cantidad de hechizos recibida.
    } // Finaliza el constructor que recibe todos los datos del heroe.

    // Constructor utilizado al cargar datos desde archivos.
    // Permite conservar el identificador original.
    public HeroeMagico(String idHeroe, // Inicia el constructor usado al cargar un heroe magico y recibe su ID original.
            String nombreHeroico, // Recibe el nombre heroico recuperado del archivo.
            String nombreReal, // Recibe el nombre real recuperado del archivo.
            String estado, // Recibe el estado guardado anteriormente.
            double salarioMensual, // Recibe el salario mensual recuperado del archivo.
            String tipoMagia, // Recibe el tipo de magia almacenado en el archivo.
            int cantidadHechizos) { // Recibe la cantidad de hechizos guardada y abre el constructor.

        // Recupera el ID y los datos generales.
        super(idHeroe, nombreHeroico, nombreReal, // Comienza a enviar el ID y los datos generales al constructor de Superheroe.
                estado, salarioMensual); // Completa la llamada al constructor padre con el estado y el salario mensual.

        // Recupera los atributos del heroe magico.
        setTipoMagia(tipoMagia); // Valida y guarda el tipo de magia recuperado.
        setCantidadHechizos(cantidadHechizos); // Valida y guarda la cantidad de hechizos recuperada.
    } // Finaliza el constructor que conserva el identificador original.

    // METODOS GETTERS.
    // Permiten consultar los atributos del heroe magico.

    public String getTipoMagia() { // Inicia el metodo publico para consultar el tipo de magia.
        return tipoMagia; // Devuelve el tipo de magia almacenado en el objeto.
    } // Finaliza el metodo que consulta el tipo de magia.

    public int getCantidadHechizos() { // Inicia el metodo publico para consultar la cantidad de hechizos.
        return cantidadHechizos; // Devuelve la cantidad de hechizos guardada en este heroe.
    } // Finaliza el metodo que consulta la cantidad de hechizos.

    // METODOS SETTERS.
    // Permiten modificar y validar los atributos.

    public void setTipoMagia(String tipoMagia) { // Inicia el metodo que recibe, valida y establece el tipo de magia.

        // Comprueba que se haya indicado un tipo de magia.
        if (tipoMagia == null) { // Comprueba si no se recibio ningun tipo de magia.
            throw new IllegalArgumentException( // Prepara una excepcion cuando el tipo de magia recibido es nulo.
                    "Debe seleccionar un tipo de magia."); // Establece el mensaje que indica que debe seleccionarse un tipo de magia.
        } // Finaliza la comprobacion del valor nulo.

        // Elimina espacios innecesarios.
        String tipo = tipoMagia.trim(); // Quita los espacios al principio y al final del tipo de magia recibido.

        // Comprueba que sea uno de los tipos permitidos.
        if (tipo.equalsIgnoreCase("Elemental")) { // Comprueba si el tipo indicado es Elemental, sin distinguir mayusculas.

            this.tipoMagia = "Elemental"; // Guarda Elemental como tipo de magia del heroe.

        } else if (tipo.equalsIgnoreCase("Oscura")) { // Si no era Elemental, comprueba si el tipo indicado es Oscura.

            this.tipoMagia = "Oscura"; // Guarda Oscura como tipo de magia del heroe.

        } else if (tipo.equalsIgnoreCase("Sagrada")) { // Si no era Elemental ni Oscura, comprueba si el tipo es Sagrada.

            this.tipoMagia = "Sagrada"; // Guarda Sagrada como tipo de magia del heroe.

        } else { // Entra aqui cuando el valor recibido no coincide con ningun tipo permitido.

            throw new IllegalArgumentException( // Prepara una excepcion para rechazar el tipo de magia incorrecto.
                    "El tipo de magia no es valido."); // Indica que el tipo de magia seleccionado no es valido.
        } // Finaliza la condicion que valida los tipos de magia permitidos.
    } // Finaliza el metodo que establece el tipo de magia.

    public void setCantidadHechizos(int cantidadHechizos) { // Inicia el metodo que recibe una cantidad de hechizos para validarla.

        // Evita registrar cantidades negativas de hechizos.
        if (cantidadHechizos < 0) { // Comprueba si la cantidad de hechizos es menor que cero.
            throw new IllegalArgumentException( // Prepara una excepcion porque las cantidades negativas no estan permitidas.
                    "La cantidad de hechizos no puede ser negativa."); // Indica que la cantidad de hechizos no puede ser negativa.
        } // Finaliza la comprobacion de la cantidad de hechizos.

        this.cantidadHechizos = cantidadHechizos; // Guarda la cantidad de hechizos despues de comprobar que es valida.
    } // Finaliza el metodo que modifica la cantidad de hechizos.

    // METODO PARA CALCULAR LA BONIFICACION.
    // Sobrescribe el metodo abstracto de Superheroe.
    @Override // Indica que se sobrescribe el metodo abstracto heredado de Superheroe.
    public double calcularBonificacion() { // Inicia el metodo que calcula y devuelve la bonificacion del heroe magico.

        // Variable para acumular la bonificacion.
        double bonificacion = 0; // Crea la variable que acumulara la bonificacion y la inicia en cero.

        // Determina el monto segun el tipo de magia.
        switch (tipoMagia) { // Selecciona el calculo de la bonificacion segun el tipo de magia.

            case "Elemental": // Identifica el caso en que el tipo de magia es Elemental.
                bonificacion = 150; // Asigna una bonificacion inicial de 150 para la magia Elemental.
                break; // Termina este caso del switch para no continuar con otros tipos.

            case "Oscura": // Identifica el caso en que el tipo de magia es Oscura.
                bonificacion = 500; // Asigna una bonificacion inicial de 500 para la magia Oscura.
                break; // Termina el caso de la magia Oscura.

            case "Sagrada": // Identifica el caso en que el tipo de magia es Sagrada.
                bonificacion = 600; // Asigna una bonificacion inicial de 600 para la magia Sagrada.
                break; // Termina el caso de la magia Sagrada.
        } // Finaliza la seleccion del monto segun el tipo de magia.

        // Agrega 35 por cada hechizo.
        bonificacion += cantidadHechizos * 35; // Suma 35 por cada hechizo a la bonificacion que ya se habia calculado.

        // Devuelve la bonificacion total.
        return bonificacion; // Devuelve la suma del bono por tipo de magia y por cantidad de hechizos.
    } // Finaliza el metodo que calcula la bonificacion.

    // Metodo para mostrar la informacion del heroe magico.
    @Override // Indica que se sobrescribe el metodo toString heredado.
    public String toString() { // Inicia el metodo que prepara los datos del heroe magico como texto.

        return super.toString() // Comienza el texto con los datos generales que devuelve Superheroe.
                + "\nTipo de heroe: Mágico" // Agrega una linea que identifica al personaje como heroe de tipo Magico.
                + "\nTipo de magia: " + tipoMagia // Agrega una nueva linea con el tipo de magia del heroe.
                + "\nCantidad de hechizos: " + cantidadHechizos // Agrega una nueva linea con la cantidad de hechizos del heroe.
                + "\nBonificacion: $" + calcularBonificacion(); // Agrega al texto la bonificacion calculada y completa el valor devuelto.
    } // Finaliza el metodo que representa los datos del heroe como texto.
} // Finaliza la clase HeroeMagico.
