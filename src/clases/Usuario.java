/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package clases;

public class Usuario {
    private String nombre;
    private String dni;
    private String tipoUsuario; // Nuevo atributo (por ejemplo: "Alumno", "Profesor", "Invitado")

    // Constructor vacío
    public Usuario() {}

    // Constructor con 2 parámetros (mantiene compatibilidad)
    public Usuario(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    // Constructor con 3 parámetros (para FrmSancion u otras clases)
    public Usuario(String nombre, String dni, String tipoUsuario) {
        this.nombre = nombre;
        this.dni = dni;
        this.tipoUsuario = tipoUsuario;
    }

    // Getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    @Override
    public String toString() {
        return nombre + " (DNI: " + dni + ", Tipo: " + tipoUsuario + ")";
    }
}

