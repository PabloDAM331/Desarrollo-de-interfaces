package proyectoBiblioteca.controlador;

import proyectoBiblioteca.modelo.Biblioteca;
import proyectoBiblioteca.modelo.Libro;
import proyectoBiblioteca.vista.VistaPrincipal;
import proyectoBiblioteca.vista.VistaNuevoLibro;
import javafx.collections.transformation.FilteredList;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

/**
 * Controlador principal de la aplicación.
 * Se encarga de registrar los eventos de la vista, interactuar con el modelo 
 * y actualizar la interfaz gráfica en respuesta a las acciones del usuario.
 */
public class ControladorPrincipal {
    private final Biblioteca modelo;
    private final VistaPrincipal vista;
    private final Stage stage;
    private final FilteredList<Libro> filtrados;

    /**
     * Constructor del controlador principal.
     * Inicializa la lista filtrada, configura los eventos y establece el estado inicial de la vista.
     * @param modelo El modelo de la biblioteca.
     * @param vista La vista principal de la aplicación.
     * @param stage La ventana principal (Stage).
     */
    public ControladorPrincipal(Biblioteca modelo, VistaPrincipal vista, Stage stage) {
        this.modelo = modelo;
        this.vista = vista;
        this.stage = stage;

        // A3: Lista filtrada sobre la lista observable del modelo
        this.filtrados = new FilteredList<>(modelo.getLibros());
        vista.getLista().setItems(filtrados);

        // Inicializar ComboBox de géneros
        vista.actualizarGeneros(modelo.generos());

        // Registrar todos los eventos
        registrarEventosFiltros();
        registrarEventosAcciones();
        registrarEventosDialogos();

        // Estado inicial
        actualizarLista();
        vista.habilitarAcciones(false, false, false);
        configurarCierreVentana();
    }

    /**
     * Registra los eventos relacionados con los filtros de búsqueda y disponibilidad (E1 y E2).
     */
    private void registrarEventosFiltros() {
        // E1: Escribir en búsqueda (Listener de propiedad)
        vista.getTxtBuscar().textProperty().addListener((obs, oldVal, newVal) -> actualizarLista());
        
        // E2: Cambiar género o disponibilidad (ActionEvent)
        vista.getCmbGenero().setOnAction(e -> actualizarLista());
        vista.getRbTodos().setOnAction(e -> actualizarLista());
        vista.getRbDisponibles().setOnAction(e -> actualizarLista());
        vista.getRbPrestados().setOnAction(e -> actualizarLista());
    }

    /**
     * Registra los eventos relacionados con la selección de libros y las acciones (E3, E4 y E5).
     */
    private void registrarEventosAcciones() {
        // E3: Selección de libro en la lista (Listener de propiedad)
        vista.getLista().getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            vista.mostrarFicha(newVal);
            actualizarBotonesAccion(newVal);
        });

        //  Prestar / Devolver (ActionEvent)
        vista.getMenuPrestar().setOnAction(e -> prestarSeleccionado());
        vista.getMenuDevolver().setOnAction(e -> devolverSeleccionado());

        //  Eliminar desde menú contextual (ActionEvent)
        vista.getMenuCtxEliminar().setOnAction(e -> eliminarSeleccionado());
    }

    /**
     * Registra los eventos de los diálogos, menús de archivo y cierre de ventana (E6 y E7).
     */
    private void registrarEventosDialogos() {
        //  Nuevo libro
        vista.getMenuNuevo().setOnAction(e -> abrirDialogoNuevoLibro());

        // Ayuda
        vista.getMenuAcercaDe().setOnAction(e -> mostrarAcercaDe());

        // E7: Salir
        vista.getMenuSalir().setOnAction(e -> confirmarSalida());
    }

    /**
     * Aplica el filtro actual (texto, género y disponibilidad) a la lista de libros
     * y actualiza el contador de la vista.
     */
    private void actualizarLista() {
        filtrados.setPredicate(this::cumpleFiltros);
        vista.mostrarContador(filtrados.size(), modelo.getLibros().size());
    }

    /**
     * Comprueba si un libro cumple con los criterios de búsqueda, género y disponibilidad.
     * @param libro El libro a comprobar.
     * @return true si el libro debe mostrarse, false en caso contrario.
     */
    private boolean cumpleFiltros(Libro libro) {
        // Filtro de texto
        String texto = vista.getTxtBuscar().getText();
        if (texto != null && !texto.trim().isEmpty()) {
            String busqueda = texto.trim().toLowerCase();
            if (!libro.getTitulo().toLowerCase().contains(busqueda) &&
                !libro.getAutor().toLowerCase().contains(busqueda)) {
                return false;
            }
        }
        // Filtro de género
        String genero = vista.getCmbGenero().getValue();
        if (genero != null && !genero.equals("Todos") && !libro.getGenero().equals(genero)) {
            return false;
        }
        // Filtro de disponibilidad
        if (vista.getRbDisponibles().isSelected() && !libro.isDisponible()) return false;
        if (vista.getRbPrestados().isSelected() && libro.isDisponible()) return false;

        return true;
    }

    /**
     * Habilita o deshabilita las opciones de menú según el estado del libro seleccionado.
     * @param libro El libro seleccionado actualmente.
     */
    private void actualizarBotonesAccion(Libro libro) {
        if (libro == null) {
            vista.habilitarAcciones(false, false, false);
        } else {
            vista.habilitarAcciones(libro.isDisponible(), !libro.isDisponible(), true);
        }
    }

    /**
     * Lógica para prestar el libro seleccionado (E4).
     */
    private void prestarSeleccionado() {
        Libro libro = vista.getLista().getSelectionModel().getSelectedItem();
        if (libro != null && libro.prestar()) {
            vista.mostrarMensaje("Libro prestado: " + libro.getTitulo());
            vista.getLista().refresh(); 
            actualizarLista(); 
            vista.mostrarFicha(libro);
            actualizarBotonesAccion(libro);
        }
    }

    /**
     * Lógica para devolver el libro seleccionado (E4).
     */
    private void devolverSeleccionado() {
        Libro libro = vista.getLista().getSelectionModel().getSelectedItem();
        if (libro != null && libro.devolver()) {
            vista.mostrarMensaje("Libro devuelto: " + libro.getTitulo());
            vista.getLista().refresh();
            actualizarLista();
            vista.mostrarFicha(libro);
            actualizarBotonesAccion(libro);
        }
    }

    /**
     * Lógica para eliminar el libro seleccionado, pidiendo confirmación (E5).
     */
    private void eliminarSeleccionado() {
        Libro libro = vista.getLista().getSelectionModel().getSelectedItem();
        if (libro == null) return;

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Eliminar libro");
        alert.setHeaderText("Eliminar: " + libro.getTitulo());
        alert.setContentText("¿Estás seguro de que quieres eliminar este libro del catálogo?");

        if (alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            modelo.eliminar(libro);
            vista.mostrarMensaje("Libro eliminado.");
            actualizarLista();
            vista.actualizarGeneros(modelo.generos());
            vista.mostrarFicha(null);
        }
    }

    /**
     * Abre el diálogo modal para crear un nuevo libro .
     */
    private void abrirDialogoNuevoLibro() {
        VistaNuevoLibro vistaDialogo = new VistaNuevoLibro(stage);
        // Poblar los géneros existentes
        vistaDialogo.getCmbGenero().getItems().addAll(modelo.generos());
        
        new ControladorNuevoLibro(modelo, vistaDialogo, vista).mostrar();
    }

    /**
     * Muestra un diálogo informativo "Acerca de".
     */
    private void mostrarAcercaDe() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Acerca de");
        alert.setHeaderText("Biblioteca - UT1/UT4");
        alert.setContentText("Desarrollado para el módulo de Desarrollo de Interfaces (2º DAM).");
        alert.showAndWait();
    }

    /**
     * Pide confirmación al usuario antes de cerrar la aplicación (E7).
     */
    private void confirmarSalida() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Salir");
        alert.setHeaderText("¿Cerrar la aplicación?");
        alert.setContentText("Los datos no se guardan y se perderán al salir.");

        if (alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            stage.close();
        }
    }

    /**
     * Configura el evento de cierre de la ventana (la X de arriba) para que
     * llame al mismo método de confirmación que el menú "Salir".
     */
    private void configurarCierreVentana() {
        stage.setOnCloseRequest(event -> {
            event.consume(); // Evita que la ventana se cierre directamente
            confirmarSalida(); // Llama a la confirmación
        });
    }
}