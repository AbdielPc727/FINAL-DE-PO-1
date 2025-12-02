/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

public class ReservacionComputadora extends ReservacionBase {
    private String codigoPC;

    public ReservacionComputadora(String codigoPC, Usuario usuario) {
        super(usuario);
        this.codigoPC = codigoPC;
    }

    public String getCodigoPC() { return codigoPC; }

    @Override
    public String getDetalle() {
        return "Reservación de Computadora: " + codigoPC;
    }
}
