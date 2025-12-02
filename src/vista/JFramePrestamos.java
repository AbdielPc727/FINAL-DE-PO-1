/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vista;

import clases.Biblioteca;
import clases.Libro;
import clases.Prestamo;
import clases.Usuario;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class JFramePrestamos extends javax.swing.JFrame {

    ArrayList<Libro> listaLibros = new ArrayList<>();
    ArrayList<Prestamo> listaPrestamos = new ArrayList<>();
    
    DefaultTableModel modeloTabla;
    Biblioteca biblioteca = new Biblioteca();
    
    /**
     * Creates new form JFramePrestamos
     */
    public JFramePrestamos() {
        initComponents();
           cargarLibrosDesdeArchivo(); // Inicializa listaLibros
           modeloTabla = new DefaultTableModel(
        new String[] { "Código", "Título", "Usuario", "DNI", "Fecha/Hora" },
        0
    );
           cargarPrestamosDesdeArchivo();
    tablaPrestamos.setModel(modeloTabla);
            setLocationRelativeTo(null);
    }
    

private void cargarLibrosDesdeArchivo() {
    String ruta = "src/libros.txt"; // Ajusta la ruta 

    try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
        String linea;
        while ((linea = br.readLine()) != null) {
            String[] datos = linea.split(";");
            if (datos.length == 4) {
                Libro libro = new Libro(datos[0], datos[1], datos[2], datos[3]);
                listaLibros.add(libro);
            }
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error al leer libros.txt: " + e.getMessage());
    }
}
private void cargarPrestamosDesdeArchivo() {
    String ruta = "src/prestamos.txt"; // Ajusta ruta si es necesario

    try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
        String linea;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"); // <-- formato correcto

        while ((linea = br.readLine()) != null) {
            String[] datos = linea.split(";");

            if (datos.length == 5) {
                String codLibro = datos[0];
                String titulo = datos[1];
                String dni = datos[2];
                String nombre = datos[3];
                String fechaStr = datos[4];

                // Construcción de objetos
                Libro libro = new Libro(codLibro, titulo, "prestado");
                Usuario usuario = new Usuario(nombre, dni);

                // Parseo de la fecha con el formato correcto
                LocalDateTime fechaHora = LocalDateTime.parse(fechaStr, formatter);

                Prestamo prestamo = new Prestamo(libro, usuario, fechaHora);
                biblioteca.getPrestamos().add(prestamo);

                // Mostrar en tabla
                modeloTabla.addRow(new Object[]{
                    codLibro, titulo, nombre, dni, fechaStr
                });
            }
        }

    } catch (IOException | DateTimeParseException e) {
        JOptionPane.showMessageDialog(this, "Error al leer prestamos.txt: " + e.getMessage());
    }
}

private void guardarPrestamoEnArchivo(Prestamo prestamo) {
     String rutaArchivo = "src/prestamos.txt"; // Asegúrate de que esta ruta exista

    // 1. Guardar en archivo
    try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaArchivo, true))) {
        // Escribir en el mismo formato que leerás luego
        String linea = prestamo.getLibro().getCodigo() + ";" +
                       prestamo.getLibro().getTitulo() + ";" +
                       prestamo.getUsuario().getDni() + ";" +
                       prestamo.getUsuario().getNombre() + ";" +
                       prestamo.getFechaPrestamo().toString(); // formato ISO

        bw.write(linea);
        bw.newLine();
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error al guardar el préstamo: " + e.getMessage());
    }

    // 2. Agregar a la lista de préstamos de Biblioteca
    biblioteca.getPrestamos().add(prestamo);
}
private void actualizarEstadoLibro(String codigoLibro, String nuevoEstado) {
    String rutaArchivo = "src//libros.txt";
    List <String> lineasActualizadas = new ArrayList<>();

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
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        btnBuscar = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtDni = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaPrestamos = new javax.swing.JTable();
        btnVolver = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("DATOS PARA PRÉSTAMO");

        jLabel2.setText("Código");

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        jLabel3.setText("Nombre");

        jLabel4.setText("Dni");

        tablaPrestamos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(tablaPrestamos);

        btnVolver.setText("VOLVER");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });

        btnGuardar.setText("PRÉSTAMO");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnVolver)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel1)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addComponent(jLabel3)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addComponent(jLabel4)
                                        .addGap(34, 34, 34)))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtNombre)
                                    .addComponent(txtDni, javax.swing.GroupLayout.DEFAULT_SIZE, 171, Short.MAX_VALUE))
                                .addGap(81, 81, 81)))
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 714, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(36, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnBuscar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnGuardar)
                .addGap(48, 48, 48))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(btnBuscar)
                    .addComponent(btnGuardar))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtDni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(42, 42, 42)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37)
                .addComponent(btnVolver)
                .addContainerGap(37, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
       String codigo = txtCodigo.getText().trim();
        Libro encontrado = null;

    for (Libro l : listaLibros) {
        if (l.getCodigo().equalsIgnoreCase(codigo)) {
            encontrado = l;
            break;
        }
    }

    if (encontrado != null) {
        if (encontrado.isPrestado()) {
            JOptionPane.showMessageDialog(this, "Este libro ya está prestado.");
        } else {
            JOptionPane.showMessageDialog(this, "Libro encontrado: " + encontrado.getTitulo() + " y disponible");
        }
    } else {
        JOptionPane.showMessageDialog(this, "Libro no encontrado.");
    }

    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
       JFramePrincipal ventanaPrincipal = new JFramePrincipal();
    ventanaPrincipal.setLocationRelativeTo(this);
    ventanaPrincipal.setVisible(true);
    this.dispose(); 
    }//GEN-LAST:event_btnVolverActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        String codigo = txtCodigo.getText().trim();
    String nombre = txtNombre.getText().trim();
    String dni = txtDni.getText().trim();

    if (codigo.isEmpty() || nombre.isEmpty() || dni.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Complete todos los campos.");
        return;
    }

    Libro libroSeleccionado = null;
    for (Libro l : listaLibros) {
        if (l.getCodigo().equalsIgnoreCase(codigo) && !l.isPrestado()) {
            libroSeleccionado = l;
            break;
        }
    }

    if (libroSeleccionado == null) {
        JOptionPane.showMessageDialog(this, "Libro no disponible.");
        return;
    }

        Usuario usuario = new Usuario(nombre, dni);
        Prestamo prestamo = new Prestamo(libroSeleccionado, usuario);
    listaPrestamos.add(prestamo);

    // Cambia el estado del libro
    libroSeleccionado.setPrestado(true);
   
    // Agregar a la tabla
    modeloTabla.addRow(new Object[] {
        libroSeleccionado.getCodigo(),
        libroSeleccionado.getTitulo(),
        usuario.getNombre(),
        usuario.getDni(),
        prestamo.getFechaPrestamo()
    });
    
    guardarPrestamoEnArchivo(prestamo);
    actualizarEstadoLibro(codigo, "prestado");
    JOptionPane.showMessageDialog(this, "Préstamo registrado correctamente.");
    }//GEN-LAST:event_btnGuardarActionPerformed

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
            java.util.logging.Logger.getLogger(JFramePrestamos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(JFramePrestamos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(JFramePrestamos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(JFramePrestamos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new JFramePrestamos().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablaPrestamos;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
