/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package dao;

import clases.Sancion;
import java.util.ArrayList;

public class SancionDAO {
    private ArrayList<Sancion> listaSanciones;

    public SancionDAO() {
        listaSanciones = new ArrayList<>();
    }

    // Agregar nueva sanción
    public void agregar(Sancion sancion) {
        listaSanciones.add(sancion);
    }

    // Listar todas las sanciones
    public ArrayList<Sancion> listar() {
        return listaSanciones;
    }

    // Buscar sanciones por DNI del usuario
    public ArrayList<Sancion> buscarPorDni(String dni) {
        ArrayList<Sancion> resultado = new ArrayList<>();
        for (Sancion s : listaSanciones) {
            if (s.getUsuario().getDni().equalsIgnoreCase(dni)) {
                resultado.add(s);
            }
        }
        return resultado;
    }

    // Eliminar una sanción
    public boolean eliminar(Sancion sancion) {
        return listaSanciones.remove(sancion);
    }

    // Limpiar todas las sanciones (opcional)
    public void limpiar() {
        listaSanciones.clear();
    }
}
