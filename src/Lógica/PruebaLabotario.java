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
public class PruebaLabotario implements Serializable{
    private static int contar = 0;  // Debería ser estático para que incremente con cada instancia creada
    private int cantPrueba;
    private int numPrueba;
    private int precio;
    private String TipoPrueba;
    private String Categoria;
    private String Descripcion;

    public PruebaLabotario(int precio, String TipoPrueba, String Categoria, String Descripci) {
    this.numPrueba = contar++; // Solo una asignación
    this.precio = precio;
    this.TipoPrueba = TipoPrueba;
    this.Categoria = Categoria;
    this.Descripcion = Descripci;
}

 public int getNumPrueba() {
    return numPrueba;
}

// Método estático para establecer el contador
public static void setContar(int valor) {
    contar = valor;
}

    public int getCantPrueba() {
        return cantPrueba;
    }

    public void setCantPrueba(int cantPrueba) {
        this.cantPrueba = cantPrueba;
    }

  
    public void setNumPrueba(int numPrueba) {
        this.numPrueba = numPrueba;
    }

    public double getPrecio() {
        return precio;
    }

   
    public int getContar() {
        return contar;
    }

    
    public String getTipoPrueba() {
        return TipoPrueba;
    }

    public void setTipoPrueba(String TipoPrueba) {
        this.TipoPrueba = TipoPrueba;
    }

    public String getCategoria() {
        return Categoria;
    }

    public void setCategoria(String Categoria) {
        this.Categoria = Categoria;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String Descripcion) {
        this.Descripcion = Descripcion;
    }

    
    
    @Override
    public String toString() {
            return Categoria + " " + TipoPrueba + " Precio: " + precio;
    }
    
   
    
    
    
    
}
