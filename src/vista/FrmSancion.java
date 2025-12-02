/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import clases.*;
import dao.SancionDAO;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import javax.swing.*;
import java.util.ArrayList;

public class FrmSancion extends JFrame {
    private JTextField txtDni, txtLibro, txtFechaDevolucion;
    private JButton btnAgregar, btnListar, btnBuscar;
    private JTextArea txtArea;
    private SancionDAO sancionDAO;
    private ArrayList<Prestamo> prestamos;
    private ArrayList<Usuario> usuarios;

    public FrmSancion(ArrayList<Prestamo> prestamos, ArrayList<Usuario> usuarios) {
        this.prestamos = prestamos;
        this.usuarios = usuarios;
        sancionDAO = new SancionDAO();

        setTitle("Gestión de Sanciones - Biblioteca");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ---------- PANEL SUPERIOR ----------
        JPanel panelSuperior = new JPanel(new GridLayout(3, 2, 10, 10));
        panelSuperior.setBorder(BorderFactory.createTitledBorder("Registrar sanción"));

        panelSuperior.add(new JLabel("DNI del Usuario:"));
        txtDni = new JTextField();
        panelSuperior.add(txtDni);

        panelSuperior.add(new JLabel("Código del Libro:"));
        txtLibro = new JTextField();
        panelSuperior.add(txtLibro);

        panelSuperior.add(new JLabel("Fecha de Devolución Real (AAAA-MM-DD):"));
        txtFechaDevolucion = new JTextField();
        panelSuperior.add(txtFechaDevolucion);

        add(panelSuperior, BorderLayout.NORTH);

        // ---------- BOTONES ----------
        JPanel panelBotones = new JPanel();
        btnAgregar = new JButton("Agregar Sanción");
        btnListar = new JButton("Listar Sanciones");
        btnBuscar = new JButton("Buscar por DNI");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnListar);
        panelBotones.add(btnBuscar);
        add(panelBotones, BorderLayout.CENTER);

        // ---------- ÁREA DE TEXTO ----------
        txtArea = new JTextArea();
        txtArea.setEditable(false);
        add(new JScrollPane(txtArea), BorderLayout.SOUTH);

        // ---------- EVENTOS ----------
        btnAgregar.addActionListener(e -> agregarSancion());
        btnListar.addActionListener(e -> listarSanciones());
        btnBuscar.addActionListener(e -> buscarSancionPorDni());
    }

    private void agregarSancion() {
        String dni = txtDni.getText().trim();
        String codigoLibro = txtLibro.getText().trim();
        String fechaStr = txtFechaDevolucion.getText().trim();

        Usuario usuario = buscarUsuario(dni);
        Prestamo prestamo = buscarPrestamo(codigoLibro);

        if (usuario == null || prestamo == null) {
            JOptionPane.showMessageDialog(this, "Usuario o préstamo no encontrado.");
            return;
        }

        try {
            LocalDate fechaDev = LocalDate.parse(fechaStr);
            Sancion sancion = new Sancion(usuario, prestamo, fechaDev);
            sancionDAO.agregar(sancion);
            JOptionPane.showMessageDialog(this, "Sanción registrada correctamente.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Formato de fecha inválido. Use AAAA-MM-DD.");
        }
    }

    private void listarSanciones() {
        txtArea.setText("");
        for (Sancion s : sancionDAO.listar()) {
            txtArea.append(s.toString() + "\n");
        }
    }

    private void buscarSancionPorDni() {
        String dni = txtDni.getText().trim();
        ArrayList<Sancion> lista = sancionDAO.buscarPorDni(dni);
        txtArea.setText("");
        if (lista.isEmpty()) {
            txtArea.setText("No se encontraron sanciones para el usuario con DNI: " + dni);
        } else {
            for (Sancion s : lista) {
                txtArea.append(s.toString() + "\n");
            }
        }
    }

    private Usuario buscarUsuario(String dni) {
        for (Usuario u : usuarios) {
            if (u.getDni().equalsIgnoreCase(dni)) return u;
        }
        return null;
    }

    private Prestamo buscarPrestamo(String codigoLibro) {
        for (Prestamo p : prestamos) {
            if (p.getLibro().getCodigo().equalsIgnoreCase(codigoLibro)) return p;
        }
        return null;
    }

    public static void main(String[] args) {
        ArrayList<Usuario> usuarios = new ArrayList<>();
        ArrayList<Prestamo> prestamos = new ArrayList<>();

        // Ejemplo de datos iniciales
        Usuario u1 = new Usuario("María Torres", "12345678", "Alumno");
        Libro l1 = new Libro("Cien años de soledad", "García Márquez", "L001");
        Prestamo p1 = new Prestamo(l1, u1);

        usuarios.add(u1);
        prestamos.add(p1);

        FrmSancion ventana = new FrmSancion(prestamos, usuarios);
        ventana.setVisible(true);
    }
}
