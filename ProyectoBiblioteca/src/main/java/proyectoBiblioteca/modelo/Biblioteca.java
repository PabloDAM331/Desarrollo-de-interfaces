/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoBiblioteca.modelo;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.Set;
import java.util.TreeSet;

public class Biblioteca {
    private final ObservableList<Libro> libros = FXCollections.observableArrayList();

    public ObservableList<Libro> getLibros() { return libros; }

    public boolean agregar(Libro libro) {
        if (libro == null || existe(libro.getTitulo(), libro.getAutor())) {
            return false;
        }
        return libros.add(libro);
    }

    public boolean existe(String titulo, String autor) {
        if (titulo == null || autor == null) return false;
        return libros.stream().anyMatch(l -> l.getTitulo().equalsIgnoreCase(titulo.trim())
                && l.getAutor().equalsIgnoreCase(autor.trim()));
    }

    public boolean eliminar(Libro libro) {
        return libros.remove(libro);
    }

    public Set<String> generos() {
        Set<String> generos = new TreeSet<>();
        for (Libro libro : libros) {
            generos.add(libro.getGenero());
        }
        return generos;
    }

    
    public static Biblioteca conDatosDeEjemplo() {
        Biblioteca b = new Biblioteca();
        b.agregar(new Libro("El Quijote", "Miguel de Cervantes", 1605, 1250, "novela", true));
        b.agregar(new Libro("La casa de Bernarda Alba", "Federico García Lorca", 1945, 120, "teatro", false));
        b.agregar(new Libro("Niebla", "Miguel de Unamuno", 1914, 280, "novela", true));
        b.agregar(new Libro("Cien años de soledad", "Gabriel García Márquez", 1967, 471, "novela", false));
        b.agregar(new Libro("La sombra del viento", "Carlos Ruiz Zafón", 2001, 576, "novela", true));
        b.agregar(new Libro("Bodas de sangre", "Federico García Lorca", 1933, 150, "teatro", true));
        b.agregar(new Libro("Historia de una escalera", "Antonio Buero Vallejo", 1949, 200, "teatro", false));
        b.agregar(new Libro("Sapiens", "Yuval Noah Harari", 2011, 496, "ensayo", true));
        b.agregar(new Libro("El mundo de Sofía", "Jostein Gaarder", 1991, 600, "novela", true));
        b.agregar(new Libro("Los girasoles ciegos", "Alberto Méndez", 2004, 160, "novela", true));
        b.agregar(new Libro("Apocalípticos e integrados", "Umberto Eco", 1964, 350, "ensayo", true));
        b.agregar(new Libro("Breves respuestas a las grandes preguntas", "Stephen Hawking", 2018, 256, "ensayo", true));
        return b;
    }
}
