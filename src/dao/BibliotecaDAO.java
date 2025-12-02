/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import clases.Libro;
import clases.Usuario;
import clases.Prestamo;

public class BibliotecaDAO {
    private LibroDAO libroDAO = new LibroDAO();
    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    private PrestamoDAO prestamoDAO = new PrestamoDAO();

    public boolean prestarLibro(String codigo, String dniUsuario) {
        Libro libro = libroDAO.buscarPorCodigo(codigo);
        Usuario usuario = usuarioDAO.buscarPorDni(dniUsuario);

        if (libro != null && usuario != null && !libro.isPrestado()) {
            libro.setPrestado(true);
            Prestamo prestamo = new Prestamo(libro, usuario);
            prestamoDAO.agregar(prestamo);
            return true;
        }
        return false;
    }

    public boolean devolverLibro(String codigo) {
        Libro libro = libroDAO.buscarPorCodigo(codigo);
        if (libro != null && libro.isPrestado()) {
            libro.setPrestado(false);
            prestamoDAO.eliminarPorCodigoLibro(codigo);
            return true;
        }
        return false;
    }

    public LibroDAO getLibroDAO() { return libroDAO; }
    public UsuarioDAO getUsuarioDAO() { return usuarioDAO; }
    public PrestamoDAO getPrestamoDAO() { return prestamoDAO; }
}