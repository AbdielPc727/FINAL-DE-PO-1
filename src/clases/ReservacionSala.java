/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package clases;

public class ReservacionSala extends ReservacionBase {
    private String codigoSala;

    public ReservacionSala(String codigoSala, Usuario usuario) {
        super(usuario);
        this.codigoSala = codigoSala;
    }

    public String getCodigoSala() { return codigoSala; }

    @Override
    public String getDetalle() {
        return "Reservación de Sala: " + codigoSala;
    }
}
