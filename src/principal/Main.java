/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package principal;

import clases.Libro;
import clases.Usuario;
import dao.BibliotecaDAO;

public class Main {
    public static void main(String[] args) {
        BibliotecaDAO biblioteca = new BibliotecaDAO();

        // Agregar libros y usuarios
        biblioteca.getLibroDAO().agregar(new Libro("El Principito", "Antoine de Saint-Exupéry", "L001"));
        biblioteca.getUsuarioDAO().agregar(new Usuario("Abdiel", "12345678"));

        // Prestar libro
        boolean prestado = biblioteca.prestarLibro("L001", "12345678");
        System.out.println(prestado ? "Préstamo exitoso." : "No se pudo prestar el libro.");

        // Devolver libro
        boolean devuelto = biblioteca.devolverLibro("L001");
        System.out.println(devuelto ? "Libro devuelto con éxito." : "Error al devolver el libro.");
    }
}