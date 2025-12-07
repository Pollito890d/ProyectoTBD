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
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author lorec
 */
public class Libros {
    int id_libro,year,edicion,cantidad;
    String nombreL,ISBN,RFC_edi;

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    public int getId_libro() {
        return id_libro;
    }

    public void setId_libro(int id_libro) {
        this.id_libro = id_libro;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getEdicion() {
        return edicion;
    }

    public void setEdicion(int edicion) {
        this.edicion = edicion;
    }

    public String getNombreL() {
        return nombreL;
    }

    public void setNombreL(String nombreL) {
        this.nombreL = nombreL;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public String getRFC_edi() {
        return RFC_edi;
    }

    public void setRFC_edi(String RFC_edi) {
        this.RFC_edi = RFC_edi;
    }

    /**
     * Carga todos los libros en una JTable.
     */
    public void mostrarLibros(JTable tabla){
        conexion c=new conexion();
        c.establecerconexion();
        DefaultTableModel modelo=new DefaultTableModel();//
        String sql="";
        //Nombre de las columnas
        modelo.addColumn("ID Libro");//
        modelo.addColumn("Titulo");//   
        modelo.addColumn("ISBN");
        modelo.addColumn("Año");
        modelo.addColumn("Edicion");
        modelo.addColumn("Cantidad");
        modelo.addColumn("RFC_Editorial");
        tabla.setModel(modelo);//
        sql="SELECT * FROM Biblioteca_Escolar.libro"; //Consulta sql
        String[] datos=new String[7]; ///
        Statement st;
        try{//Todo del try es importante
            st=c.establecerconexion().createStatement(); //Conexion que accede al metodo de conexion 
            ResultSet rs=st.executeQuery(sql);
            while(rs.next()){
                datos[0]=rs.getString(1);
                datos[1]=rs.getString(2);
                datos[2]=rs.getString(3);
                datos[3]=rs.getString(4);
                datos[4]=rs.getString(5);
                datos[5]=rs.getString(6);
                datos[6]=rs.getString(7);
                modelo.addRow(datos);
            }
            tabla.setModel(modelo);
        }catch(Exception e){
            //System.out.println("Error");
            JOptionPane.showMessageDialog(null,"Error"+e);
        
        }        
    }
    /**
     * Inserta un nuevo libro usando los campos de entrada del formulario.
     * 
     */
    public void registrarLibro(JTextField cajaIDLibro, JTextField cajaNombre, JTextField cajaISBN, JTextField cajaYear, JTextField cajaEdicion,JTextField cajacantidad,JTextField cajaRFC) {
        id_libro = Integer.parseInt(cajaIDLibro.getText());
        nombreL = cajaNombre.getText();
        ISBN = cajaISBN.getText();
        year =Integer.parseInt(cajaYear.getText());
        edicion = Integer.parseInt(cajaEdicion.getText());
        cantidad = Integer.parseInt(cajacantidad.getText());
        RFC_edi = cajaRFC.getText();
        

        conexion c = new conexion();
        String sql = "INSERT INTO Biblioteca_Escolar.libro (id_libro, nombre, ISBN, anio, edicion,cantidad,RFC_editorial) VALUES (?, ?, ?, ?, ?,?,?)";

        try (Connection con = c.establecerconexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id_libro);
            ps.setString(2, nombreL);
            ps.setString(3, ISBN);
            ps.setInt(4, year);
            ps.setInt(5, edicion);
            ps.setInt(6, cantidad);
            ps.setString(7, RFC_edi);

            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Libro registrado correctamente.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al registrar Libro: " + e.getMessage());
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

    /**
     * Elimina un libro por su ID.
     */
    public void eliminarLibro(int id) {
        conexion c = new conexion();
        String sql = "DELETE FROM Biblioteca_Escolar.libro WHERE id_libro = ?";

        try (Connection con = c.establecerconexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int filas = ps.executeUpdate();

            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "Libro eliminado correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró el libro.");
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

        String sql = "SELECT id_libro, nombre, isbn, anio, edicion,cantidad, rfc_editorial FROM Biblioteca_Escolar.libro WHERE " +
                     "CAST(id_libro AS TEXT) LIKE ? OR LOWER(nombre) LIKE ? OR LOWER(isbn) LIKE ? OR " +
                     "CAST(anio AS TEXT) LIKE ? OR CAST(edicion AS TEXT) LIKE ? OR CAST(cantidad AS TEXT) LIKE ? OR LOWER(rfc_editorial) LIKE ?";

        String patron = "%" + textoBuscado.toLowerCase() + "%";

        try (Connection con = c.establecerconexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            for (int i = 1; i <= 7; i++) {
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
                    rs.getString("cantidad"),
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
