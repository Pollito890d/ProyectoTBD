/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Conexion;
import Conexion.conexion;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author lorec
 */
public class usuarios {
    int no;
    String tel="";
    String dom="";
    String nom="";

    public int getNo() {
        return no;
    }

    public void setNo(int no) {
        this.no = no;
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
    public void mostrarusuario(JTable tabla){
        conexion c = new conexion();
        c.establecerconexion();
        DefaultTableModel modelo=new DefaultTableModel();//
        String sql="";
        modelo.addColumn("No Usuario");//
        modelo.addColumn("Telefono");//
        modelo.addColumn("Domicilio");//Nombre de las columnas
        modelo.addColumn("Nombre");
        tabla.setModel(modelo);//
        sql="SELECT * FROM Biblioteca_Escolar.Usuario"; //Consulta sql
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
