/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Conexion;
import Conexion.conexion;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author lorec
 */
public class Prestamo {
    int folio_pres,no_usuario;
    Date fecha;
    String RFC_Bibl;

    public int getFolio_pres() {
        return folio_pres;
    }

    public void setFolio_pres(int folio_pres) {
        this.folio_pres = folio_pres;
    }

    public int getNo_usuario() {
        return no_usuario;
    }

    public void setNo_usuario(int no_usuario) {
        this.no_usuario = no_usuario;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getRFC_Bibl() {
        return RFC_Bibl;
    }

    public void setRFC_Bibl(String RFC_Bibl) {
        this.RFC_Bibl = RFC_Bibl;
    }
    
public void mostrarPrestamos(JTable tabla){
        conexion c=new conexion();
        c.establecerconexion();
        DefaultTableModel modelo=new DefaultTableModel();//
        String sql="";
        modelo.addColumn("Folio Prestamo");//
        modelo.addColumn("No. Usuario");//
        modelo.addColumn("Fecha");//
        modelo.addColumn("RFC Bibliotecario");
        tabla.setModel(modelo);//
        sql="SELECT * FROM Biblioteca_Escolar.Prestamo"; //Consulta sql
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
}
