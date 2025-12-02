/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    // Datos de conexión a tu SQL Server
    private static final String URL = "jdbc:sqlserver://DESKTOP-LR59KAP\\SQLEXPRESS:1433;databaseName=biblioteca_db;encrypt=false;";
    private static final String USER = "sa";
    private static final String PASS = "REVELACION12";

    // Método para obtener la conexión
    public static Connection getConexion() {
        Connection conexion = null;
        try {
            // Cargar el driver de SQL Server
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            
            // Intentar conectar
            conexion = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("✅ Conexión exitosa a la base de datos biblioteca_db.");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ No se encontró el driver JDBC de SQL Server.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ Error al conectar con la base de datos biblioteca_db:");
            e.printStackTrace();
        }
        return conexion;
    }

    // Método de prueba rápida (puedes ejecutarlo con Shift + F6)
    public static void main(String[] args) {
        Connection conn = getConexion();
        if (conn != null) {
            System.out.println("✔️ Prueba completada correctamente.");
        } else {
            System.out.println("⚠️ No se pudo establecer la conexión.");
        }
    }
}