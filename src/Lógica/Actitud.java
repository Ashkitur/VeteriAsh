/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lógica;

import java.io.Serializable;

/**
 *
 * @author Ashkitur
 */
public class Actitud implements Serializable{
 
private String actitud;

    public Actitud(String actitud) {
        this.actitud = actitud;
    }

    @Override
    public String toString() {
        return  actitud;
    }

    public String getActitud() {
        return actitud;
    }

    public void setActitud(String actitud) {
        this.actitud = actitud;
    }


    
    
    
    
    
    
    
}
