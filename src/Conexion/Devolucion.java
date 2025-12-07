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
public class Devolucion {
    int multa,folio_pres,id_Libro;
    Date fecha_dev;
    public int getMulta() {
        return multa;
    }

    public void setMulta(int multa) {
        this.multa = multa;
    }

    public int getFolio_pres() {
        return folio_pres;
    }

    public void setFolio_pres(int folio_pres) {
        this.folio_pres = folio_pres;
    }

    public int getId_Libro() {
        return id_Libro;
    }

    public void setId_Libro(int id_Libro) {
        this.id_Libro = id_Libro;
    }

    public Date getFecha_dev() {
        return fecha_dev;
    }

    public void setFecha_dev(Date fecha_dev) {
        this.fecha_dev = fecha_dev;
    }
    public void mostrardevoluciones(JTable tabla){
        conexion c=new conexion();
        c.establecerconexion();
        DefaultTableModel modelo=new DefaultTableModel();//
        String sql="";
        modelo.addColumn("Multa");//
        modelo.addColumn("Fecha Devolucion");//
        modelo.addColumn("Folio Prestamo");//Nombre de las columnas
        modelo.addColumn("ID Libro");
        tabla.setModel(modelo);//
        sql="SELECT * FROM Biblioteca_Escolar.Devolucion"; //Consulta sql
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