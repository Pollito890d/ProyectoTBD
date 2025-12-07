/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Conexion;

import java.util.Date;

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
}
