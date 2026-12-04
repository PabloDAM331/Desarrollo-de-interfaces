package proyectoBiblioteca;

import proyectoBiblioteca.controlador.ControladorPrincipal;
import proyectoBiblioteca.modelo.Biblioteca;
import proyectoBiblioteca.vista.VistaPrincipal;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class BibliotecaApp extends Application {
    @Override
    public void start(Stage stage) {
        
        Biblioteca modelo = Biblioteca.conDatosDeEjemplo();
        VistaPrincipal vista = new VistaPrincipal();
        
        
        new ControladorPrincipal(modelo, vista, stage);
        
        stage.setTitle("Biblioteca");
        stage.setScene(new Scene(vista.getRaiz(), 900, 550));
        stage.setMinWidth(750);
        stage.setMinHeight(450);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}