/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista; // Identifica el paquete vista, donde se encuentran las ventanas del programa.

// Clases logicas utilizadas para registrar los superheroes.
import logica.Superheroe; // Importa Superheroe para utilizar clase padre de los superhéroes.
import logica.HeroeTecnologico; // Importa HeroeTecnologico para utilizar clase de los héroes tecnológicos.
import logica.HeroeMutante; // Importa HeroeMutante para utilizar clase de los héroes mutantes.
import logica.HeroeMagico; // Importa HeroeMagico para utilizar clase de los héroes mágicos.
import logica.DatosSistema; // Importa DatosSistema para utilizar administración de listas de héroes y equipos.
import archivos.ArchivoSuperheroes; // Importa ArchivoSuperheroes para utilizar lectura y escritura de los TXT de los héroes.
import java.io.IOException; // Importa IOException para utilizar errores de entrada o salida de archivos.

// Herramientas para mostrar mensajes y actualizar la tabla.
import javax.swing.JOptionPane; // Importa JOptionPane para utilizar ventanas de aviso y confirmación.
import javax.swing.table.DefaultTableModel; // Importa DefaultTableModel para utilizar modelo de datos utilizado por la tabla.

/**
 *
 * @author edani
 */
public class FrmSuperheroes extends javax.swing.JFrame { // Declara el formulario de superhéroes heredando las funciones de una ventana JFrame.
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmSuperheroes.class.getName()); // Prepara el registrador que permite informar errores relacionados con esta ventana.

    /**
     * Creates new form FrmSuperheroes
     */
    public FrmSuperheroes() { // Constructor que se ejecuta al crear la ventana de gestión de superhéroes.
        initComponents(); // Crea y configura los componentes visuales diseñados en NetBeans.
        
        // Centra la ventana.
        setLocationRelativeTo(null); // Centra la ventana en la pantalla.
       
        // Configura los campos segun el tipo de heroe inicial.
        actualizarCamposTipoHeroe(); // Prepara las etiquetas y opciones del primer tipo de héroe seleccionado.
        
        // Muestra los superheroes registrados.
        cargarTablaSuperheroes(); // Muestra en la tabla los superhéroes que ya están registrados.
    } // Finaliza el bloque o método que se estaba ejecutando.
    
    
    
    // Metodo para cambiar las opciones segun el tipo de heroe.
    private void actualizarCamposTipoHeroe() { // Método que adapta las características según el tipo de héroe seleccionado.

        // Obtiene el tipo de heroe seleccionado.
        String tipo = (String) cmbTipoHeroe.getSelectedItem(); // Lee el tipo de héroe elegido en el cuadro desplegable.

        if (tipo == null) { // Comprueba que realmente se haya seleccionado un tipo de héroe.
            return; // Sale del método si todavía no existe una selección válida.
        } // Finaliza el bloque o método que se estaba ejecutando.

        // Muestra los campos correspondientes a cada tipo.
        switch (tipo) { // Selecciona el grupo de campos que corresponde al tipo de héroe.

            case "Tecnológico": // Entra a las opciones específicas de los héroes tecnológicos.

                lblCaracteristica.setText("Nivel de tecnología:"); // Cambia la etiqueta para indicar el nivel de tecnología.
                lblCantidadControl.setText("Cantidad de gadgets:"); // Cambia la etiqueta para solicitar la cantidad de gadgets.

                cmbCaracteristica.setModel( // Comienza a reemplazar las opciones del cuadro desplegable de características.
                        new javax.swing.DefaultComboBoxModel<>( // Crea el modelo que almacenará las opciones permitidas en el cuadro.
                                new String[]{"Básico", "Intermedio", "Avanzado"} // Incluye únicamente los niveles Básico, Intermedio y Avanzado.
                        ) // Cierra la llamada o estructura de datos que se estaba construyendo.
                ); // Cierra la llamada o estructura de datos que se estaba construyendo.
                break; // Termina el caso tecnológico para no ejecutar los siguientes.

            case "Mutante": // Entra a las opciones específicas de los héroes mutantes.

                lblCaracteristica.setText("Tipo de mutación:"); // Cambia la etiqueta para solicitar el tipo de mutación.
                lblCantidadControl.setText("Control del poder:"); // Cambia la etiqueta para indicar el control del poder.

                cmbCaracteristica.setModel( // Comienza a cargar las características disponibles del mutante.
                        new javax.swing.DefaultComboBoxModel<>( // Construye el modelo de opciones para la selección de mutación.
                                new String[]{"Genética", "Radioactiva", "Experimental"} // Define los tres tipos de mutación que puede elegir el usuario.
                        ) // Cierra la llamada o estructura de datos que se estaba construyendo.
                ); // Cierra la llamada o estructura de datos que se estaba construyendo.
                break; // Termina la configuración del tipo de héroe mutante.

            case "Mágico": // Entra a las opciones de los héroes mágicos.

                lblCaracteristica.setText("Tipo de magia:"); // Muestra la etiqueta correspondiente al tipo de magia.
                lblCantidadControl.setText("Cantidad de hechizos:"); // Muestra la etiqueta que identifica la cantidad de hechizos.

                cmbCaracteristica.setModel( // Comienza a cargar las características disponibles del héroe mágico.
                        new javax.swing.DefaultComboBoxModel<>( // Construye el modelo de selección para los tipos de magia.
                                new String[]{"Elemental", "Oscura", "Sagrada"} // Incluye las opciones Elemental, Oscura y Sagrada.
                        ) // Cierra la llamada o estructura de datos que se estaba construyendo.
                ); // Cierra la llamada o estructura de datos que se estaba construyendo.
                break; // Termina el caso de héroes mágicos.
        } // Finaliza el bloque o método que se estaba ejecutando.

        // Limpia el valor numerico al cambiar el tipo de heroe.
        txtValorCaracteristica.setText(""); // Vacía el dato numérico anterior para no mezclar características de otros tipos.
    } // Finaliza el bloque o método que se estaba ejecutando.
    
    
    // Metodo para limpiar los campos del formulario prepara la ventana para registrar un nuevo superheroe.
    private void limpiarFormulario() { // Inicia el método que deja los controles listos para un registro nuevo.

        // Limpia los campos de informacion.
        lblIdHeroeValor.setText(""); // Borra el identificador que aparece en la etiqueta.
        txtNombreHeroico.setText(""); // Limpia el nombre heroico escrito anteriormente.
        txtNombreReal.setText(""); // Limpia el nombre real del formulario.
        txtSalario.setText(""); // Limpia el salario mensual ingresado.
        txtValorCaracteristica.setText(""); // Vacía la cantidad de gadgets, control de poder o hechizos.

        // Restablece las opciones iniciales.
        cmbTipoHeroe.setSelectedItem("Tecnológico"); // Vuelve a seleccionar Tecnológico como tipo de héroe inicial.
        cmbEstado.setSelectedItem("Disponible"); // Restablece Disponible como estado predeterminado.

        // Actualiza las caracteristicas del tipo seleccionado.
        actualizarCamposTipoHeroe(); // Actualiza las opciones del formulario según el tipo inicial.

        // Quita cualquier seleccion de la tabla.
        tblSuperheroes.clearSelection(); // Quita la selección que pudiera existir en la tabla.

        // Coloca el cursor en el nombre heroico.
        txtNombreHeroico.requestFocusInWindow(); // Coloca el cursor en el campo del nombre heroico.
    } // Finaliza el bloque o método que se estaba ejecutando.

    
    
    // Metodo para crear un superheroe nuevo.
    // Se utiliza desde el boton Agregar.
    private Superheroe crearSuperheroeDesdeFormulario() { // Declara el método utilizado cuando se va a registrar un héroe nuevo.
        return crearSuperheroeDesdeFormulario(null); // Llama al otro método sin ID original para que se genere uno nuevo.
    } // Finaliza el bloque o método que se estaba ejecutando.

    // Metodo para crear o actualizar un superheroe.
    // Si recibe un ID, conserva ese identificador.
    private Superheroe crearSuperheroeDesdeFormulario(String idOriginal) { // Inicia el método que valida y construye un héroe, nuevo o actualizado.

        // Obtiene los datos generales del formulario.
        String nombreHeroico = txtNombreHeroico.getText().trim(); // Lee el nombre heroico y elimina espacios al principio y al final.
        String nombreReal = txtNombreReal.getText().trim(); // Lee el nombre real y elimina espacios externos.

        String tipo = (String) cmbTipoHeroe.getSelectedItem(); // Obtiene el tipo de héroe seleccionado en la lista.
        String estado = (String) cmbEstado.getSelectedItem(); // Obtiene el estado elegido para el héroe.
        String caracteristica = // Declara la variable que almacenará la característica específica.
                (String) cmbCaracteristica.getSelectedItem(); // Recupera la opción seleccionada en las características del héroe.

        
        // Comprueba que todos los campos obligatorios tengan datos.
        if (nombreHeroico.isEmpty() // Comprueba primero si el nombre heroico está vacío.
                || nombreReal.isEmpty() // También comprueba si está vacío el nombre real.
                || txtSalario.getText().trim().isEmpty() // Verifica si falta escribir el salario mensual.
                || txtValorCaracteristica.getText().trim().isEmpty()) { // Verifica si falta el valor numérico de la característica.

            throw new IllegalArgumentException( // Genera un error para impedir continuar con información incompleta.
                    "Debe completar todos los campos antes de continuar."); // Indica al usuario que debe completar los campos obligatorios.
        } // Finaliza el bloque o método que se estaba ejecutando.

        
        // Comprueba que las opciones esten seleccionadas.
        if (tipo == null || estado == null || caracteristica == null) { // Comprueba si falta alguna de las tres selecciones necesarias.
            throw new IllegalArgumentException( // Genera una excepción cuando no se seleccionaron todas las opciones.
                    "Debe seleccionar todos los datos del superheroe."); // Muestra el aviso para que el usuario seleccione los datos faltantes.
        } // Finaliza el bloque o método que se estaba ejecutando.

        
        
        // VALIDA EL SALARIO MENSUAL.
        String textoSalario = txtSalario.getText().trim(); // Obtiene el salario tal como texto, quitando los espacios externos.

        // Comprueba que el salario no este vacio.
        if (textoSalario.isEmpty()) { // Comprueba si el salario está vacío.
            throw new IllegalArgumentException( // Prepara una excepción cuando no se ingresó el salario.
                    "Debe ingresar el salario mensual."); // Especifica que se debe ingresar un salario mensual.
        } // Finaliza el bloque o método que se estaba ejecutando.

        double salario; // Declara la variable decimal que almacenará el salario.

        try { // Intenta convertir el valor escrito para verificarlo.

            // Convierte el salario a un numero decimal.
            salario = Double.parseDouble(textoSalario); // Convierte el texto del salario a un número de tipo double.

        } catch (NumberFormatException ex) { // Captura el error si el usuario escribió algo que no es numérico.

            // Muestra un error especifico del salario.
            throw new IllegalArgumentException( // Genera una excepción explicando el error del salario.
                    "El salario mensual debe ser un numero valido."); // Solicita un número válido para el salario mensual.
        } // Finaliza el bloque o método que se estaba ejecutando.

        // Comprueba que el salario no sea negativo.
        if (!Double.isFinite(salario) || salario < 0) { // Rechaza números no finitos y salarios inferiores a cero.
            throw new IllegalArgumentException( // Genera una excepción para informar que los datos o la operación no son válidos.
                    "El salario mensual debe ser un numero positivo o cero."); // Indica que el salario debe ser mayor o igual a cero.
        } // Finaliza el bloque o método que se estaba ejecutando.

        // IDENTIFICA EL CAMPO NUMERICO SEGUN EL TIPO DE HEROE.
        String nombreCampo; // Declara el texto que identificará el campo numérico a validar.

        if (tipo.equals("Tecnológico")) { // Comprueba si se está registrando un héroe tecnológico.

            nombreCampo = "cantidad de gadgets"; // Identifica el campo numérico como cantidad de gadgets.

        } else if (tipo.equals("Mutante")) { // Comprueba si el héroe seleccionado es mutante.

            nombreCampo = "control del poder"; // Identifica el campo numérico como control del poder.

        } else { // Entra al caso restante para la cantidad de hechizos.

            nombreCampo = "cantidad de hechizos"; // Identifica el campo numérico como cantidad de hechizos.
        } // Finaliza el bloque o método que se estaba ejecutando.

        // Comprueba que el segundo campo no este vacio.
        String textoValor = txtValorCaracteristica.getText().trim(); // Recupera el texto del campo de cantidad o control.

        if (textoValor.isEmpty()) { // Comprueba si el campo numérico está vacío.
            throw new IllegalArgumentException( // Genera una excepción para informar que los datos o la operación no son válidos.
                    "Debe ingresar la " + nombreCampo + "."); // Construye el mensaje usando el nombre del campo faltante.
        } // Finaliza el bloque o método que se estaba ejecutando.

        int valor; // Declara la variable entera que guardará la cantidad o nivel de control.

        try { // Intenta transformar el valor escrito en un entero.

            // Convierte la cantidad o control a un numero entero.
            valor = Integer.parseInt(textoValor); // Convierte el texto del campo numérico a un número entero.

        } catch (NumberFormatException ex) { // Captura los valores que no pueden convertirse a entero.

            // Muestra un error segun el tipo de heroe.
            throw new IllegalArgumentException( // Genera una excepción para informar que los datos o la operación no son válidos.
                    "El campo " + nombreCampo // Comienza el mensaje de error con el nombre del campo correspondiente.
                    + " debe contener un numero entero valido."); // Completa el mensaje que exige un número entero válido.
        } // Finaliza el bloque o método que se estaba ejecutando.


        // Crea un heroe tecnologico.
        if (tipo.equals("Tecnológico")) { // Comprueba si corresponde crear un héroe tecnológico.

            if (idOriginal == null) { // Determina si debe generar un ID nuevo o conservar uno existente.
                return new HeroeTecnologico( // Comienza la creación de un héroe tecnológico nuevo.
                        nombreHeroico, nombreReal, estado, // Envía nombre heroico, nombre real y estado al constructor.
                        salario, caracteristica, valor); // Completa el constructor con salario, tecnología y gadgets.
            } // Finaliza el bloque o método que se estaba ejecutando.

            return new HeroeTecnologico( // Comienza la creación de un héroe tecnológico con ID existente.
                    idOriginal, nombreHeroico, nombreReal, // Envía el ID original y los nombres para conservar el registro.
                    estado, salario, caracteristica, valor); // Completa los datos del héroe tecnológico actualizado.

        // Crea un heroe mutante.
        } else if (tipo.equals("Mutante")) { // Comprueba si se seleccionó el tipo de héroe mutante.

            if (idOriginal == null) { // Determina si el mutante llevará un ID generado automáticamente.
                return new HeroeMutante( // Comienza la creación de un mutante nuevo.
                        nombreHeroico, nombreReal, estado, // Envía los nombres y el estado al constructor del mutante.
                        salario, caracteristica, valor); // Completa el constructor con salario, mutación y control de poder.
            } // Finaliza el bloque o método que se estaba ejecutando.

            return new HeroeMutante( // Comienza la creación del mutante conservando su ID original.
                    idOriginal, nombreHeroico, nombreReal, // Envía el ID original, los nombres y otros datos al constructor.
                    estado, salario, caracteristica, valor); // Completa los datos del mutante que se está actualizando.

        // Crea un heroe magico.
        } else if (tipo.equals("Mágico")) { // Comprueba si el tipo de héroe seleccionado es Mágico.

            if (idOriginal == null) { // Comprueba si falta un dato u objeto necesario para continuar.
                return new HeroeMagico( // Construye y devuelve el héroe mágico con los datos indicados.
                        nombreHeroico, nombreReal, estado, // Envía al constructor los nombres y el estado del héroe mágico.
                        salario, caracteristica, valor); // Completa el constructor con salario, magia y cantidad de hechizos.
            } // Finaliza el bloque o método que se estaba ejecutando.

            return new HeroeMagico( // Construye y devuelve el héroe mágico con los datos indicados.
                    idOriginal, nombreHeroico, nombreReal, // Envía el ID anterior y los nombres para conservar ese registro.
                    estado, salario, caracteristica, valor); // Completa la creación con los datos propios del héroe mágico.

        } else { // Continúa con la alternativa cuando no se cumple la condición anterior.

            throw new IllegalArgumentException( // Genera una excepción para informar que los datos o la operación no son válidos.
                    "El tipo de superheroe no es valido."); // Agrega el texto que se mostrará en el mensaje o en la lista.
        } // Finaliza el bloque o método que se estaba ejecutando.
    } // Finaliza el bloque o método que se estaba ejecutando.

    
    // Metodo para obtener el ID seleccionado en la tabla.
    private String obtenerIdSeleccionado() { // Inicia el método que obtiene el ID de la fila seleccionada.

        int fila = tblSuperheroes.getSelectedRow(); // Averigua qué fila de la tabla está seleccionada actualmente.

        // Comprueba que exista una fila seleccionada.
        if (fila == -1) { // Comprueba si no hay ninguna fila seleccionada.
            throw new IllegalArgumentException( // Genera una excepción para informar que los datos o la operación no son válidos.
                    "Seleccione un superheroe de la tabla."); // Agrega el texto que se mostrará en el mensaje o en la lista.
        } // Finaliza el bloque o método que se estaba ejecutando.

        Object codigo = tblSuperheroes.getValueAt(fila, 0); // Obtiene el valor de la primera columna, donde se muestra el ID.

        if (codigo == null) { // Comprueba si la celda del identificador está vacía.
            throw new IllegalArgumentException( // Genera una excepción para informar que los datos o la operación no son válidos.
                    "La fila seleccionada no tiene identificador."); // Agrega el texto que se mostrará en el mensaje o en la lista.
        } // Finaliza el bloque o método que se estaba ejecutando.

        return codigo.toString(); // Devuelve como texto el ID de la fila seleccionada.
    } // Finaliza el bloque o método que se estaba ejecutando.

    
    // Metodo para mostrar los superheroes registrados en la tabla.
    private void cargarTablaSuperheroes() { // Inicia el método que vuelve a llenar la tabla de superhéroes.

        // Obtiene el modelo de la tabla.
        DefaultTableModel modelo = // Declara el modelo que contiene los datos de la tabla.
                (DefaultTableModel) tblSuperheroes.getModel(); // Obtiene el modelo asociado al componente tblSuperheroes.

        // Limpia las filas anteriores para evitar duplicados.
        modelo.setRowCount(0); // Elimina las filas anteriores para evitar mostrarlas duplicadas.

        // Recorre todos los superheroes registrados.
        for (Superheroe heroe : DatosSistema.obtenerSuperheroes()) { // Recorre los superhéroes almacenados en DatosSistema.

            String tipo; // Declara una variable para mostrar el tipo de héroe.

            // Identifica el tipo real de cada superheroe.
            if (heroe instanceof HeroeTecnologico) { // Comprueba si el héroe pertenece a la clase tecnológica.

                tipo = "Tecnológico"; // Guarda Tecnológico como nombre del tipo.

            } else if (heroe instanceof HeroeMutante) { // Comprueba si el héroe es mutante.

                tipo = "Mutante"; // Guarda Mutante como nombre del tipo.

            } else if (heroe instanceof HeroeMagico) { // Comprueba si el héroe es mágico.

                tipo = "Mágico"; // Guarda Mágico como nombre del tipo.

            } else { // Se utiliza para objetos de un tipo diferente a los tres previstos.

                tipo = "Sin definir"; // Muestra Sin definir cuando no reconoce el tipo de héroe.
            } // Finaliza el bloque o método que se estaba ejecutando.

            // Agrega la informacion del superheroe a la tabla.
            modelo.addRow(new Object[]{ // Comienza a agregar una fila nueva con los datos del héroe.
                heroe.getIdHeroe(), // Agrega el identificador en la primera columna.
                heroe.getNombreHeroico(), // Agrega el nombre heroico en la segunda columna.
                heroe.getNombreReal(), // Agrega el nombre real en la tercera columna.
                tipo, // Agrega el tipo de héroe que se identificó anteriormente.
                heroe.getEstado(), // Agrega el estado actual del héroe.
                heroe.getSalarioMensual(), // Agrega el salario mensual del héroe.
                heroe.calcularBonificacion() // Agrega la bonificación calculada según la clase hija.
            }); // Termina la construcción de la fila y la incorpora a la tabla.
        } // Finaliza el bloque o método que se estaba ejecutando.
    } // Finaliza el bloque o método que se estaba ejecutando.


    // Metodo para mostrar los datos del superheroe seleccionado.
    // Busca el registro y carga su informacion en los campos.
    private void mostrarSuperheroeSeleccionado() { // Inicia el método que carga en el formulario el héroe seleccionado.

        // Obtiene la fila seleccionada en la tabla.
        int fila = tblSuperheroes.getSelectedRow(); // Averigua qué fila de la tabla fue seleccionada.

        // Comprueba que se haya seleccionado una fila.
        if (fila == -1) { // Comprueba si el usuario no ha seleccionado ninguna fila.
            return; // Sale del método sin cambiar los datos del formulario.
        } // Finaliza el bloque o método que se estaba ejecutando.

        try { // Intenta consultar los datos y controlar posibles errores de selección.

            // Obtiene el identificador de la primera columna.
            Object codigo = tblSuperheroes.getValueAt(fila, 0); // Lee el identificador que aparece en la primera columna.

            if (codigo == null) { // Comprueba si esa celda no tiene ningún valor.
                throw new IllegalStateException( // Genera una excepción para informar que los datos o la operación no son válidos.
                        "La fila seleccionada no contiene un ID."); // Agrega el texto que se mostrará en el mensaje o en la lista.
            } // Finaliza el bloque o método que se estaba ejecutando.

            String id = codigo.toString(); // Convierte el identificador de la celda en texto.

            // Busca el superheroe en las listas del sistema.
            Superheroe heroe = DatosSistema.buscarSuperheroe(id); // Busca en DatosSistema al héroe del ID seleccionado.

            // Comprueba que el registro exista.
            if (heroe == null) { // Comprueba que el héroe efectivamente exista en el sistema.
                throw new IllegalArgumentException( // Genera una excepción para informar que los datos o la operación no son válidos.
                        "No se encontro el superheroe seleccionado."); // Explica al usuario que no se encontró o completó la operación.
            } // Finaliza el bloque o método que se estaba ejecutando.

            // Muestra los datos generales del superheroe.
            lblIdHeroeValor.setText(heroe.getIdHeroe()); // Muestra el ID del héroe seleccionado en la etiqueta.
            txtNombreHeroico.setText(heroe.getNombreHeroico()); // Escribe el nombre heroico recuperado en su campo.
            txtNombreReal.setText(heroe.getNombreReal()); // Escribe el nombre real recuperado en el formulario.
            cmbEstado.setSelectedItem(heroe.getEstado()); // Selecciona el estado actual del héroe.

            txtSalario.setText( // Comienza a mostrar el salario mensual en el campo de texto.
                    String.valueOf(heroe.getSalarioMensual())); // Convierte el salario numérico en texto.

            // Comprueba si el superheroe es tecnologico.
            if (heroe instanceof HeroeTecnologico) { // Comprueba si el objeto seleccionado es tecnológico.

                HeroeTecnologico tecnologico = // Declara la referencia específica de héroe tecnológico.
                        (HeroeTecnologico) heroe; // Convierte la referencia general a HeroeTecnologico.

                cmbTipoHeroe.setSelectedItem("Tecnológico"); // Selecciona Tecnológico en el cuadro de tipos de héroe.

                // Actualiza las opciones del formulario.
                actualizarCamposTipoHeroe(); // Actualiza las etiquetas y listas para ese tipo de héroe.

                cmbCaracteristica.setSelectedItem( // Comienza a seleccionar la característica tecnológica del héroe.
                        tecnologico.getNivelTecnologia()); // Obtiene el nivel de tecnología del héroe seleccionado.

                txtValorCaracteristica.setText( // Comienza a mostrar la cantidad de gadgets.
                        String.valueOf(tecnologico.getCantidadGadgets())); // Convierte el número de gadgets a texto.

            // Comprueba si el superheroe es mutante.
            } else if (heroe instanceof HeroeMutante) { // Comprueba si el objeto seleccionado corresponde a un mutante.

                HeroeMutante mutante = (HeroeMutante) heroe; // Convierte el objeto a HeroeMutante para acceder a sus datos.

                cmbTipoHeroe.setSelectedItem("Mutante"); // Selecciona Mutante como tipo de héroe.

                // Actualiza las opciones del formulario.
                actualizarCamposTipoHeroe(); // Actualiza las opciones disponibles del mutante.

                cmbCaracteristica.setSelectedItem( // Comienza a recuperar la característica de mutación.
                        mutante.getTipoMutacion()); // Obtiene el tipo de mutación guardado.

                txtValorCaracteristica.setText( // Comienza a mostrar el control del poder.
                        String.valueOf(mutante.getControlPoder())); // Convierte el control del poder a texto.

            // Comprueba si el superheroe es magico.
            } else if (heroe instanceof HeroeMagico) { // Comprueba si el objeto seleccionado es un héroe mágico.

                HeroeMagico magico = (HeroeMagico) heroe; // Convierte el objeto general a HeroeMagico.

                cmbTipoHeroe.setSelectedItem("Mágico"); // Selecciona Mágico como tipo de héroe.

                // Actualiza las opciones del formulario.
                actualizarCamposTipoHeroe(); // Actualiza los campos para mostrar las opciones mágicas.

                cmbCaracteristica.setSelectedItem( // Comienza a establecer el tipo de magia.
                        magico.getTipoMagia()); // Obtiene la magia que tiene registrada el héroe.

                txtValorCaracteristica.setText( // Comienza a mostrar la cantidad de hechizos.
                        String.valueOf(magico.getCantidadHechizos())); // Convierte a texto la cantidad de hechizos.

            } else { // Entra en el caso de un tipo no reconocido.

                throw new IllegalArgumentException( // Genera una excepción para informar que los datos o la operación no son válidos.
                        "El tipo de superheroe no es valido."); // Agrega el texto que se mostrará en el mensaje o en la lista.
            } // Finaliza el bloque o método que se estaba ejecutando.

        } catch (IllegalArgumentException | IllegalStateException ex) { // Captura errores al seleccionar o consultar el registro.

            // Muestra un mensaje si ocurre un problema con el registro.
            JOptionPane.showMessageDialog(this, // Comienza a mostrar una ventana de mensaje de error.
                    ex.getMessage(), // Utiliza el mensaje del error que ocurrió.
                    "Error al seleccionar superheroe", // Establece el título de la ventana de aviso.
                    JOptionPane.ERROR_MESSAGE); // Indica que el mensaje tendrá el icono de error.
        } // Finaliza el bloque o método que se estaba ejecutando.
    } // Finaliza el bloque o método que se estaba ejecutando.


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked") // Evita advertencias relacionadas con operaciones de tipos genéricos.
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() { // Inicia el método generado por NetBeans para construir el formulario.

        jScrollPane1 = new javax.swing.JScrollPane(); // Crea el componente visual correspondiente a primer panel de desplazamiento.
        jTable1 = new javax.swing.JTable(); // Crea el componente visual correspondiente a primera tabla auxiliar del diseño.
        jScrollPane2 = new javax.swing.JScrollPane(); // Crea el componente visual correspondiente a segundo panel de desplazamiento.
        jTable2 = new javax.swing.JTable(); // Crea el componente visual correspondiente a segunda tabla auxiliar del diseño.
        cmbTipoHeroe = new javax.swing.JComboBox<>(); // Crea el componente visual correspondiente a selección del tipo de héroe.
        cmbEstado = new javax.swing.JComboBox<>(); // Crea el componente visual correspondiente a selección del estado del héroe.
        jLabel1 = new javax.swing.JLabel(); // Crea el componente visual correspondiente a jLabel1.
        jLabel2 = new javax.swing.JLabel(); // Crea el componente visual correspondiente a jLabel2.
        lblCaracteristica = new javax.swing.JLabel(); // Crea el componente visual correspondiente a nombre de la característica específica.
        cmbCaracteristica = new javax.swing.JComboBox<>(); // Crea el componente visual correspondiente a selección de la característica particular.
        jLabel5 = new javax.swing.JLabel(); // Crea el componente visual correspondiente a jLabel5.
        jLabel6 = new javax.swing.JLabel(); // Crea el componente visual correspondiente a jLabel6.
        lblCantidadControl = new javax.swing.JLabel(); // Crea el componente visual correspondiente a nombre del campo de cantidad o control.
        jLabel9 = new javax.swing.JLabel(); // Crea el componente visual correspondiente a jLabel9.
        txtNombreHeroico = new javax.swing.JTextField(); // Crea el componente visual correspondiente a nombre heroico.
        txtNombreReal = new javax.swing.JTextField(); // Crea el componente visual correspondiente a nombre real.
        txtSalario = new javax.swing.JTextField(); // Crea el componente visual correspondiente a salario mensual.
        txtValorCaracteristica = new javax.swing.JTextField(); // Crea el componente visual correspondiente a cantidad o nivel de control.
        jScrollPane3 = new javax.swing.JScrollPane(); // Crea el componente visual correspondiente a panel con desplazamiento de la tabla principal.
        tblSuperheroes = new javax.swing.JTable(); // Crea el componente visual correspondiente a tabla principal de superhéroes.
        btnNuevo = new javax.swing.JButton(); // Crea el componente visual correspondiente a acción de limpiar el formulario.
        btnAgregar = new javax.swing.JButton(); // Crea el componente visual correspondiente a acción de registrar un héroe.
        btnActualizar = new javax.swing.JButton(); // Crea el componente visual correspondiente a acción de modificar un héroe.
        btnCambiarEstado = new javax.swing.JButton(); // Crea el componente visual correspondiente a acción de cambiar el estado.
        btnEliminar = new javax.swing.JButton(); // Crea el componente visual correspondiente a acción de borrar un registro.
        btnGuardarArchivo = new javax.swing.JButton(); // Crea el componente visual correspondiente a acción de guardar los datos.
        btnCargarArchivo = new javax.swing.JButton(); // Crea el componente visual correspondiente a acción de recuperar datos.
        btnVolver = new javax.swing.JButton(); // Crea el componente visual correspondiente a acción de regresar al menú principal.
        lblIdHeroeValor = new javax.swing.JLabel(); // Crea el componente visual correspondiente a identificador automático del héroe.

        jTable1.setModel(new javax.swing.table.DefaultTableModel( // Asigna el modelo que define los valores o columnas de este control.
            new Object [][] { // Define las filas iniciales del modelo de la tabla.
                {null, null, null, null}, // Incluye una fila inicial con celdas sin datos.
                {null, null, null, null}, // Incluye una fila inicial con celdas sin datos.
                {null, null, null, null}, // Incluye una fila inicial con celdas sin datos.
                {null, null, null, null} // Incluye una fila inicial con celdas sin datos.
            }, // Cierra la llamada o estructura de datos que se estaba construyendo.
            new String [] { // Define los textos que se mostrarán como opciones o encabezados.
                "Title 1", "Title 2", "Title 3", "Title 4" // Agrega el texto que se mostrará en el mensaje o en la lista.
            } // Finaliza el bloque o método que se estaba ejecutando.
        )); // Cierra la llamada o estructura de datos que se estaba construyendo.
        jScrollPane1.setViewportView(jTable1); // Muestra el control indicado dentro de un panel con desplazamiento.

        jTable2.setModel(new javax.swing.table.DefaultTableModel( // Asigna el modelo que define los valores o columnas de este control.
            new Object [][] { // Define las filas iniciales del modelo de la tabla.
                {null, null, null, null}, // Incluye una fila inicial con celdas sin datos.
                {null, null, null, null}, // Incluye una fila inicial con celdas sin datos.
                {null, null, null, null}, // Incluye una fila inicial con celdas sin datos.
                {null, null, null, null} // Incluye una fila inicial con celdas sin datos.
            }, // Cierra la llamada o estructura de datos que se estaba construyendo.
            new String [] { // Define los textos que se mostrarán como opciones o encabezados.
                "Title 1", "Title 2", "Title 3", "Title 4" // Agrega el texto que se mostrará en el mensaje o en la lista.
            } // Finaliza el bloque o método que se estaba ejecutando.
        )); // Cierra la llamada o estructura de datos que se estaba construyendo.
        jScrollPane2.setViewportView(jTable2); // Muestra el control indicado dentro de un panel con desplazamiento.

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE); // Configura el cierre completo de la aplicación al cerrar esta ventana.

        cmbTipoHeroe.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tecnológico", "Mutante", "Mágico" })); // Carga las tres opciones de tipo de héroe en el desplegable.
        cmbTipoHeroe.addActionListener(this::cmbTipoHeroeActionPerformed); // Conecta el control con el método que atenderá su acción.

        cmbEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Disponible", "En misión", "Recuperación" })); // Carga los estados permitidos para los superhéroes.

        jLabel1.setText("Tipo de heroe:"); // Asigna el texto que mostrará este componente.

        jLabel2.setText("Estado"); // Asigna el texto que mostrará este componente.

        lblCaracteristica.setText("Nivel"); // Establece el texto visible del control de nombre de la característica específica.

        cmbCaracteristica.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Básico", "Intermedio ", "Avanzado ", " " })); // Establece el modelo inicial de características antes de actualizarlo.
        cmbCaracteristica.addActionListener(this::cmbCaracteristicaActionPerformed); // Conecta el control con el método que atenderá su acción.

        jLabel5.setText("Nombre heroico"); // Asigna el texto que mostrará este componente.

        jLabel6.setText("Nombre Real "); // Asigna el texto que mostrará este componente.

        lblCantidadControl.setText("Cantidad / Control "); // Establece el texto visible del control de nombre del campo de cantidad o control.

        jLabel9.setText("Salario Mensual ($):"); // Asigna el texto que mostrará este componente.

        txtSalario.addActionListener(this::txtSalarioActionPerformed); // Conecta el control con el método que atenderá su acción.

        tblSuperheroes.setModel(new javax.swing.table.DefaultTableModel( // Comienza a definir las columnas y filas del modelo de tblSuperheroes.
            new Object [][] { // Define las filas iniciales del modelo de la tabla.
                {null, null, null, null, null, null, null}, // Incluye una fila inicial con celdas sin datos.
                {null, null, null, null, null, null, null}, // Incluye una fila inicial con celdas sin datos.
                {null, null, null, null, null, null, null}, // Incluye una fila inicial con celdas sin datos.
                {null, null, null, null, null, null, null}, // Incluye una fila inicial con celdas sin datos.
                {null, null, null, null, null, null, null}, // Incluye una fila inicial con celdas sin datos.
                {null, null, null, null, null, null, null}, // Incluye una fila inicial con celdas sin datos.
                {null, null, null, null, null, null, null} // Incluye una fila inicial con celdas sin datos.
            }, // Cierra la llamada o estructura de datos que se estaba construyendo.
            new String [] { // Define los textos que se mostrarán como opciones o encabezados.
                "ID", "Nombre heroico ", "Nombre real", "Tipo", "Estado", "Salario", "Bonificación " // Define los siete títulos visibles de las columnas de la tabla.
            } // Finaliza el bloque o método que se estaba ejecutando.
        ) { // Abre una versión personalizada del modelo que controla la edición de columnas.
            boolean[] canEdit = new boolean [] { // Declara cuáles columnas se pueden editar según el modelo.
                true, true, true, false, false, false, false // Permite editar las tres primeras columnas y bloquea las restantes.
            }; // Cierra la llamada o estructura de datos que se estaba construyendo.

            public boolean isCellEditable(int rowIndex, int columnIndex) { // Consulta si la columna indicada admite edición.
                return canEdit [columnIndex]; // Devuelve el permiso de edición de la columna consultada.
            } // Finaliza el bloque o método que se estaba ejecutando.
        }); // Cierra la llamada o estructura de datos que se estaba construyendo.
        tblSuperheroes.addMouseListener(new java.awt.event.MouseAdapter() { // Registra el detector de clics del ratón en la tabla.
            public void mouseClicked(java.awt.event.MouseEvent evt) { // Se ejecuta cuando el usuario hace clic en la tabla.
                tblSuperheroesMouseClicked(evt); // Llama al método del evento de clic sobre un superhéroe.
            } // Finaliza el bloque o método que se estaba ejecutando.
        }); // Cierra la llamada o estructura de datos que se estaba construyendo.
        jScrollPane3.setViewportView(tblSuperheroes); // Coloca la tabla dentro de su panel desplazable.

        btnNuevo.setText("Nuevo"); // Establece el texto visible del control de acción de limpiar el formulario.
        btnNuevo.addActionListener(this::btnNuevoActionPerformed); // Conecta el control con el método que atenderá su acción.

        btnAgregar.setText("Agregar"); // Establece el texto visible del control de acción de registrar un héroe.
        btnAgregar.addActionListener(this::btnAgregarActionPerformed); // Conecta el control con el método que atenderá su acción.

        btnActualizar.setText("Actualizar"); // Establece el texto visible del control de acción de modificar un héroe.
        btnActualizar.addActionListener(this::btnActualizarActionPerformed); // Conecta el control con el método que atenderá su acción.

        btnCambiarEstado.setText("\tCambiar estado"); // Establece el texto visible del control de acción de cambiar el estado.
        btnCambiarEstado.addActionListener(this::btnCambiarEstadoActionPerformed); // Conecta el control con el método que atenderá su acción.

        btnEliminar.setText("Eliminar"); // Establece el texto visible del control de acción de borrar un registro.
        btnEliminar.addActionListener(this::btnEliminarActionPerformed); // Conecta el control con el método que atenderá su acción.

        btnGuardarArchivo.setText("Guardar "); // Establece el texto visible del control de acción de guardar los datos.
        btnGuardarArchivo.addActionListener(this::btnGuardarArchivoActionPerformed); // Conecta el control con el método que atenderá su acción.

        btnCargarArchivo.setText("Cargar "); // Establece el texto visible del control de acción de recuperar datos.
        btnCargarArchivo.addActionListener(this::btnCargarArchivoActionPerformed); // Conecta el control con el método que atenderá su acción.

        btnVolver.setText("Volver"); // Establece el texto visible del control de acción de regresar al menú principal.
        btnVolver.addActionListener(this::btnVolverActionPerformed); // Conecta el control con el método que atenderá su acción.

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane()); // Crea el organizador visual GroupLayout para el formulario.
        getContentPane().setLayout(layout); // Aplica el GroupLayout al contenido de la ventana.
        layout.setHorizontalGroup( // Comienza a organizar los componentes de forma horizontal.
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Alinea los grupos horizontales desde su borde izquierdo.
            .addGroup(layout.createSequentialGroup() // Crea un grupo que coloca los controles uno después de otro.
                .addGap(43, 43, 43) // Deja la separación indicada entre los elementos del diseño.
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Crea un grupo que alinea varios controles en una misma dirección.
                    .addGroup(layout.createSequentialGroup() // Crea un grupo que coloca los controles uno después de otro.
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Crea un grupo que alinea varios controles en una misma dirección.
                            .addComponent(jLabel1) // Coloca el control de jLabel1 en el grupo del diseño.
                            .addComponent(lblCaracteristica) // Coloca el control de nombre de la característica específica en el grupo del diseño.
                            .addComponent(jLabel2) // Coloca el control de jLabel2 en el grupo del diseño.
                            .addComponent(jLabel6) // Coloca el control de jLabel6 en el grupo del diseño.
                            .addComponent(jLabel9) // Coloca el control de jLabel9 en el grupo del diseño.
                            .addComponent(jLabel5) // Coloca el control de jLabel5 en el grupo del diseño.
                            .addComponent(lblCantidadControl)) // Coloca el control de nombre del campo de cantidad o control en el grupo del diseño.
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED) // Deja una separación preferida entre los controles.
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Crea un grupo que alinea varios controles en una misma dirección.
                            .addGroup(layout.createSequentialGroup() // Crea un grupo que coloca los controles uno después de otro.
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false) // Crea un grupo que alinea varios controles en una misma dirección.
                                    .addComponent(txtNombreReal, javax.swing.GroupLayout.Alignment.LEADING) // Coloca el control de nombre real en el grupo del diseño.
                                    .addComponent(cmbTipoHeroe, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE) // Coloca el control de selección del tipo de héroe en el grupo del diseño.
                                    .addComponent(cmbCaracteristica, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE) // Coloca el control de selección de la característica particular en el grupo del diseño.
                                    .addComponent(cmbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca el control de selección del estado del héroe en el grupo del diseño.
                                    .addComponent(txtNombreHeroico, javax.swing.GroupLayout.Alignment.LEADING) // Coloca el control de nombre heroico en el grupo del diseño.
                                    .addComponent(lblIdHeroeValor, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)) // Coloca el control de identificador automático del héroe en el grupo del diseño.
                                .addGap(18, 18, 18) // Deja la separación indicada entre los elementos del diseño.
                                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 482, Short.MAX_VALUE)) // Coloca el control de panel con desplazamiento de la tabla principal en el grupo del diseño.
                            .addGroup(layout.createSequentialGroup() // Crea un grupo que coloca los controles uno después de otro.
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING) // Crea un grupo que alinea varios controles en una misma dirección.
                                    .addComponent(txtSalario, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca el control de salario mensual en el grupo del diseño.
                                    .addComponent(txtValorCaracteristica, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)) // Coloca el control de cantidad o nivel de control en el grupo del diseño.
                                .addContainerGap()))) // Deja espacio en el borde del contenedor con los límites indicados.
                    .addGroup(layout.createSequentialGroup() // Crea un grupo que coloca los controles uno después de otro.
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Crea un grupo que alinea varios controles en una misma dirección.
                            .addGroup(layout.createSequentialGroup() // Crea un grupo que coloca los controles uno después de otro.
                                .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca el control de acción de borrar un registro en el grupo del diseño.
                                .addGap(18, 18, 18) // Deja la separación indicada entre los elementos del diseño.
                                .addComponent(btnGuardarArchivo, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca el control de acción de guardar los datos en el grupo del diseño.
                                .addGap(18, 18, 18) // Deja la separación indicada entre los elementos del diseño.
                                .addComponent(btnCargarArchivo, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca el control de acción de recuperar datos en el grupo del diseño.
                                .addGap(18, 18, 18) // Deja la separación indicada entre los elementos del diseño.
                                .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)) // Coloca el control de acción de regresar al menú principal en el grupo del diseño.
                            .addGroup(layout.createSequentialGroup() // Crea un grupo que coloca los controles uno después de otro.
                                .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca el control de acción de limpiar el formulario en el grupo del diseño.
                                .addGap(18, 18, 18) // Deja la separación indicada entre los elementos del diseño.
                                .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca el control de acción de registrar un héroe en el grupo del diseño.
                                .addGap(18, 18, 18) // Deja la separación indicada entre los elementos del diseño.
                                .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca el control de acción de modificar un héroe en el grupo del diseño.
                                .addGap(18, 18, 18) // Deja la separación indicada entre los elementos del diseño.
                                .addComponent(btnCambiarEstado))) // Coloca el control de acción de cambiar el estado en el grupo del diseño.
                        .addGap(0, 0, Short.MAX_VALUE)))) // Deja la separación indicada entre los elementos del diseño.
        ); // Finaliza la definición del grupo horizontal.
        layout.setVerticalGroup( // Comienza a organizar verticalmente los controles.
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Alinea los componentes según su inicio vertical.
            .addGroup(layout.createSequentialGroup() // Crea un grupo que coloca los controles uno después de otro.
                .addGap(19, 19, 19) // Deja la separación indicada entre los elementos del diseño.
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // Crea un grupo que alinea varios controles en una misma dirección.
                    .addGroup(layout.createSequentialGroup() // Crea un grupo que coloca los controles uno después de otro.
                        .addComponent(lblIdHeroeValor, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca el control de identificador automático del héroe en el grupo del diseño.
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED) // Deja una separación preferida entre los controles.
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Crea un grupo que alinea varios controles en una misma dirección.
                            .addComponent(txtNombreHeroico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca el control de nombre heroico en el grupo del diseño.
                            .addComponent(jLabel5)) // Coloca el control de jLabel5 en el grupo del diseño.
                        .addGap(19, 19, 19) // Deja la separación indicada entre los elementos del diseño.
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Crea un grupo que alinea varios controles en una misma dirección.
                            .addComponent(jLabel6) // Coloca el control de jLabel6 en el grupo del diseño.
                            .addComponent(txtNombreReal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)) // Coloca el control de nombre real en el grupo del diseño.
                        .addGap(18, 18, 18) // Deja la separación indicada entre los elementos del diseño.
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Crea un grupo que alinea varios controles en una misma dirección.
                            .addComponent(jLabel1) // Coloca el control de jLabel1 en el grupo del diseño.
                            .addComponent(cmbTipoHeroe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)) // Coloca el control de selección del tipo de héroe en el grupo del diseño.
                        .addGap(21, 21, 21) // Deja la separación indicada entre los elementos del diseño.
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Crea un grupo que alinea varios controles en una misma dirección.
                            .addComponent(cmbCaracteristica, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE) // Coloca el control de selección de la característica particular en el grupo del diseño.
                            .addComponent(lblCaracteristica)) // Coloca el control de nombre de la característica específica en el grupo del diseño.
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED) // Deja una separación preferida entre los controles.
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Crea un grupo que alinea varios controles en una misma dirección.
                            .addComponent(jLabel2) // Coloca el control de jLabel2 en el grupo del diseño.
                            .addComponent(cmbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))) // Coloca el control de selección del estado del héroe en el grupo del diseño.
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)) // Coloca el control de panel con desplazamiento de la tabla principal en el grupo del diseño.
                .addGap(6, 6, 6) // Deja la separación indicada entre los elementos del diseño.
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Crea un grupo que alinea varios controles en una misma dirección.
                    .addComponent(jLabel9) // Coloca el control de jLabel9 en el grupo del diseño.
                    .addComponent(txtSalario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)) // Coloca el control de salario mensual en el grupo del diseño.
                .addGap(15, 15, 15) // Deja la separación indicada entre los elementos del diseño.
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Crea un grupo que alinea varios controles en una misma dirección.
                    .addComponent(lblCantidadControl) // Coloca el control de nombre del campo de cantidad o control en el grupo del diseño.
                    .addComponent(txtValorCaracteristica, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)) // Coloca el control de cantidad o nivel de control en el grupo del diseño.
                .addGap(18, 18, 18) // Deja la separación indicada entre los elementos del diseño.
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Crea un grupo que alinea varios controles en una misma dirección.
                    .addComponent(btnNuevo) // Coloca el control de acción de limpiar el formulario en el grupo del diseño.
                    .addComponent(btnAgregar) // Coloca el control de acción de registrar un héroe en el grupo del diseño.
                    .addComponent(btnActualizar) // Coloca el control de acción de modificar un héroe en el grupo del diseño.
                    .addComponent(btnCambiarEstado)) // Coloca el control de acción de cambiar el estado en el grupo del diseño.
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED) // Deja una separación preferida entre los controles.
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Crea un grupo que alinea varios controles en una misma dirección.
                    .addComponent(btnEliminar) // Coloca el control de acción de borrar un registro en el grupo del diseño.
                    .addComponent(btnGuardarArchivo) // Coloca el control de acción de guardar los datos en el grupo del diseño.
                    .addComponent(btnCargarArchivo) // Coloca el control de acción de recuperar datos en el grupo del diseño.
                    .addComponent(btnVolver)) // Coloca el control de acción de regresar al menú principal en el grupo del diseño.
                .addContainerGap(59, Short.MAX_VALUE)) // Deja espacio en el borde del contenedor con los límites indicados.
        ); // Cierra la llamada o estructura de datos que se estaba construyendo.

        pack(); // Ajusta la ventana al tamaño preferido de sus controles.
    }// </editor-fold>//GEN-END:initComponents

    private void txtSalarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSalarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSalarioActionPerformed

    private void cmbCaracteristicaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbCaracteristicaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbCaracteristicaActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        // Limpia el formulario para registrar un nuevo heroe.
        limpiarFormulario(); // Limpia el formulario al presionar el botón Nuevo.
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void cmbTipoHeroeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTipoHeroeActionPerformed
        // Actualiza los campos cuando cambia el tipo de heroe.
        actualizarCamposTipoHeroe(); // Reconfigura los campos cuando el usuario cambia el tipo de héroe.
    }//GEN-LAST:event_cmbTipoHeroeActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        
        // Intenta registrar el superheroe.
        try { // Intenta ejecutar este bloque para poder controlar los errores.

            // Crea el objeto con los datos del formulario.
            Superheroe heroe = crearSuperheroeDesdeFormulario(); // Construye el héroe a partir de los datos escritos y seleccionados.

            // Registra el heroe en la lista correspondiente.
            DatosSistema.agregarSuperheroe(heroe); // Registra el nuevo héroe en la lista correspondiente.

            // Muestra el identificador generado automaticamente.
            lblIdHeroeValor.setText(heroe.getIdHeroe()); // Muestra el ID que se generó al crear al héroe.

            // Actualiza la tabla con el nuevo registro.
            cargarTablaSuperheroes(); // Actualiza las filas visibles de la tabla.

            // Confirma que el registro fue realizado.
            JOptionPane.showMessageDialog(this, // Comienza a mostrar el mensaje de registro exitoso.
                    "Superheroe registrado correctamente.\n" // Informa que el superhéroe se registró correctamente.
                    + "Identificador: " + heroe.getIdHeroe()); // Incluye en el mensaje el ID del héroe recién creado.
            
            // Limpia el formulario despues de registrar el superheroe.
            limpiarFormulario(); // Limpia los campos después de efectuar el registro.

        }        // Muestra el mensaje especifico del dato incorrecto.
        catch (IllegalArgumentException ex) { // Captura una excepción para mostrar el error sin cerrar el formulario.

            JOptionPane.showMessageDialog(this, // Abre una ventana para comunicar el resultado o un error al usuario.
                    ex.getMessage(), // Agrega al aviso el motivo concreto de la excepción capturada.
                    "Error al registrar", // Establece el título o el texto del mensaje de error.
                    JOptionPane.ERROR_MESSAGE); // Selecciona el icono de error para el mensaje.
        } // Finaliza el bloque o método que se estaba ejecutando.

    }//GEN-LAST:event_btnAgregarActionPerformed

    private void tblSuperheroesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblSuperheroesMouseClicked
        // Muestra los datos del superheroe seleccionado.
        mostrarSuperheroeSeleccionado(); // Muestra en el formulario los datos de la fila que se seleccionó.
    }//GEN-LAST:event_tblSuperheroesMouseClicked

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
    
        // Intenta actualizar el superheroe seleccionado.
        try { // Intenta ejecutar este bloque para poder controlar los errores.

            // Obtiene el identificador original.
            String id = obtenerIdSeleccionado(); // Obtiene el ID del héroe que se desea actualizar.

            // Crea el objeto con los datos actualizados.
            Superheroe actualizado = // Declara la referencia del objeto con los datos modificados.
                    crearSuperheroeDesdeFormulario(id); // Construye el nuevo objeto conservando el ID original.

            // Actualiza el registro en el sistema.
            DatosSistema.actualizarSuperheroe(actualizado); // Reemplaza en las listas el objeto anterior por el actualizado.

            // Refresca la tabla y limpia los campos.
            cargarTablaSuperheroes(); // Vuelve a cargar los registros en la tabla.
            limpiarFormulario(); // Deja los campos preparados para otra operación.

            JOptionPane.showMessageDialog(this, // Comienza a mostrar la confirmación de la actualización.
                    "Superheroe actualizado correctamente.\n" // Indica que los datos se actualizaron correctamente.
                    + "Identificador: " + id); // Incluye el ID conservado en el mensaje.
        } // Finaliza el bloque o método que se estaba ejecutando.

             // Muestra el mensaje especifico del dato incorrecto.
        catch (IllegalArgumentException ex) { // Captura una excepción para mostrar el error sin cerrar el formulario.

            JOptionPane.showMessageDialog(this, // Abre una ventana para comunicar el resultado o un error al usuario.
                    ex.getMessage(), // Agrega al aviso el motivo concreto de la excepción capturada.
                    "Error al actualizar", // Establece el título o el texto del mensaje de error.
                    JOptionPane.ERROR_MESSAGE); // Selecciona el icono de error para el mensaje.
        }    // Finaliza el bloque o método que se estaba ejecutando.

    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnCambiarEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCambiarEstadoActionPerformed
        
        // Intenta cambiar el estado del superheroe.
        try { // Intenta ejecutar este bloque para poder controlar los errores.

            // Obtiene el ID de la fila seleccionada.
            String id = obtenerIdSeleccionado(); // Recupera el ID del héroe seleccionado.

            // Busca el superheroe registrado.
            Superheroe heroe = DatosSistema.buscarSuperheroe(id); // Busca en el sistema al héroe correspondiente.

            if (heroe == null) { // Verifica que el registro exista antes de cambiar su estado.
                throw new IllegalArgumentException( // Genera una excepción para informar que los datos o la operación no son válidos.
                        "No se encontro el superheroe."); // Explica al usuario que no se encontró o completó la operación.
            } // Finaliza el bloque o método que se estaba ejecutando.

            // Obtiene el nuevo estado seleccionado.
            String nuevoEstado = // Declara una variable para almacenar el estado elegido.
                    (String) cmbEstado.getSelectedItem(); // Recupera el nuevo estado del cuadro desplegable.

            // Actualiza solamente el estado.
            heroe.setEstado(nuevoEstado); // Llama al setter para actualizar únicamente el estado del héroe.

            // Refresca los datos de la tabla.
            cargarTablaSuperheroes(); // Actualiza la tabla después del cambio.
            limpiarFormulario(); // Limpia los campos del formulario.

            JOptionPane.showMessageDialog(this, // Comienza a mostrar el mensaje de cambio de estado.
                    "Estado actualizado correctamente.\n" // Confirma que el estado fue actualizado.
                    + "Nuevo estado: " + nuevoEstado); // Muestra cuál es el nuevo estado.

        } catch (IllegalArgumentException ex) { // Captura una excepción para mostrar el error sin cerrar el formulario.

            // Informa si el ID o el estado no son validos.
            JOptionPane.showMessageDialog(this, // Abre una ventana para comunicar el resultado o un error al usuario.
                    ex.getMessage(), // Agrega al aviso el motivo concreto de la excepción capturada.
                    "Error al cambiar estado", // Establece el título o el texto del mensaje de error.
                    JOptionPane.ERROR_MESSAGE); // Selecciona el icono de error para el mensaje.
        } // Finaliza el bloque o método que se estaba ejecutando.

    }//GEN-LAST:event_btnCambiarEstadoActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        
       
        // Intenta eliminar el superheroe seleccionado.
        try { // Intenta ejecutar este bloque para poder controlar los errores.

            // Obtiene el identificador del superheroe.
            String id = obtenerIdSeleccionado(); // Obtiene el ID seleccionado para eliminar.

            // Busca el superheroe en el sistema.
            Superheroe heroe = DatosSistema.buscarSuperheroe(id); // Busca el objeto del héroe que desea eliminar.

            if (heroe == null) { // Comprueba que el héroe todavía esté registrado.
                throw new IllegalArgumentException( // Genera una excepción para informar que los datos o la operación no son válidos.
                        "No se encontro el superheroe seleccionado."); // Explica al usuario que no se encontró o completó la operación.
            } // Finaliza el bloque o método que se estaba ejecutando.

            // Solicita confirmacion antes de eliminar.
            int confirmacion = JOptionPane.showConfirmDialog( // Comienza un cuadro de confirmación antes de borrar.
                    this, // Indica que el mensaje pertenece a esta ventana.
                    "¿Desea eliminar al superheroe " // Pregunta si desea eliminar al superhéroe indicado.
                    + heroe.getNombreHeroico() + "?", // Agrega el nombre heroico al mensaje de confirmación.
                    "Confirmar eliminacion", // Establece el título de la ventana de confirmación.
                    JOptionPane.YES_NO_OPTION, // Ofrece las opciones Sí y No para confirmar.
                    JOptionPane.WARNING_MESSAGE); // Muestra un icono de advertencia.

            // Cancela la operacion si el usuario no confirma.
            if (confirmacion != JOptionPane.YES_OPTION) { // Comprueba si el usuario confirmó la eliminación.
                return; // Cancela la operación sin eliminar al héroe.
            } // Finaliza el bloque o método que se estaba ejecutando.

            // Elimina el superheroe de las listas del sistema.
            DatosSistema.eliminarSuperheroe(heroe); // Elimina al héroe de las listas del sistema y de los equipos en memoria.

            // Actualiza la tabla y limpia el formulario.
            cargarTablaSuperheroes(); // Actualiza la tabla para reflejar la eliminación.
            limpiarFormulario(); // Limpia los campos del formulario.

            // Guarda la eliminacion en los archivos TXT.
            try { // Intenta guardar la eliminación en los archivos TXT.

                ArchivoSuperheroes.guardar(); // Guarda los tres archivos actualizados de superhéroes.

                JOptionPane.showMessageDialog(this, // Comienza a mostrar la confirmación de eliminación.
                        "Superheroe eliminado correctamente."); // Indica que el héroe se eliminó correctamente.

            } catch (IOException ex) { // Captura los errores ocurridos al guardar la eliminación.

                // Advierte si no se pudo guardar la eliminacion.
                JOptionPane.showMessageDialog(this, // Comienza a mostrar el aviso del fallo al guardar.
                        "El superheroe fue eliminado de la lista, " // Indica que la eliminación se efectuó en memoria.
                        + "pero no se pudo guardar el cambio.\n" // Advierte que el cambio no quedó registrado en los archivos.
                        + "Al cargar los archivos podria aparecer nuevamente.\n" // Explica que el héroe podría reaparecer después de cargar.
                        + ex.getMessage(), // Agrega el detalle técnico del problema a la advertencia.
                        "Error al guardar la eliminacion", // Establece el título del aviso.
                        JOptionPane.ERROR_MESSAGE); // Muestra el icono de error.
            } // Finaliza el bloque o método que se estaba ejecutando.

        } catch (IllegalArgumentException ex) { // Captura problemas relacionados con la selección o el héroe.

            // Informa si no existe una seleccion valida.
            JOptionPane.showMessageDialog(this, // Abre una ventana para comunicar el resultado o un error al usuario.
                    ex.getMessage(), // Agrega al aviso el motivo concreto de la excepción capturada.
                    "Error al eliminar", // Establece el título o el texto del mensaje de error.
                    JOptionPane.ERROR_MESSAGE); // Selecciona el icono de error para el mensaje.
        } // Finaliza el bloque o método que se estaba ejecutando.

    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnGuardarArchivoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarArchivoActionPerformed
        
        // Intenta guardar los superheroes en los archivos TXT.
        try { // Intenta ejecutar este bloque para poder controlar los errores.

            // Solicita confirmacion antes de guardar.
            int opcion = JOptionPane.showConfirmDialog(this, // Abre una ventana que pide confirmar la operación al usuario.
                    "¿Desea guardar el registro?", // Agrega el texto que se mostrará en el mensaje o en la lista.
                    "Confirmar guardado", // Establece el título de la ventana de confirmación.
                    JOptionPane.YES_NO_OPTION); // Incluye los botones de confirmación Sí y No.

            if (opcion != JOptionPane.YES_OPTION) { // Comprueba si el usuario decidió cancelar la operación.
                return; // Cancela el guardado cuando el usuario no confirma la operación.
            } // Finaliza el bloque o método que se estaba ejecutando.

            // Guarda los tres tipos de superheroes.
            ArchivoSuperheroes.guardar(); // Guarda los tres archivos TXT de superhéroes.

            JOptionPane.showMessageDialog(this, // Abre una ventana para comunicar el resultado o un error al usuario.
                    "Superheroes guardados correctamente."); // Incorpora al mensaje el resultado de la operación.

        } catch (IOException ex) { // Captura una excepción para mostrar el error sin cerrar el formulario.

            // Controla los errores de escritura.
            JOptionPane.showMessageDialog(this, // Abre una ventana para comunicar el resultado o un error al usuario.
                    "No se pudieron guardar los archivos.\n" // Explica al usuario que no se encontró o completó la operación.
                    + ex.getMessage(), // Agrega al aviso el motivo concreto de la excepción capturada.
                    "Error al guardar", // Establece el título o el texto del mensaje de error.
                    JOptionPane.ERROR_MESSAGE); // Selecciona el icono de error para el mensaje.
        } // Finaliza el bloque o método que se estaba ejecutando.

    }//GEN-LAST:event_btnGuardarArchivoActionPerformed

    private void btnCargarArchivoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCargarArchivoActionPerformed
        
        // Intenta recuperar los superheroes desde los archivos TXT.
        try { // Intenta ejecutar este bloque para poder controlar los errores.

            // Advierte que los registros actuales seran reemplazados.
            int opcion = JOptionPane.showConfirmDialog(this, // Abre una ventana que pide confirmar la operación al usuario.
                    "¿Desea cargar los superheroes guardados?\n" // Agrega el texto que se mostrará en el mensaje o en la lista.
                    + "Los registros actuales seran reemplazados.", // Agrega el texto que se mostrará en el mensaje o en la lista.
                    "Confirmar carga", // Establece el título de la ventana de confirmación.
                    JOptionPane.YES_NO_OPTION, // Incluye los botones de confirmación Sí y No.
                    JOptionPane.WARNING_MESSAGE); // Selecciona el icono de advertencia.

            if (opcion != JOptionPane.YES_OPTION) { // Comprueba si el usuario decidió cancelar la operación.
                return; // Cancela la carga cuando el usuario no confirma la operación.
            } // Finaliza el bloque o método que se estaba ejecutando.

            // Recupera los superheroes desde los archivos.
            ArchivoSuperheroes.cargar(); // Recupera los héroes almacenados en sus archivos.

            // Actualiza la tabla y limpia el formulario.
            cargarTablaSuperheroes(); // Actualiza la tabla con los héroes cargados.
            limpiarFormulario(); // Limpia el formulario después de cargar.

            JOptionPane.showMessageDialog(this, // Abre una ventana para comunicar el resultado o un error al usuario.
                    "Superheroes cargados correctamente."); // Incorpora al mensaje el resultado de la operación.

        } catch (IOException | IllegalArgumentException ex) { // Captura una excepción para mostrar el error sin cerrar el formulario.

            // Controla errores de lectura y datos incorrectos.
            JOptionPane.showMessageDialog(this, // Abre una ventana para comunicar el resultado o un error al usuario.
                    "No se pudieron cargar los superheroes.\n" // Explica al usuario que no se encontró o completó la operación.
                    + ex.getMessage(), // Agrega al aviso el motivo concreto de la excepción capturada.
                    "Error al cargar", // Establece el título o el texto del mensaje de error.
                    JOptionPane.ERROR_MESSAGE); // Selecciona el icono de error para el mensaje.
        } // Finaliza el bloque o método que se estaba ejecutando.

    }//GEN-LAST:event_btnCargarArchivoActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        
        // Abre nuevamente la ventana principal.
        FrmPrincipal principal = new FrmPrincipal(); // Crea la ventana principal a la que se regresará.
        principal.setVisible(true); // Hace visible nuevamente el menú principal.

        // Cierra solamente la ventana actual.
        dispose(); // Cierra únicamente la ventana de superhéroes.

    }//GEN-LAST:event_btnVolverActionPerformed

    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) { // Método principal que permite ejecutar directamente este formulario.
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try { // Intenta establecer una apariencia visual para la aplicación.
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) { // Recorre los estilos de apariencia disponibles en el sistema.
                if ("Nimbus".equals(info.getName())) { // Comprueba si encontró el estilo Nimbus.
                    javax.swing.UIManager.setLookAndFeel(info.getClassName()); // Aplica Nimbus como estilo visual de Swing.
                    break; // Detiene la búsqueda cuando encuentra el estilo Nimbus.
                } // Finaliza el bloque o método que se estaba ejecutando.
            } // Finaliza el bloque o método que se estaba ejecutando.
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) { // Captura problemas al aplicar el estilo visual.
            logger.log(java.util.logging.Level.SEVERE, null, ex); // Registra el error ocurrido al configurar la apariencia.
        } // Finaliza el bloque o método que se estaba ejecutando.
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrmSuperheroes().setVisible(true)); // Solicita al hilo gráfico de Swing que cree y muestre la ventana.
    } // Finaliza el bloque o método que se estaba ejecutando.

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar; // Declara el componente de Swing utilizado para acción de modificar un héroe.
    private javax.swing.JButton btnAgregar; // Declara el componente de Swing utilizado para acción de registrar un héroe.
    private javax.swing.JButton btnCambiarEstado; // Declara el componente de Swing utilizado para acción de cambiar el estado.
    private javax.swing.JButton btnCargarArchivo; // Declara el componente de Swing utilizado para acción de recuperar datos.
    private javax.swing.JButton btnEliminar; // Declara el componente de Swing utilizado para acción de borrar un registro.
    private javax.swing.JButton btnGuardarArchivo; // Declara el componente de Swing utilizado para acción de guardar los datos.
    private javax.swing.JButton btnNuevo; // Declara el componente de Swing utilizado para acción de limpiar el formulario.
    private javax.swing.JButton btnVolver; // Declara el componente de Swing utilizado para acción de regresar al menú principal.
    private javax.swing.JComboBox<String> cmbCaracteristica; // Declara el componente de Swing utilizado para selección de la característica particular.
    private javax.swing.JComboBox<String> cmbEstado; // Declara el componente de Swing utilizado para selección del estado del héroe.
    private javax.swing.JComboBox<String> cmbTipoHeroe; // Declara el componente de Swing utilizado para selección del tipo de héroe.
    private javax.swing.JLabel jLabel1; // Declara el componente de Swing utilizado para jLabel1.
    private javax.swing.JLabel jLabel2; // Declara el componente de Swing utilizado para jLabel2.
    private javax.swing.JLabel jLabel5; // Declara el componente de Swing utilizado para jLabel5.
    private javax.swing.JLabel jLabel6; // Declara el componente de Swing utilizado para jLabel6.
    private javax.swing.JLabel jLabel9; // Declara el componente de Swing utilizado para jLabel9.
    private javax.swing.JScrollPane jScrollPane1; // Declara el componente de Swing utilizado para primer panel de desplazamiento.
    private javax.swing.JScrollPane jScrollPane2; // Declara el componente de Swing utilizado para segundo panel de desplazamiento.
    private javax.swing.JScrollPane jScrollPane3; // Declara el componente de Swing utilizado para panel con desplazamiento de la tabla principal.
    private javax.swing.JTable jTable1; // Declara el componente de Swing utilizado para primera tabla auxiliar del diseño.
    private javax.swing.JTable jTable2; // Declara el componente de Swing utilizado para segunda tabla auxiliar del diseño.
    private javax.swing.JLabel lblCantidadControl; // Declara el componente de Swing utilizado para nombre del campo de cantidad o control.
    private javax.swing.JLabel lblCaracteristica; // Declara el componente de Swing utilizado para nombre de la característica específica.
    private javax.swing.JLabel lblIdHeroeValor; // Declara el componente de Swing utilizado para identificador automático del héroe.
    private javax.swing.JTable tblSuperheroes; // Declara el componente de Swing utilizado para tabla principal de superhéroes.
    private javax.swing.JTextField txtNombreHeroico; // Declara el componente de Swing utilizado para nombre heroico.
    private javax.swing.JTextField txtNombreReal; // Declara el componente de Swing utilizado para nombre real.
    private javax.swing.JTextField txtSalario; // Declara el componente de Swing utilizado para salario mensual.
    private javax.swing.JTextField txtValorCaracteristica; // Declara el componente de Swing utilizado para cantidad o nivel de control.
    // End of variables declaration//GEN-END:variables
} // Finaliza el bloque o método que se estaba ejecutando.
