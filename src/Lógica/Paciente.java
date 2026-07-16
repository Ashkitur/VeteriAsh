/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lógica;

import DatosAlmacen.PacienteDB;
import Enums.Sexo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import javax.swing.JOptionPane;

/**
 *
 * @author Ashkitur
 */
public class Paciente implements Serializable{
  private int CantPaciente;
    private static int contadorPacientes = 1;
    private String nombre;
    private Propietario propietario;
    private Especie especie;
    private int IDnumPaciente;
    private Sexo sexo;
    private int edad;
    private Raza raza;
    private ArrayList<Cita> historial_medico;

    public Paciente(String nombre, Propietario propietario, Especie especie, Sexo sexo, int edad, Raza raza) {
        this.CantPaciente = contadorPacientes++;
        this.nombre = nombre;
        this.propietario = propietario;
        this.especie = especie;
        this.IDnumPaciente = 0;
        this.sexo = sexo;
        this.edad = edad;
        this.raza = raza;
        this.historial_medico = new ArrayList<>();
    }

    public static int getContadorPacientes() {
        return contadorPacientes;
    }

    public static void setContadorPacientes(int contadorPacientes) {
        Paciente.contadorPacientes = contadorPacientes;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
    }

    public Especie getEspecie() {
        return especie;
    }

    public void setEspecie(Especie especie) {
        this.especie = especie;
    }

    public int getCantPaciente() {
        return CantPaciente;
    }

    public void setCantPaciente(int CantPaciente) {
        this.CantPaciente = CantPaciente;
    }

    public int getIDnumPaciente() {
        return IDnumPaciente;
    }

    public void setIDnumPaciente(int IDnumPaciente) {
        this.IDnumPaciente = IDnumPaciente;
    }

    public Sexo getSexo() {
        return sexo;
    }

    public void setSexo(Sexo sexo) {
        this.sexo = sexo;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Raza getRaza() {
        return raza;
    }

    public void setRaza(Raza raza) {
        this.raza = raza;
    }

    public void setHistorial_medico(ArrayList<Cita> historial_medico) {
        this.historial_medico = historial_medico;
    }

    public ArrayList<Cita> getHistorial_medico() {
        return historial_medico;
    }

    public void agregarCita(Cita cita) {
        historial_medico.add(cita);
    }


   
 
}
