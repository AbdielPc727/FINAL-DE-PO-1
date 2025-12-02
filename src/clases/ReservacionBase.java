/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class ReservacionBase {
    protected Usuario usuario;
    protected String fechaReserva;

    // Constructor
    public ReservacionBase(Usuario usuario) {
        this.usuario = usuario;
        this.fechaReserva = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    }

    // Métodos comunes
    public Usuario getUsuario() { return usuario; }
    public String getFechaReserva() { return fechaReserva; }

    // Método abstracto: cada tipo de reservación mostrará su propio detalle
    public abstract String getDetalle();

    @Override
    public String toString() {
        return getDetalle() + " | Usuario: " + usuario.getNombre() + " | Fecha: " + fechaReserva;
    }
}
