/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import clases.Usuario;
import java.util.ArrayList;

public class UsuarioDAO {
    private ArrayList<Usuario> listaUsuarios = new ArrayList<>();

    public void agregar(Usuario usuario) {
        listaUsuarios.add(usuario);
    }

    public ArrayList<Usuario> listar() {
        return listaUsuarios;
    }

    public Usuario buscarPorDni(String dni) {
        for (Usuario u : listaUsuarios) {
            if (u.getDni().equalsIgnoreCase(dni)) {
                return u;
            }
        }
        return null;
    }

    public boolean eliminar(String dni) {
        Usuario u = buscarPorDni(dni);
        if (u != null) {
            listaUsuarios.remove(u);
            return true;
        }
        return false;
    }
}