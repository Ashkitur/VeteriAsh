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
public class Motivo implements Serializable{
  private boolean AplicaExamen;
  private String descripcion;
  private double precio;
  private String Tipo;

    public Motivo(boolean AplicaExamen, String descripcion, double precio) {
        this.AplicaExamen = AplicaExamen;
        this.descripcion = descripcion;
        this.precio = precio;
        this.Tipo = "";
    }

    public boolean isAplicaExamen() {
        return AplicaExamen;
    }

    public void setAplicaExamen(boolean AplicaExamen) {
        this.AplicaExamen = AplicaExamen;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
 
    @Override
    public String toString() {
        return  descripcion + "(Precio: " + precio + ")";
    }

    public String getTipo() {
        return Tipo;
    }

    public void setTipo(String Tipo) {
        this.Tipo = Tipo;
    }
          
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
