/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import clases.ReservacionSala;
import vista.IGestionable;
import java.util.ArrayList;

public class ReservacionSalaDAO implements IGestionable<ReservacionSala> {
    private ArrayList<ReservacionSala> listaReservas = new ArrayList<>();

    @Override
    public void agregar(ReservacionSala reserva) {
        listaReservas.add(reserva);
    }

    @Override
    public ArrayList<ReservacionSala> listar() {
        return listaReservas;
    }

    @Override
    public boolean eliminar(String codigoSala) {
        return listaReservas.removeIf(r -> r.getCodigoSala().equalsIgnoreCase(codigoSala));
    }
}
