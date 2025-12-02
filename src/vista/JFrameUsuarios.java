/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vista;

import clases.Usuario;
import clases.Biblioteca;
import clases.Libro;
import clases.Prestamo;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class JFrameUsuarios extends javax.swing.JFrame {
Biblioteca biblioteca = new Biblioteca();
    /**
     * Creates new form JFrameUsuarios
     */
    public JFrameUsuarios() {
        initComponents();
        cargarPrestamosDesdeArchivo();
        cargarLibrosDesdeArchivo();
    }

private void buscarPrestamosPorDNI(String dni) {
    //Biblioteca biblioteca = new Biblioteca();
    Usuario usuario = biblioteca.buscarUsuario(dni);
    if (usuario == null) {
        JOptionPane.showMessageDialog(this, "Usuario no encontrado");
        return;
    }

    ArrayList<Prestamo> prestamosUsuario = new ArrayList<>();
    for (Prestamo p : biblioteca.getPrestamos()) {
        if (p.getUsuario().getDni().equals(dni)) {
            prestamosUsuario.add(p);
        }
    }

    if (prestamosUsuario.isEmpty()) {
        JOptionPane.showMessageDialog(this, "El usuario no tiene préstamos activos.");
    } else {
        StringBuilder mensaje = new StringBuilder("Préstamos encontrados:\n");
        for (Prestamo p : prestamosUsuario) {
            mensaje.append("- ").append(p.getLibro().getTitulo()).append(" (Código: ")
                   .append(p.getLibro().getCodigo()).append(")\n");
        }

        int opcion = JOptionPane.showConfirmDialog(this, mensaje.toString() + "\n¿Desea devolver todos?",
                                                   "Confirmar devolución", JOptionPane.YES_NO_OPTION);

        if (opcion == JOptionPane.YES_OPTION) {
            for (Prestamo p : prestamosUsuario) {
                // 1. Actualizar en objeto
                biblioteca.devolverLibro(p.getLibro().getCodigo());

                // 2. Actualizar en libros.txt
                actualizarEstadoLibro(p.getLibro().getCodigo(), "disponible");
            }

            JOptionPane.showMessageDialog(this, "Libros devueltos con éxito.");
        }
    }
}
private void actualizarEstadoLibro(String codigoLibro, String nuevoEstado) {
    String rutaArchivo = "src/libros.txt";
    List<String> lineasActualizadas = new ArrayList<>();

    try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
        String linea;
        while ((linea = br.readLine()) != null) {
            String[] datos = linea.split(";");
            if (datos.length == 4 && datos[2].equals(codigoLibro)) {
                datos[3] = nuevoEstado;
                linea = String.join(";", datos);
            }
            lineasActualizadas.add(linea);
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error leyendo libros.txt: " + e.getMessage());
        return;
    }

    try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaArchivo))) {
        for (String l : lineasActualizadas) {
            bw.write(l);
            bw.newLine();
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error escribiendo libros.txt: " + e.getMessage());
    }
}
private void cargarPrestamosDesdeArchivo() {
    String ruta = "src/prestamos.txt";
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
        String linea;
        while ((linea = br.readLine()) != null) {
            String[] datos = linea.split(";");

            if (datos.length == 5) {
                String codLibro = datos[0];
                String titulo = datos[1];
                String dni = datos[2];
                String nombre = datos[3];
                String fechaStr = datos[4];

                Libro libro = new Libro(codLibro, titulo, "prestado");
                Usuario usuario = new Usuario(nombre, dni);
                LocalDateTime fechaHora = LocalDateTime.parse(fechaStr, formatter);

                // Agregar usuario si aún no existe
                if (biblioteca.buscarUsuario(dni) == null) {
                    biblioteca.agregarUsuario(usuario);
                }

                Prestamo prestamo = new Prestamo(libro, usuario, fechaHora);
                biblioteca.getPrestamos().add(prestamo);
            }
        }

    } catch (IOException | DateTimeParseException e) {
        JOptionPane.showMessageDialog(this, "Error al leer prestamos.txt: " + e.getMessage());
    }
}
private void cargarLibrosDesdeArchivo() {
    String ruta = "src/libros.txt";

    try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
        String linea;
        while ((linea = br.readLine()) != null) {
            String[] datos = linea.split(";");
            if (datos.length == 4) {
                String titulo = datos[0];
                String autor = datos[1];
                String isbn = datos[2];  // Usamos como código
                String estado = datos[3];

                Libro libro = new Libro(titulo, autor, isbn, estado);

                // Evitar duplicados
                if (biblioteca.buscarLibro(isbn) == null) {
                    biblioteca.agregarLibro(libro);
                }
            }
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error al leer libros.txt: " + e.getMessage());
    }
}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        btnBuscar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        txtDni = new javax.swing.JTextField();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("DEVOLUCIÓN LIBRO");

        btnBuscar.setText("BUSCAR");
        btnBuscar.setToolTipText("");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        jLabel2.setText("DNI");

        btnVolver.setText("VOLVER");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(152, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(149, 149, 149))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnVolver))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(56, 56, 56)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtDni)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnBuscar)))
                .addGap(66, 66, 66))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBuscar)
                    .addComponent(jLabel2)
                    .addComponent(txtDni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 33, Short.MAX_VALUE)
                .addComponent(btnVolver)
                .addGap(27, 27, 27))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
       buscarPrestamosPorDNI(txtDni.getText().trim());
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        JFramePrincipal ventanaPrincipal = new JFramePrincipal();
    ventanaPrincipal.setLocationRelativeTo(this);
    ventanaPrincipal.setVisible(true);
    this.dispose(); 
    }//GEN-LAST:event_btnVolverActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(JFrameUsuarios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(JFrameUsuarios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(JFrameUsuarios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(JFrameUsuarios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new JFrameUsuarios().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JTextField txtDni;
    // End of variables declaration//GEN-END:variables
}
