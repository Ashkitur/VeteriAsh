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
public class Gato extends Especie implements Serializable{
   private String descripcion;

    public Gato(String descripcion, int codEspecie, String descripcionEspecie) {
        super(descripcionEspecie);
        this.descripcion = descripcion;
    }


    @Override
    public String toString() {
        return "Gato: " + descripcion + "\n";
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
   
  
   
}
