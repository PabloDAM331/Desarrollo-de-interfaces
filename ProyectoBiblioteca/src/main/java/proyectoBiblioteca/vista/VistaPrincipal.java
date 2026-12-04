package proyectoBiblioteca.vista;

import proyectoBiblioteca.modelo.Libro;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

/**
 * Vista principal de la aplicación de la biblioteca.
 * Se encarga de construir la interfaz gráfica 
 * y de ofrecer métodos para que el controlador actualice los datos.
 */
public class VistaPrincipal {
    private final BorderPane raiz;
    private TextField txtBuscar;
    private ComboBox<String> cmbGenero;
    private RadioButton rbTodos, rbDisponibles, rbPrestados;
    private ToggleGroup grupoDisponibilidad;
    private ListView<Libro> lista;
    private Label lblContador;
    private Label lblFichaTitulo, lblFichaAutor, lblFichaAnio, lblFichaPaginas, lblFichaGenero, lblFichaEstado;
    private GridPane ficha;
    private Label lblEstadoBarra;

    // Menús y elementos
    private MenuItem menuNuevo, menuSalir, menuPrestar, menuDevolver, menuAcercaDe, menuCtxEliminar;
    private ContextMenu contextMenu;

    /**
     * Constructor de la vista principal. Construye la ventana dividiéndola en las 5 zonas del BorderPane.
     */
    public VistaPrincipal() {
        raiz = new BorderPane();
        raiz.setPadding(new Insets(10));
        
        crearMenu();
        raiz.setTop(crearBarraMenu());
        raiz.setLeft(crearPanelFiltros());
        raiz.setCenter(crearPanelLista());
        raiz.setRight(crearFicha());
        raiz.setBottom(crearBarraEstado());
    }

    private void crearMenu() {
        menuNuevo = new MenuItem("Nuevo libro...");
        menuNuevo.setAccelerator(javafx.scene.input.KeyCombination.keyCombination("Shortcut+N"));
        menuSalir = new MenuItem("Salir");
        menuSalir.setAccelerator(javafx.scene.input.KeyCombination.keyCombination("Shortcut+Q"));
        menuPrestar = new MenuItem("Prestar");
        menuDevolver = new MenuItem("Devolver");
        menuAcercaDe = new MenuItem("Acerca de");
        
        menuCtxEliminar = new MenuItem("Eliminar");
        contextMenu = new ContextMenu(menuCtxEliminar);
    }

    private MenuBar crearBarraMenu() {
        Menu mArchivo = new Menu("Archivo");
        mArchivo.getItems().addAll(menuNuevo, new SeparatorMenuItem(), menuSalir);
        
        Menu mLibro = new Menu("Libro");
        mLibro.getItems().addAll(menuPrestar, menuDevolver);
        
        Menu mAyuda = new Menu("Ayuda");
        mAyuda.getItems().add(menuAcercaDe);
        
        return new MenuBar(mArchivo, mLibro, mAyuda);
    }

    private VBox crearPanelFiltros() {
        VBox vbox = new VBox(10);
        vbox.setPadding(new Insets(0, 10, 0, 0));
        vbox.setPrefWidth(200);

        txtBuscar = new TextField();
        txtBuscar.setPromptText("Título o autor");
        
        cmbGenero = new ComboBox<>();
        cmbGenero.setPromptText("Todos");
        cmbGenero.setMaxWidth(Double.MAX_VALUE);
        
        grupoDisponibilidad = new ToggleGroup();
        rbTodos = new RadioButton("Todos");
        rbDisponibles = new RadioButton("Disponibles");
        rbPrestados = new RadioButton("Prestados");
        rbTodos.setToggleGroup(grupoDisponibilidad);
        rbDisponibles.setToggleGroup(grupoDisponibilidad);
        rbPrestados.setToggleGroup(grupoDisponibilidad);
        rbTodos.setSelected(true);

        vbox.getChildren().addAll(
            new Label("Buscar:"), txtBuscar,
            new Label("Género:"), cmbGenero,
            new Label("Disponibilidad:"), rbTodos, rbDisponibles, rbPrestados
        );
        return vbox;
    }

    private VBox crearPanelLista() {
        VBox vbox = new VBox(5);
        lista = new ListView<>();
        VBox.setVgrow(lista, Priority.ALWAYS);
        lista.setContextMenu(contextMenu);
        
        lblContador = new Label("Mostrando 0 de 0 libros");
        vbox.getChildren().addAll(lista, lblContador);
        return vbox;
    }

    private GridPane crearFicha() {
        ficha = new GridPane();
        ficha.setPadding(new Insets(0, 0, 0, 10));
        ficha.setPrefWidth(250);
        ficha.setVgap(10);
        ficha.setHgap(10);

        lblFichaTitulo = new Label();
        lblFichaAutor = new Label();
        lblFichaAnio = new Label();
        lblFichaPaginas = new Label();
        lblFichaGenero = new Label();
        lblFichaEstado = new Label();
        
        ficha.add(new Label("Título:"), 0, 0); ficha.add(lblFichaTitulo, 1, 0);
        ficha.add(new Label("Autor:"), 0, 1); ficha.add(lblFichaAutor, 1, 1);
        ficha.add(new Label("Año:"), 0, 2); ficha.add(lblFichaAnio, 1, 2);
        ficha.add(new Label("Páginas:"), 0, 3); ficha.add(lblFichaPaginas, 1, 3);
        ficha.add(new Label("Género:"), 0, 4); ficha.add(lblFichaGenero, 1, 4);
        ficha.add(new Label("Estado:"), 0, 5); ficha.add(lblFichaEstado, 1, 5);
        
        mostrarFicha(null); // Estado inicial

        VBox panelFicha = new VBox(10);
        panelFicha.getChildren().addAll(ficha, new Label("Usa el menú Libro o el botón derecho para gestionar."));
        return ficha; 
    }

    private Label crearBarraEstado() {
        lblEstadoBarra = new Label("Bienvenido a la biblioteca.");
        lblEstadoBarra.setPadding(new Insets(10, 0, 0, 0));
        return lblEstadoBarra;
    }
    /**
     * Obtiene el panel raíz de la vista principal.
     * @return El BorderPane principal.
     */
    public BorderPane getRaiz() { return raiz; }

    /**
     * Obtiene el campo de texto para la búsqueda.
     * @return El TextField de búsqueda.
     */
    public TextField getTxtBuscar() { return txtBuscar; }

    /**
     * Obtiene el ComboBox de selección de género.
     * @return El ComboBox de géneros.
     */
    public ComboBox<String> getCmbGenero() { return cmbGenero; }

    /**
     * Obtiene el RadioButton para mostrar todos los libros.
     * @return El RadioButton "Todos".
     */
    public RadioButton getRbTodos() { return rbTodos; }

    /**
     * Obtiene el RadioButton para mostrar solo los libros disponibles.
     * @return El RadioButton "Disponibles".
     */
    public RadioButton getRbDisponibles() { return rbDisponibles; }

    /**
     * Obtiene el RadioButton para mostrar solo los libros prestados.
     * @return El RadioButton "Prestados".
     */
    public RadioButton getRbPrestados() { return rbPrestados; }

    /**
     * Obtiene la lista gráfica de libros.
     * @return El ListView de libros.
     */
    public ListView<Libro> getLista() { return lista; }

    /**
     * Obtiene la opción de menú para crear un nuevo libro.
     * @return El MenuItem "Nuevo libro...".
     */
    public MenuItem getMenuNuevo() { return menuNuevo; }

    /**
     * Obtiene la opción de menú para salir de la aplicación.
     * @return El MenuItem "Salir".
     */
    public MenuItem getMenuSalir() { return menuSalir; }

    /**
     * Obtiene la opción de menú para prestar un libro.
     * @return El MenuItem "Prestar".
     */
    public MenuItem getMenuPrestar() { return menuPrestar; }

    /**
     * Obtiene la opción de menú para devolver un libro.
     * @return El MenuItem "Devolver".
     */
    public MenuItem getMenuDevolver() { return menuDevolver; }

    /**
     * Obtiene la opción de menú con información de la aplicación.
     * @return El MenuItem "Acerca de".
     */
    public MenuItem getMenuAcercaDe() { return menuAcercaDe; }

    /**
     * Obtiene la opción del menú contextual para eliminar un libro.
     * @return El MenuItem "Eliminar" del ContextMenu.
     */
    public MenuItem getMenuCtxEliminar() { return menuCtxEliminar; }

    /**
     * Obtiene el menú contextual de la lista.
     * @return El ContextMenu.
     */
    public ContextMenu getContextMenu() { return contextMenu; }

    /**
     * Muestra los datos del libro seleccionado en el panel de la ficha.
     * Si el libro es null limpia la ficha y muestra un texto por defecto.
     * @param libro El libro a mostrar o null si no hay selección.
     */
    public void mostrarFicha(Libro libro) {
        if (libro == null) {
            lblFichaTitulo.setText("Selecciona un libro");
            lblFichaAutor.setText(""); lblFichaAnio.setText("");
            lblFichaPaginas.setText(""); lblFichaGenero.setText("");
            lblFichaEstado.setText("");
            return;
        }
        lblFichaTitulo.setText(libro.getTitulo());
        lblFichaAutor.setText(libro.getAutor());
        lblFichaAnio.setText(String.valueOf(libro.getAnio()));
        lblFichaPaginas.setText(String.valueOf(libro.getPaginas()));
        lblFichaGenero.setText(libro.getGenero());
        
        if (libro.isDisponible()) {
            lblFichaEstado.setText("Disponible");
            lblFichaEstado.setTextFill(Color.GREEN);
        } else {
            lblFichaEstado.setText("Prestado");
            lblFichaEstado.setTextFill(Color.RED);
        }
    }

    /**
     * Muestra un mensaje en la barra de estado inferior.
     * @param msg El mensaje a mostrar.
     */
    public void mostrarMensaje(String msg) {
        lblEstadoBarra.setText(msg);
    }

    /**
     * Actualiza el contador de libros mostrados en la lista.
     * @param mostrados Número de libros que se están mostrando actualmente.
     * @param total Número total de libros en el catálogo.
     */
    public void mostrarContador(int mostrados, int total) {
        lblContador.setText("Mostrando " + mostrados + " de " + total + " libros");
    }

    /**
     * Actualiza la lista de géneros disponibles en el ComboBox.
     * @param generos Conjunto de géneros extraídos del modelo.
     */
    public void actualizarGeneros(java.util.Set<String> generos) {
        String seleccionado = cmbGenero.getValue();
        cmbGenero.getItems().clear();
        cmbGenero.getItems().add("Todos");
        cmbGenero.getItems().addAll(generos);
        if (seleccionado != null) cmbGenero.setValue(seleccionado);
        else cmbGenero.setValue("Todos");
    }

    /**
     * Habilita o deshabilita las acciones disponibles según el libro seleccionado.
     * @param prestar True si se puede prestar.
     * @param devolver True si se puede devolver.
     * @param eliminar True si se puede eliminar.
     */
    public void habilitarAcciones(boolean prestar, boolean devolver, boolean eliminar) {
        menuPrestar.setDisable(!prestar);
        menuDevolver.setDisable(!devolver);
        menuCtxEliminar.setDisable(!eliminar);
    }
}