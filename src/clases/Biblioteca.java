/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package clases;
import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Libro> libros;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Prestamo> prestamos;

    public Biblioteca() {
        libros = new ArrayList<>();
        usuarios = new ArrayList<>();
        prestamos = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) { libros.add(libro); }
    public void agregarUsuario(Usuario usuario) { usuarios.add(usuario); }

    public ArrayList<Libro> getLibros() { return libros; }
    public ArrayList<Usuario> getUsuarios() { return usuarios; }
    public ArrayList<Prestamo> getPrestamos() { return prestamos; }

    public boolean prestarLibro(String codigo, String dniUsuario) {
        Libro libro = buscarLibro(codigo);
        Usuario usuario = buscarUsuario(dniUsuario);
        if (libro != null && usuario != null && !libro.isPrestado()) {
            libro.setPrestado(true);
            prestamos.add(new Prestamo(libro, usuario));
            return true;
        }
        return false;
    }

    public boolean devolverLibro(String codigo) {
        for (Prestamo p : prestamos) {
            if (p.getLibro().getCodigo().equals(codigo)) {
                p.getLibro().setPrestado(false);
                prestamos.remove(p);
                return true;
            }
        }
        return false;
    }

    public Libro buscarLibro(String codigo) {
        for (Libro l : libros) {
            if (l.getCodigo().equals(codigo)) return l;
        }
        return null;
    }

    public Usuario buscarUsuario(String dni) {
        for (Usuario u : usuarios) {
            if (u.getDni().equals(dni)) return u;
        }
        return null;
    }

    public ArrayList<Libro> getLibrosDisponibles() {
        ArrayList<Libro> disponibles = new ArrayList<>();
        for (Libro l : libros) {
            if (!l.isPrestado()) disponibles.add(l);
        }
        return disponibles;
    }
}
