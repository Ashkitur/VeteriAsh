/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lógica;

import Enums.Estado;
import java.io.Serializable;

/**
 *
 * @author Ashkitur
 */
public class Evaluacion implements Serializable{
  private String descripcion;
    private StringBuffer observacion;
    private Estado estado;

    // Constructor
    public Evaluacion(String descripcion, Estado estado) {
        this.descripcion = descripcion;
        this.estado = estado;
        this.observacion = new StringBuffer();
    }

    // Getters y setters
    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public StringBuffer getObservacion() {
        return observacion;
    }

    public void setObservacion(StringBuffer observacion) {
        this.observacion = observacion;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

   public void agregarObservacion(String nuevaObservacion) {
        // Si ya hay observaciones previas, agregar un salto de línea
        if (observacion.length() > 0) {
            observacion.append("\n");
        }
        observacion.append(nuevaObservacion);
    }

  @Override
    public String toString() {
        String resultado = "Evaluación de la última Cita:\n";
        resultado += "Descripción: " + descripcion + "\n";
        resultado += "Estado: " + estado + "\n";
        resultado += "Observaciones:\n";

        if (observacion.length() > 0) {
            String[] todasLasObservaciones = observacion.toString().split("\n");
            
            for (String unaObservacion : todasLasObservaciones) {
                resultado += "  - " + unaObservacion + "\n";
            }
        } else {
            resultado += "  Sin observaciones\n";
        }

        return resultado;
    }
    
    
}
 

