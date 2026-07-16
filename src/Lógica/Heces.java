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
public class Heces extends PruebaLabotario implements Serializable{
     private String descripcion;   

    public Heces(String descripcion, int precio, String TipoPrueba, String Categoria, String Descripci) {
        super(precio, TipoPrueba, Categoria, Descripci);
        this.descripcion = descripcion;
    }

 
  

   
    @Override
    public String toString() {
        return "Examen de heces: " + super.toString() + "\n";
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
 
   
            
}
