/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import clases.ReservacionComputadora;
import vista.IGestionable;
import java.util.ArrayList;

public class ReservacionComputadoraDAO implements IGestionable<ReservacionComputadora> {
    private ArrayList<ReservacionComputadora> listaReservas = new ArrayList<>();

    @Override
    public void agregar(ReservacionComputadora reserva) {
        listaReservas.add(reserva);
    }

    @Override
    public ArrayList<ReservacionComputadora> listar() {
        return listaReservas;
    }

    @Override
    public boolean eliminar(String codigoPC) {
        return listaReservas.removeIf(r -> r.getCodigoPC().equalsIgnoreCase(codigoPC));
    }
}
