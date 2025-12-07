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
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author lorec
 */
public class Catalogo {
    int id_libro,year,edicion;
    String nombreL,nombreA,ISBN,RFC_edi,pais;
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

    public String getNombreA() {
        return nombreA;
    }

    public void setNombreA(String nombreA) {
        this.nombreA = nombreA;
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

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }
    /**
     * Carga todos los clientes en una JTable.
     */
    public void mostrarCatalogo(JTable tabla){
        conexion c = new conexion();
        c.establecerconexion();
        DefaultTableModel modelo=new DefaultTableModel();//
        String sql="";
        modelo.addColumn("ID Libro");//
        modelo.addColumn("Titulo");//
        modelo.addColumn("Autor");//Nombre de las columnas
        modelo.addColumn("ISBN");
        modelo.addColumn("Año");
        modelo.addColumn("Edicion");
        modelo.addColumn("RFC_Editorial");
        modelo.addColumn("Pais");
        tabla.setModel(modelo);//
        sql="SELECT l.id_libro, l.nombre,a.nombre,l.ISBN,l.anio,l.edicion,l.RFC_editorial,e.pais from Biblioteca_Escolar.libro l\n" +
"INNER JOIN Biblioteca_Escolar.libro_autor la ON la.id_libro=l.id_libro\n" +
"INNER JOIN Biblioteca_Escolar.autor a ON a.id_autor=la.id_autor\n" +
"INNER JOIN Biblioteca_Escolar.editorial e ON l.RFC_editorial=e.RFC;"; //Consulta sql
        String[] datos=new String[8]; ///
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
                datos[7]=rs.getString(8);
                modelo.addRow(datos);
            }
            tabla.setModel(modelo);
        }catch(Exception e){
            //System.out.println("Error");
            JOptionPane.showMessageDialog(null,"Error"+e);
        
        }        
    }
    /**
     * Búsqueda global por cualquier campo.
     */
    public void buscarGlobal(JTable tabla, String textoBuscado) {
        conexion c = new conexion();
        DefaultTableModel modelo = new DefaultTableModel(
            new String[]{"ID", "Nombre","NombreA", "ISBN", "Anio", "Edicion", "RFC","Pais"}, 0
        );
        String sql = 
"SELECT l.id_libro, l.nombre, a.nombre, l.ISBN, l.anio, l.edicion, l.RFC_editorial, e.pais " +
"FROM Biblioteca_Escolar.libro l " +
"INNER JOIN Biblioteca_Escolar.libro_autor la ON la.id_libro = l.id_libro " +
"INNER JOIN Biblioteca_Escolar.autor a ON a.id_autor = la.id_autor " +
"INNER JOIN Biblioteca_Escolar.editorial e ON l.RFC_editorial = e.RFC " +
"WHERE CAST(l.id_libro AS TEXT) LIKE ? OR LOWER(l.nombre) LIKE ? OR LOWER(a.nombre) LIKE ? " +
"OR LOWER(l.ISBN) LIKE ? OR CAST(l.anio AS TEXT) LIKE ? OR CAST(l.edicion AS TEXT) LIKE ? " +
"OR LOWER(l.RFC_editorial) LIKE ? OR LOWER(e.pais) LIKE ?";


        /*String sql = "SELECT l.id_libro, l.nombre,a.nombre,l.ISBN,l.anio,l.edicion,l.RFC_editorial,e.pais from Biblioteca_Escolar.libro l\n" +
"INNER JOIN Biblioteca_Escolar.libro_autor la ON la.id_libro=l.id_libro\n" +
"INNER JOIN Biblioteca_Escolar.autor a ON a.id_autor=la.id_autor\n" +
"INNER JOIN Biblioteca_Escolar.editorial e ON l.RFC_editorial=e.RFC"
                + "WHERE " +
                     "CAST(l.id_libro AS TEXT) LIKE ? OR LOWER(l.nombre) LIKE ? "
                + "OR LOWER(a.nombre) LIKE ? OR LOWER(isbn) LIKE ? OR " +
                     "CAST(anio AS TEXT) LIKE ? OR CAST(edicion AS TEXT) LIKE ? OR LOWER(rfc_editorial) LIKE ? OR LOWER(e.pais) LIKE ? ";*/

        String patron = "%" + textoBuscado.toLowerCase() + "%";

        try (Connection con = c.establecerconexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            for (int i = 1; i <= 8; i++) {
                ps.setString(i, patron);
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Object[] fila = {
                    rs.getInt("id_libro"),
                    rs.getString("nombre"),
                    rs.getString("a.nombre"),
                    rs.getString("isbn"),
                    rs.getString("anio"),
                    rs.getString("edicion"),
                    rs.getString("rfc_editorial"),
                    rs.getString("e.pais")
                };
                modelo.addRow(fila);
            }

            tabla.setModel(modelo);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar libro: " + e.getMessage());
        }
    }
    
}
