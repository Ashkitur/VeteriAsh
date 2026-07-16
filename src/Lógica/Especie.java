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
public class Especie implements Serializable{
    private int codEspecie;  
    private static int contadorEspecie = 1;  // Contador de especies
    private String descripcionEspecie;
    private Raza raza;

    // Constructor que asigna el código automáticamente
    public Especie(String descripcionEspecie) {
        this.codEspecie = contadorEspecie++;  // Asigna el código y luego incrementa el contador
        this.descripcionEspecie = descripcionEspecie;
    }

    public int getCodEspecie() {
        return codEspecie;
    }

    public void setCodEspecie(int codEspecie) {
        this.codEspecie = codEspecie;
    }

    public static int getContadorEspecie() {
        return contadorEspecie;
    }

    public static void setContadorEspecie(int contadorEspecie) {
        Especie.contadorEspecie = contadorEspecie;
    }

    public String getDescripcionEspecie() {
        return descripcionEspecie;
    }

    public void setDescripcionEspecie(String descripcionEspecie) {
        this.descripcionEspecie = descripcionEspecie;
    }

    public Raza getRaza() {
        return raza;
    }

    public void setRaza(Raza raza) {
        this.raza = raza;
    }

    
    
    @Override
    public String toString() {
        return descripcionEspecie;
    }


}
