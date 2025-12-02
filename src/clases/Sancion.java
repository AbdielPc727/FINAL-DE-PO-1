/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package clases;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Sancion {
    private Usuario usuario;
    private Prestamo prestamo;
    private LocalDate fechaDevolucionReal;
    private long diasRetraso;
    private double multa;

    // Constructor principal
    public Sancion(Usuario usuario, Prestamo prestamo, LocalDate fechaDevolucionReal) {
        this.usuario = usuario;
        this.prestamo = prestamo;
        this.fechaDevolucionReal = fechaDevolucionReal;
        calcularSancion();
    }

    // Método para calcular la sanción según los días de retraso
    private void calcularSancion() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        LocalDate fechaPrestamo = LocalDate.parse(prestamo.getFechaPrestamo().substring(0, 10),
                                                  DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        LocalDate fechaLimite = fechaPrestamo.plusDays(7); // 7 días para devolver el libro

        diasRetraso = ChronoUnit.DAYS.between(fechaLimite, fechaDevolucionReal);
        multa = diasRetraso > 0 ? diasRetraso * 2.0 : 0.0; // S/ 2 por día de retraso
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Prestamo getPrestamo() {
        return prestamo;
    }

    public LocalDate getFechaDevolucionReal() {
        return fechaDevolucionReal;
    }

    public long getDiasRetraso() {
        return diasRetraso;
    }

    public double getMulta() {
        return multa;
    }

    @Override
    public String toString() {
        return "Usuario: " + usuario.getNombre() +
               " | Libro: " + prestamo.getLibro().getTitulo() +
               " | Días de retraso: " + diasRetraso +
               " | Multa: S/ " + multa;
    }
}
