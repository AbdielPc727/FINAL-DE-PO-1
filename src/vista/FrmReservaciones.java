/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import clases.*;
import dao.*;
import java.awt.event.ActionEvent;
import javax.swing.*;

public class FrmReservaciones extends JFrame {
    private JTextField txtDni, txtNombre, txtCodigoSala, txtCodigoPC;
    private JButton btnReservarSala, btnReservarPC, btnListar;
    private JTextArea txtResultado;

    private ReservacionSalaDAO salaDAO = new ReservacionSalaDAO();
    private ReservacionComputadoraDAO pcDAO = new ReservacionComputadoraDAO();

    public FrmReservaciones() {
        setTitle("Gestión de Reservas - Biblioteca");
        setSize(500, 450);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lblDni = new JLabel("DNI:");
        lblDni.setBounds(30, 30, 100, 25);
        add(lblDni);

        txtDni = new JTextField();
        txtDni.setBounds(130, 30, 150, 25);
        add(txtDni);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 70, 100, 25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(130, 70, 150, 25);
        add(txtNombre);

        JLabel lblSala = new JLabel("Código Sala:");
        lblSala.setBounds(30, 110, 100, 25);
        add(lblSala);

        txtCodigoSala = new JTextField();
        txtCodigoSala.setBounds(130, 110, 150, 25);
        add(txtCodigoSala);

        JLabel lblPC = new JLabel("Código PC:");
        lblPC.setBounds(30, 150, 100, 25);
        add(lblPC);

        txtCodigoPC = new JTextField();
        txtCodigoPC.setBounds(130, 150, 150, 25);
        add(txtCodigoPC);

        btnReservarSala = new JButton("Reservar Sala");
        btnReservarSala.setBounds(300, 110, 150, 25);
        add(btnReservarSala);

        btnReservarPC = new JButton("Reservar PC");
        btnReservarPC.setBounds(300, 150, 150, 25);
        add(btnReservarPC);

        btnListar = new JButton("Ver Reservas");
        btnListar.setBounds(170, 190, 150, 25);
        add(btnListar);

        txtResultado = new JTextArea();
        txtResultado.setBounds(30, 230, 420, 150);
        txtResultado.setEditable(false);
        add(txtResultado);

        // Eventos
        btnReservarSala.addActionListener((ActionEvent e) -> reservarSala());
        btnReservarPC.addActionListener((ActionEvent e) -> reservarPC());
        btnListar.addActionListener((ActionEvent e) -> listarReservas());
    }

    private void reservarSala() {
        Usuario u = new Usuario(txtNombre.getText(), txtDni.getText());
        ReservacionSala r = new ReservacionSala(txtCodigoSala.getText(), u);
        salaDAO.agregar(r);
        JOptionPane.showMessageDialog(this, "Sala reservada correctamente.");
        limpiarCampos();
    }

    private void reservarPC() {
        Usuario u = new Usuario(txtNombre.getText(), txtDni.getText());
        ReservacionComputadora r = new ReservacionComputadora(txtCodigoPC.getText(), u);
        pcDAO.agregar(r);
        JOptionPane.showMessageDialog(this, "Computadora reservada correctamente.");
        limpiarCampos();
    }

    private void listarReservas() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Reservas de Salas ===\n");
        for (ReservacionSala r : salaDAO.listar()) sb.append(r).append("\n");
        sb.append("\n=== Reservas de Computadoras ===\n");
        for (ReservacionComputadora r : pcDAO.listar()) sb.append(r).append("\n");
        txtResultado.setText(sb.toString());
    }

    private void limpiarCampos() {
        txtCodigoSala.setText("");
        txtCodigoPC.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmReservaciones().setVisible(true));
    }
}
