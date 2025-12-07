/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Conexion;
import Conexion.conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/**
 *
 * @author lorec
 */
public class Estudiante {
    int no,semestre,matricula;
    String tel="";
    String dom="";
    String nom="";
    String carrera;

    public int getNo() {
        return no;
    }

    public void setNo(int no) {
        this.no = no;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getDom() {
        return dom;
    }

    public void setDom(String dom) {
        this.dom = dom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }
    /**
     * Inserta un nuevo estudiante usando los campos de entrada del formulario.
     * Carrera;
    private javax.swing.JTextField Domicilio;
    private javax.swing.JTextField Matricula;
    private javax.swing.JTextField NomUsuario;
    private javax.swing.JTextField Nombre;
    private javax.swing.JTextField Semestre;
    private javax.swing.JTextField Telefono;
     */
    public void registrarEstudiante(JTextField NoUsuario, JTextField Telefono, JTextField Domicilio, JTextField Nombre, JTextField Matricula,JTextField Carrera,JTextField Semestre) {
        no = Integer.parseInt(NoUsuario.getText());
        tel = Telefono.getText();
        dom = Domicilio.getText();
        nom = Nombre.getText();
        matricula = Integer.parseInt(Matricula.getText());
        carrera = Carrera.getText();
        semestre = Integer.parseInt(Semestre.getText());
        
        conexion c = new conexion();
        String sql1 = "INSERT INTO Biblioteca_Escolar.Usuario (no_usuario,tel_contacto,domicilio, nombre) VALUES (?, ?, ?, ?)";
        String sql2 = "INSERT INTO Biblioteca_Escolar.Estudiante (no_usuario,matricula,carrera,semestre) VALUES (?, ?, ?, ?)";

        try (Connection con = c.establecerconexion();
             PreparedStatement ps = con.prepareStatement(sql1)) {

            ps.setInt(1, no);
            ps.setString(2, tel);
            ps.setString(3, dom);
            ps.setString(4, nom);

            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Usuario registrado correctamente.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al registrar usuario: " + e.getMessage());
        }
        
        try (Connection con = c.establecerconexion();
             PreparedStatement ps = con.prepareStatement(sql2)) {

            ps.setInt(1, no);
            ps.setInt(2, matricula);
            ps.setString(3, carrera);
            ps.setInt(4, semestre);

            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Estudiante registrado correctamente.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al registrar estudiante: " + e.getMessage());
        }
    }
    /**
     * Actualiza los datos de un libro, incluyendo su ID si es válido.
     */
    public void actualizarLibro(int idAnterior, int idNuevo, String nombreL, String ISBN, int year, int edicion,int cantidad, String RFC) {
        conexion c = new conexion();

        try (Connection con = c.establecerconexion()) {

            // Verifica si el nuevo ID ya existe y no es el mismo libro
            String checkSql = "SELECT COUNT(*) FROM Biblioteca_Escolar.libro WHERE id_libro = ? AND id_libro <> ?";
            try (PreparedStatement checkPs = con.prepareStatement(checkSql)) {
                checkPs.setInt(1, idNuevo);
                checkPs.setInt(2, idAnterior);
                ResultSet rs = checkPs.executeQuery();
                rs.next();

                if (rs.getInt(1) > 0) {
                    JOptionPane.showMessageDialog(null, "El ID nuevo ya existe. Por favor, elige otro.");
                    return;
                }
            }

            // Ejecutar actualización
            String sql = "UPDATE Biblioteca_Escolar.libro SET id_libro=?, nombre=?, ISBN=?, anio=?, edicion=?,cantidad =?,RFC_editorial=? WHERE id_libro=?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, idNuevo);
                ps.setString(2, nombreL);
                ps.setString(3, ISBN);
                ps.setInt(4, year);
                ps.setInt(5, edicion);
                ps.setInt(6, cantidad);
                ps.setString(7, RFC);
                ps.setInt(8, idAnterior);
                ps.executeUpdate();
            }

            JOptionPane.showMessageDialog(null, "Libro modificado correctamente.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al modificar Libro: " + e.getMessage());
        }
    }
}
