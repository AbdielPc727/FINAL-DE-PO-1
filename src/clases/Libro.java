/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package clases;

public class Libro {
    private String titulo;
    private String autor;
    private String codigo;
    private String estado; // "disponible" o "prestado"

    public Libro(String titulo, String autor, String codigo) {
        this.titulo = titulo;
        this.autor = autor;
        this.codigo = codigo;
        this.estado = "disponible";
    }

    public Libro(String titulo, String autor, String codigo, String estado) {
        this.titulo = titulo;
        this.autor = autor;
        this.codigo = codigo;
        this.estado = estado;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public boolean isPrestado() {
    return estado.equalsIgnoreCase("prestado");
    }
    
    public void setPrestado(boolean prestado) {
    this.estado = prestado ? "prestado" : "disponible";
    }
     
    @Override
    public String toString() {
        return titulo + " - " + autor + " (Código: " + codigo + ", Estado: " + estado + ")";
    }
}
