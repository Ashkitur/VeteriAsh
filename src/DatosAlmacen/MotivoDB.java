/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DatosAlmacen;

import Lógica.Especie;
import Lógica.Motivo;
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
public class MotivoDB {
     private static ArrayList<Motivo> listaMotivoTemp = new ArrayList<Motivo>();
    private final String ruta_txt = System.getProperty("user.dir") + "\\src\\DatosAlmacen\\Motivo.txt";
 
    private static MotivoDB instance = null;
   private static int ultimoCodigoEspecie = 0;
    public MotivoDB() {
    }

 
    
    public static MotivoDB getInstance() {
        if (instance == null) {
            instance = new MotivoDB();
        }
        return instance;
    }

    public static void agregarMotivo(Motivo p) {
   
    listaMotivoTemp.add(p);

    }

     public static void eliminarMotivo(String descripcion) {
        for (int i = 0; i < listaMotivoTemp.size(); i++) {
            if (listaMotivoTemp.get(i).getDescripcion() == descripcion) {
                listaMotivoTemp.remove(i);
            }
        }
    }

   public void consultarMotivo(String descripcion) {
    Motivo motivo = null;  // Declaramos la variable fuera del ciclo

    for (int i = 0; i < listaMotivoTemp.size(); i++) {
        if (listaMotivoTemp.get(i).getDescripcion() == descripcion) {
            motivo = listaMotivoTemp.get(i);
            break;  // Salimos del ciclo una vez encontramos la especie
        }
    }
    
    if (motivo == null) {
        JOptionPane.showMessageDialog(null, "No se encontró el motivo.");
    } else {
        JOptionPane.showMessageDialog(null, "Motivo encontrado:\nDescripción: " + motivo.getDescripcion());
    }
}
    
    
    
    public static void modificaMotivo(Motivo motivo, int i) {
        listaMotivoTemp.set(i, motivo);      
    }

    public void escribir() {
        ObjectOutputStream salida = null;
        try {
            // Crear un flujo de salida de objetos y abrir el archivo para escritura
            salida = new ObjectOutputStream(new FileOutputStream(ruta_txt));

            // Escribir el ArrayList de objetos
            salida.writeObject(listaMotivoTemp);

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
        listaMotivoTemp = new ArrayList<>();

        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(ruta_txt))) {
            listaMotivoTemp = (ArrayList<Motivo>) entrada.readObject();
           
            JOptionPane.showMessageDialog(null, "Se leyeron los datos");
        } catch (EOFException eofEx) {
            JOptionPane.showMessageDialog(null, "El archivo está vacío, no se leyeron datos.");
        } catch (IOException | ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(null, "Error al leer los datos: " + ex.getMessage());
        }
    }

    public ArrayList<Motivo> getListaMotivos() {
        return listaMotivoTemp;
    }  
}
