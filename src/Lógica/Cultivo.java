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
public class Cultivo extends PruebaLabotario implements Serializable{
String despcripcion;

    public Cultivo(String despcripcion, int precio, String TipoPrueba, String Categoria, String Descripci) {
        super(precio, TipoPrueba, Categoria, Descripci);
        this.despcripcion = despcripcion;
    }

   
    public String getDespcripcion() {
        return despcripcion;
    }

    public void setDespcripcion(String despcripcion) {
        this.despcripcion = despcripcion;
    }
    
    
    
   
}
