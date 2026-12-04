package proyectoBiblioteca.vista;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

/**
 * Vista para el diálogo modal de creación de un nuevo libro.
 * Construye el formulario y ofrece métodos para que el controlador acceda a los datos
 * y muestre mensajes de error.
 */
public class VistaNuevoLibro {
    private final Stage stage;
    private TextField txtTitulo, txtAutor;
    private Spinner<Integer> spnAnio, spnPaginas;
    private ComboBox<String> cmbGenero;
    private Button btnGuardar, btnCancelar;

    /**
     * Constructor de la vista del nuevo libro.
     * Configura la ventana como modal y crea los controles del formulario.
     * @param owner La ventana principal sobre la que se abre este diálogo.
     */
    public VistaNuevoLibro(Window owner) {
        stage = new Stage();
        stage.initModality(Modality.WINDOW_MODAL);
        stage.initOwner(owner);
        stage.setTitle("Nuevo Libro");

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(15));
        grid.setVgap(10);
        grid.setHgap(10);

        // Campos de texto
        txtTitulo = new TextField();
        txtAutor = new TextField();
        
        // Spinners para año y páginas
        spnAnio = new Spinner<>(0, 2026, 2024);
        spnAnio.setEditable(true);
        spnPaginas = new Spinner<>(1, 5000, 100);
        spnPaginas.setEditable(true);
        
        // ComboBox editable para el género
        cmbGenero = new ComboBox<>();
        cmbGenero.setEditable(true);
        cmbGenero.setMaxWidth(Double.MAX_VALUE);

        // Botones
        btnGuardar = new Button("Guardar");
        btnGuardar.setDefaultButton(true); // Se activa con Enter
        btnCancelar = new Button("Cancelar");
        btnCancelar.setCancelButton(true); // Se activa con Escape

        // Añadir componentes al GridPane
        grid.add(new Label("Título:"), 0, 0); grid.add(txtTitulo, 1, 0);
        grid.add(new Label("Autor:"), 0, 1); grid.add(txtAutor, 1, 1);
        grid.add(new Label("Año:"), 0, 2); grid.add(spnAnio, 1, 2);
        grid.add(new Label("Páginas:"), 0, 3); grid.add(spnPaginas, 1, 3);
        grid.add(new Label("Género:"), 0, 4); grid.add(cmbGenero, 1, 4);
        
        HBox hbBotones = new HBox(10, btnGuardar, btnCancelar);
        grid.add(hbBotones, 1, 5);

        stage.setScene(new Scene(grid, 350, 300));
    }

    /**
     * Muestra el diálogo de forma modal (bloquea la ventana principal hasta que se cierre).
     */
    public void mostrar() {
        stage.showAndWait();
    }

    /**
     * Cierra la ventana del diálogo.
     */
    public void cerrar() {
        stage.close();
    }

  

    /**
     * Obtiene la ventana (Stage) de este diálogo.
     * @return El Stage del diálogo.
     */
    public Stage getStage() { return stage; }

    /**
     * Obtiene el campo de texto del título.
     * @return El TextField del título.
     */
    public TextField getTxtTitulo() { return txtTitulo; }

    /**
     * Obtiene el campo de texto del autor.
     * @return El TextField del autor.
     */
    public TextField getTxtAutor() { return txtAutor; }

    /**
     * Obtiene el Spinner del año de publicación.
     * @return El Spinner del año.
     */
    public Spinner<Integer> getSpnAnio() { return spnAnio; }

    /**
     * Obtiene el Spinner del número de páginas.
     * @return El Spinner de las páginas.
     */
    public Spinner<Integer> getSpnPaginas() { return spnPaginas; }

    /**
     * Obtiene el ComboBox del género.
     * @return El ComboBox de géneros.
     */
    public ComboBox<String> getCmbGenero() { return cmbGenero; }

    /**
     * Obtiene el botón Guardar.
     * @return El Button de Guardar.
     */
    public Button getBtnGuardar() { return btnGuardar; }

    /**
     * Obtiene el botón Cancelar.
     * @return El Button de Cancelar.
     */
    public Button getBtnCancelar() { return btnCancelar; }

    /**
     * Muestra un cuadro de diálogo de advertencia con el mensaje indicado.
     * Se utiliza para informar al usuario de que hay errores en el formulario.
     * @param mensaje El texto del error a mostrar.
     */
    public void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Error de validación");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.initOwner(stage); // Para que el Alert salga centrado 
        alert.showAndWait();
    }
}