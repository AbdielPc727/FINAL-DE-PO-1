/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package vista;

import java.util.ArrayList;

public interface IGestionable<T> {
    void agregar(T elemento);
    ArrayList<T> listar();
    boolean eliminar(String codigo);
}
