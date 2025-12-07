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
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author lorec
 */
public class Aval {
    int id_aval,id_usuario;
    String nombreA,nombreU;

    public String getNombreA() {
        return nombreA;
    }

    public void setNombreA(String nombreA) {
        this.nombreA = nombreA;
    }

    public String getNombreU() {
        return nombreU;
    }

    public void setNombreU(String nombreU) {
        this.nombreU = nombreU;
    }
    public int getId_aval() {
        return id_aval;
    }

    public void setId_aval(int id_aval) {
        this.id_aval = id_aval;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }
    /**
     * Carga todos los libros en una JTable.
     */
    public void mostrarAval(JTable tabla){
        conexion c = new conexion();
        c.establecerconexion();
        DefaultTableModel modelo=new DefaultTableModel();//
        String sql="";
        //Nombre de las columnas
        modelo.addColumn("ID Aval");//
        modelo.addColumn("Nombre Aval");
        modelo.addColumn("ID Usuario");//   
        modelo.addColumn("Nombre usuario");
        tabla.setModel(modelo);//
        sql="SELECT a.id_aval,u.nombre, a.id_usuario,u.nombre FROM Biblioteca_Escolar.Aval a\n" +
"INNER JOIN Biblioteca_Escolar.Usuario u ON a.id_aval=u.no_usuario;"; //Consulta sql
        String[] datos=new String[4]; ///
        Statement st;
        try{//Todo del try es importante
            st=c.establecerconexion().createStatement(); //Conexion que accede al metodo de conexion 
            ResultSet rs=st.executeQuery(sql);
            while(rs.next()){
                datos[0]=rs.getString(1);
                datos[1]=rs.getString(2);
                datos[2]=rs.getString(3);
                datos[3]=rs.getString(4);           
                modelo.addRow(datos);
            }
            tabla.setModel(modelo);
        }catch(Exception e){
            //System.out.println("Error");
            JOptionPane.showMessageDialog(null,"Error"+e);
        
        }        
    }
    /**
     * Inserta un nuevo aval usando los campos de entrada del formulario.
     * cajaIDAval;
    private javax.swing.JTextField cajaIDUs;
     */
    public void registrarAval(JTextField cajaIDAval, JTextField cajaIDUs) {
        id_aval = Integer.parseInt(cajaIDAval.getText());
        id_usuario = Integer.parseInt(cajaIDUs.getText());
        
        conexion c = new conexion();
        String sql = "INSERT INTO Biblioteca_Escolar.Aval (id_aval, id_usuario) VALUES (?, ?)";

        try (Connection con = c.establecerconexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id_aval);
            ps.setInt(2, id_usuario);
            /*ps.setString(3, ISBN);
            ps.setInt(4, year);
            ps.setInt(5, edicion);
            ps.setString(6, RFC_edi);*/

            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Aval registrado correctamente.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al registrar Aval: " + e.getMessage());
        }
    }
    /**
     * Actualiza los datos de un aval, incluyendo su ID si es válido.
     */
    /*public void actualizarAvalo(int idAnterior, int idNuevo, String nombreL, String ISBN, int year, int edicion, String RFC) {
        Conexion c = new Conexion();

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
            String sql = "UPDATE Biblioteca_Escolar.libro SET id_libro=?, nombre=?, ISBN=?, anio=?, edicion=?,RFC_editorial=? WHERE id_libro=?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, idNuevo);
                ps.setString(2, nombreL);
                ps.setString(3, ISBN);
                ps.setInt(4, year);
                ps.setInt(5, edicion);
                ps.setString(6, RFC);
                ps.setInt(7, idAnterior);
                ps.executeUpdate();
            }

            JOptionPane.showMessageDialog(null, "Libro modificado correctamente.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al modificar Libro: " + e.getMessage());
        }
    }*/

    /**
     * Elimina un aval por su ID.
     */
    public void eliminarAval(int id) {
        conexion c = new conexion();
        String sql = "DELETE FROM Biblioteca_Escolar.Aval WHERE id_aval = ?";

        try (Connection con = c.establecerconexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int filas = ps.executeUpdate();

            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "Aval eliminado correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró el Aval.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar libro: " + e.getMessage());
        }
    }

    /**
     * Búsqueda global por cualquier campo.
     */
    public void buscarGlobal(JTable tabla, String textoBuscado) {
        conexion c = new conexion();
        DefaultTableModel modelo = new DefaultTableModel(
            new String[]{"ID", "Nombre", "ISBN", "Anio", "Edicion", "RFC"}, 0
        );

        String sql = "SELECT id_libro, nombre, isbn, anio, edicion, rfc_editorial FROM Biblioteca_Escolar.libro WHERE " +
                     "CAST(id_libro AS TEXT) LIKE ? OR LOWER(nombre) LIKE ? OR LOWER(isbn) LIKE ? OR " +
                     "CAST(anio AS TEXT) LIKE ? OR CAST(edicion AS TEXT) LIKE ? OR LOWER(rfc_editorial) LIKE ?";

        String patron = "%" + textoBuscado.toLowerCase() + "%";

        try (Connection con = c.establecerconexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            for (int i = 1; i <= 6; i++) {
                ps.setString(i, patron);
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Object[] fila = {
                    rs.getInt("id_libro"),
                    rs.getString("nombre"),
                    rs.getString("isbn"),
                    rs.getString("anio"),
                    rs.getString("edicion"),
                    rs.getString("rfc_editorial")
                };
                modelo.addRow(fila);
            }

            tabla.setModel(modelo);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar libro: " + e.getMessage());
        }
    }
}
