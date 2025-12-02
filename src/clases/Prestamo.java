package clases;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Prestamo {
    private Libro libro;
    private Usuario usuario;
    private String fechaPrestamo; // en formato String

    // Constructor para nuevos préstamos (fecha actual)
    public Prestamo(Libro libro, Usuario usuario) {
        this.libro = libro;
        this.usuario = usuario;
        this.fechaPrestamo = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    }

    // Constructor para cargar desde archivo con fecha específica
    public Prestamo(Libro libro, Usuario usuario, LocalDateTime fechaHora) {
        this.libro = libro;
        this.usuario = usuario;
        this.fechaPrestamo = fechaHora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    }

    public Libro getLibro() {
        return libro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public String getFechaPrestamo() {
        return fechaPrestamo;
    }

    @Override
    public String toString() {
        return libro.getCodigo() + ";" + libro.getTitulo() + ";" + usuario.getDni() + ";" + usuario.getNombre() + ";" + fechaPrestamo;
    }
}
