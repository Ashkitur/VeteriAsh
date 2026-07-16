/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lógica;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

/**
 *
 * @author Ashkitur
 */
public class Cita implements Serializable{
   private LocalDate fechaCita;
    private ArrayList<Actitud> actitudes;
    private ArrayList<Condicion> condiciones;
    private String diagnostico;
    private ArrayList<Evaluacion> evaluaciones;
    private int frecuenciaCardiaca;
    private int frecuenciaRespiratoria;
    private String indicaciones;
    private ArrayList<PruebaLabotario> pruebasLaboratorio;
    private ArrayList<Motivo> motivosConsulta;
    private int pulso;
    private int temperatura;
    private int CostoCita;
    
    // Constructor
    public Cita(LocalDate fechaCita) {
        this.fechaCita = fechaCita;
        // Inicializar las colecciones
        this.actitudes = new ArrayList<>();
        this.condiciones = new ArrayList<>();
        this.evaluaciones = new ArrayList<>();
        this.pruebasLaboratorio = new ArrayList<>();
        this.motivosConsulta = new ArrayList<>();
    }

    public Cita(LocalDate fechaCita, ArrayList<Motivo> motivosConsulta) {
        this.fechaCita = fechaCita;
        this.motivosConsulta = motivosConsulta;
    }

    
    
    
    public LocalDate getFechaCita() {
        return fechaCita;
    }

    public void setFechaCita(LocalDate fechaCita) {
        this.fechaCita = fechaCita;
    }
    
   
    // Métodos para manejar Actitudes
    public void agregarActitud(Actitud actitud) {
        this.actitudes.add(actitud);
    }
    
    public void removerActitud(Actitud actitud) {
        this.actitudes.remove(actitud);
    }
    
   
    
    // Métodos para manejar Condiciones
    public void agregarCondicion(Condicion condicion) {
        this.condiciones.add(condicion);
    }
    
    public void removerCondicion(Condicion condicion) {
        this.condiciones.remove(condicion);
    }
    
   
    
    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }
    
    // Métodos para manejar Evaluaciones
    public void agregarEvaluacion(Evaluacion evaluacion) {
        this.evaluaciones.add(evaluacion);
    }
    
    public void removerEvaluacion(Evaluacion evaluacion) {
        this.evaluaciones.remove(evaluacion);
    }
    
   
    
    public int getFrecuenciaCardiaca() {
        return frecuenciaCardiaca;
    }

    public void setFrecuenciaCardiaca(int frecuenciaCardiaca) {
        this.frecuenciaCardiaca = frecuenciaCardiaca;
    }

    public int getFrecuenciaRespiratoria() {
        return frecuenciaRespiratoria;
    }

    public void setFrecuenciaRespiratoria(int frecuenciaRespiratoria) {
        this.frecuenciaRespiratoria = frecuenciaRespiratoria;
    }

    public String getIndicaciones() {
        return indicaciones;
    }

    public void setIndicaciones(String indicaciones) {
        this.indicaciones = indicaciones;
    }
    
    // Métodos para manejar Pruebas de Laboratorio
    public void agregarPruebaLaboratorio(PruebaLabotario prueba) {
        this.pruebasLaboratorio.add(prueba);
    }
    
    public void removerPruebaLaboratorio(PruebaLabotario prueba) {
        this.pruebasLaboratorio.remove(prueba);
    }

    public ArrayList<Actitud> getActitudes() {
        return actitudes;
    }

    public void setActitudes(ArrayList<Actitud> actitudes) {
        this.actitudes = actitudes;
    }

    public ArrayList<Condicion> getCondiciones() {
        return condiciones;
    }

    public void setCondiciones(ArrayList<Condicion> condiciones) {
        this.condiciones = condiciones;
    }

    public ArrayList<Evaluacion> getEvaluaciones() {
        return evaluaciones;
    }

    public void setEvaluaciones(ArrayList<Evaluacion> evaluaciones) {
        this.evaluaciones = evaluaciones;
    }

    public ArrayList<PruebaLabotario> getPruebasLaboratorio() {
        return pruebasLaboratorio;
    }

    public void setPruebasLaboratorio(ArrayList<PruebaLabotario> pruebasLaboratorio) {
        this.pruebasLaboratorio = pruebasLaboratorio;
    }

    public ArrayList<Motivo> getMotivosConsulta() {
        return motivosConsulta;
    }

    public void setMotivosConsulta(ArrayList<Motivo> motivosConsulta) {
        this.motivosConsulta = motivosConsulta;
    }

  
    
    
    // Métodos para manejar Motivos de Consulta
    public void agregarMotivoConsulta(Motivo motivo) {
        this.motivosConsulta.add(motivo);
    }
    
    public void removerMotivoConsulta(Motivo motivo) {
        this.motivosConsulta.remove(motivo);
    }
    
    
    public int getPulso() {
        return pulso;
    }

    public void setPulso(int pulso) {
        this.pulso = pulso;
    }

    public int getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(int temperatura) {
        this.temperatura = temperatura;
    }

    @Override
    public String toString() {
        return "fecha cita";
    }

    public int getCostoCita() {
        return CostoCita;
    }

    public void setCostoCita(int CostoCita) {
        this.CostoCita = CostoCita;
    }
    
    
    
}
