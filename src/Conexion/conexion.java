/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

/**
 *
 * @author lorec
 */
public class conexion {
    Connection conectar = null; // Reiniciando la conexion
    // Credenciales
    String usuario = "postgres";
    String password = "Fort14nite.";
    String db = "Biblioteca";
    String ip = "localhost";
    String puerto = "5432";
    // URL o cadena, driver
    String cadena = "jdbc:postgresql://" + ip + ":" + puerto + "/" + db;

    public Connection establecerconexion() {
        try {
            Class.forName("org.postgresql.Driver"); // Intentado conectarme con la base de datos
            conectar = DriverManager.getConnection(cadena, usuario, password);
            // JOptionPane.showMessageDialog(null, "Se a conectado exitosamente la BD");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se a conectado exitosamente la BD: " + e.toString());
            e.printStackTrace();
        }
        return conectar;
    }
}
