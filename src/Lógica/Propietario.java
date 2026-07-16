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
public class Propietario implements Serializable{
  private String nombrePro;
private String direccion;
private String telefono;

    public Propietario(String nombrePro, String direccion, String telefono) {
        this.nombrePro = nombrePro;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        StringBuilder si = new StringBuilder();
        si.append("Propietario: " + nombrePro).append("\n");
        si.append("Dirección: " + direccion).append("\n");
        si.append("Teléfono: " + telefono).append("\n");
        
        
        return si.toString();
    }

    public String getNombrePro() {
        return nombrePro;
    }

    public void setNombrePro(String nombrePro) {
        this.nombrePro = nombrePro;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

  

}
