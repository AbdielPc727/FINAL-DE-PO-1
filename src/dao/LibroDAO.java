/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import clases.Libro;
import java.util.ArrayList;

public class LibroDAO {
    private ArrayList<Libro> listaLibros = new ArrayList<>();

    public void agregar(Libro libro) {
        listaLibros.add(libro);
    }

    public ArrayList<Libro> listar() {
        return listaLibros;
    }

    public Libro buscarPorCodigo(String codigo) {
        for (Libro l : listaLibros) {
            if (l.getCodigo().equalsIgnoreCase(codigo)) {
                return l;
            }
        }
        return null;
    }

    public boolean eliminar(String codigo) {
        Libro l = buscarPorCodigo(codigo);
        if (l != null) {
            listaLibros.remove(l);
            return true;
        }
        return false;
    }

    public boolean actualizarEstado(String codigo, String nuevoEstado) {
        Libro l = buscarPorCodigo(codigo);
        if (l != null) {
            l.setEstado(nuevoEstado);
            return true;
        }
        return false;
    }
}