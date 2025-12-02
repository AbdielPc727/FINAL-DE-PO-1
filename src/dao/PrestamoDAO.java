/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import clases.Prestamo;
import java.util.ArrayList;

public class PrestamoDAO {
    private ArrayList<Prestamo> listaPrestamos = new ArrayList<>();

    public void agregar(Prestamo prestamo) {
        listaPrestamos.add(prestamo);
    }

    public ArrayList<Prestamo> listar() {
        return listaPrestamos;
    }

    public boolean eliminarPorCodigoLibro(String codigo) {
        for (Prestamo p : listaPrestamos) {
            if (p.getLibro().getCodigo().equalsIgnoreCase(codigo)) {
                listaPrestamos.remove(p);
                return true;
            }
        }
        return false;
    }
}