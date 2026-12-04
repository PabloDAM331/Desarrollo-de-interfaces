package proyectoBiblioteca.controlador;

import proyectoBiblioteca.modelo.Biblioteca;
import proyectoBiblioteca.modelo.Libro;
import proyectoBiblioteca.vista.VistaNuevoLibro;
import proyectoBiblioteca.vista.VistaPrincipal;

/**
 * Controlador para la ventana de creación de un nuevo libro.
 * Gestiona los eventos de los botones Guardar y Cancelar, valida los datos 
 * introducidos y actualiza el modelo si todo es correcto.
 */
public class ControladorNuevoLibro {
    private final Biblioteca modelo;
    private final VistaNuevoLibro vista;
    private final VistaPrincipal vistaPrincipal;

    /**
     * Constructor del controlador del diálogo de nuevo libro.
     * @param modelo El modelo de la biblioteca.
     * @param vista La vista del diálogo de nuevo libro.
     * @param vistaPrincipal La vista principal (para actualizar sus datos al guardar).
     */
    public ControladorNuevoLibro(Biblioteca modelo, VistaNuevoLibro vista, VistaPrincipal vistaPrincipal) {
        this.modelo = modelo;
        this.vista = vista;
        this.vistaPrincipal = vistaPrincipal;

        // Registrar eventos de los botones
        vista.getBtnGuardar().setOnAction(e -> guardar());
        vista.getBtnCancelar().setOnAction(e -> vista.cerrar());
    }

    /**
     * Lógica que se ejecuta al pulsar el botón Guardar.
     * Valida los campos, comprueba que el libro no exista y lo añade al modelo.
     */
    private void guardar() {
        String titulo = vista.getTxtTitulo().getText().trim();
        String autor = vista.getTxtAutor().getText().trim();
        // El ComboBox es editable, así que recogemos el texto del editor
        String genero = vista.getCmbGenero().getEditor().getText().trim();
        int anio = vista.getSpnAnio().getValue();
        int paginas = vista.getSpnPaginas().getValue();

        // Validaciones (E6)
        if (titulo.isEmpty()) {
            vista.mostrarError("Falta el título. Escríbelo para poder guardar.");
            return;
        }
        if (autor.isEmpty()) {
            vista.mostrarError("Falta el autor. Escríbelo para poder guardar.");
            return;
        }
        if (genero.isEmpty()) {
            vista.mostrarError("Falta el género. Escríbelo para poder guardar.");
            return;
        }
        if (modelo.existe(titulo, autor)) {
            vista.mostrarError("El libro '" + titulo + "' de " + autor + " ya existe en el catálogo.");
            return;
        }

        // Si todo es correcto, creamos el libro y lo añadimos
        Libro nuevo = new Libro(titulo, autor, anio, paginas, genero, true);
        modelo.agregar(nuevo);
        
        // Actualizamos la vista principal
        vistaPrincipal.actualizarGeneros(modelo.generos());
        
        // Intentamos seleccionar el libro nuevo en la lista principal
        vistaPrincipal.getLista().getSelectionModel().select(nuevo);
        vistaPrincipal.mostrarMensaje("Libro añadido correctamente.");
        
        // Cerramos el diálogo
        vista.cerrar();
    }

    /**
     * Muestra el diálogo de forma modal y bloquea la ejecución hasta que se cierre.
     */
    public void mostrar() {
        vista.mostrar();
    }
}