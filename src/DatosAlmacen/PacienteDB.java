/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DatosAlmacen;

import Lógica.Especie;
import Lógica.Paciente;
import Lógica.Raza;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author Ashkitur
 */
public class PacienteDB {
    
  private static ArrayList<Paciente> listaPacienteTemp = new ArrayList<Paciente>();
    private final String ruta_txt = System.getProperty("user.dir") + "\\src\\DatosAlmacen\\Paciente.txt";
 
    private static PacienteDB instance = null;
    public PacienteDB() {
    }

 
    
    public static PacienteDB getInstance() {
        if (instance == null) {
            instance = new PacienteDB();
        }
        return instance;
    }

    public static void agregarPaciente(Paciente p) {
    listaPacienteTemp.add(p);
    }

     public static void eliminarPaciente(int codPaciente) {
         for (int i = 0; i < listaPacienteTemp.size(); i++) {
            Paciente paciente = listaPacienteTemp.get(i);
            if (paciente.getIDnumPaciente() == codPaciente) {
                listaPacienteTemp.remove(i);
 
            }
        }
      
    }

   public void consultarPaciente(int codPaciente) {
    Paciente paciente = null;  // Declaramos la variable fuera del ciclo

    for (int i = 0; i < listaPacienteTemp.size(); i++) {
        if (listaPacienteTemp.get(i).getIDnumPaciente() == codPaciente) {
            paciente = listaPacienteTemp.get(i);
            break;  // Salimos del ciclo una vez encontramos la especie
        }
    }
    
    if (paciente == null) {
        JOptionPane.showMessageDialog(null, "No se encontró la especie con el código proporcionado.");
    } else {
        JOptionPane.showMessageDialog(null, "Especie encontrada:\nCódigo: " + paciente.getIDnumPaciente());
    }
}
    
    
    
    public static void modificarPaciente(Paciente paciente, int i) {
        listaPacienteTemp.set(i, paciente);      
    }

    public void escribir() {
        ObjectOutputStream salida = null;
        try {
            // Crear un flujo de salida de objetos y abrir el archivo para escritura
            salida = new ObjectOutputStream(new FileOutputStream(ruta_txt));

            // Escribir el ArrayList de objetos
            salida.writeObject(listaPacienteTemp);

            JOptionPane.showMessageDialog(null, "Se escribieron los datos");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error al escribir los datos: " + ex.getMessage());
        } finally {
            if (salida != null) {
                try {
                    salida.close();
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null, "Error al cerrar el flujo de salida: " + ex.getMessage());
                }
            }
        }
    }

public void leer() {
 listaPacienteTemp = new ArrayList<>();
    try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(ruta_txt))) {
        listaPacienteTemp = (ArrayList<Paciente>) entrada.readObject();
        
        if (!listaPacienteTemp.isEmpty()) {
          
            int ultimoNumero = 0;
            for (Paciente paciente : listaPacienteTemp) {
                if (paciente.getCantPaciente() > ultimoNumero) {
                    ultimoNumero = paciente.getCantPaciente();
                }
            }
            
         
            Paciente.setContadorPacientes(ultimoNumero + 1);
        }
        
        JOptionPane.showMessageDialog(null, "Se leyeron los datos");
    } catch (EOFException eofEx) {
        JOptionPane.showMessageDialog(null, "El archivo está vacío, no se leyeron datos.");
    } catch (IOException | ClassNotFoundException ex) {
        JOptionPane.showMessageDialog(null, "Error al leer los datos: " + ex.getMessage());
    }
}

    public ArrayList<Paciente> getListaPacientes() {
        return listaPacienteTemp;
    }     

}
