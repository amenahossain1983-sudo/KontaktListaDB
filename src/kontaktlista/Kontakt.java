/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontaktlista;

import java.io.Serializable;
import java.util.Scanner;

/**
 *
 * @author afnka01
 */
public class Kontakt implements Serializable
 {

  
    private String namn;
    private String efternamn;
    private String telefon;
    
    public Kontakt(String n, String e, String t) {
    this.namn=n;
    this.efternamn=e;
    this.telefon=t;
    }
    
    public Kontakt(String n, String t) {
    
    this.namn=n;
    this.efternamn="";
    this.telefon=t;
    }
    public void setNamn(String n) {
        this.telefon=n;
        
    }
    public void setefternamn(String e) {
        this.telefon=e;
    
}

    public void settelefon(String t) {
        this.telefon=t;
    }
    public String getNamn() {
        return this.namn;
    }
    public String getEfternamn() {
        return this.efternamn;
}
    public String getTelefon() {
        return this.telefon;
    }
}