/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DatosAlmacen;

import Lógica.Especie;
import Lógica.Motivo;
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
public class RazasDB {
    private static ArrayList<Raza> listaRazasTemp = new ArrayList<Raza>();
    private final String ruta_txt = System.getProperty("user.dir") + "\\src\\DatosAlmacen\\Raza.txt";
 
    private static RazasDB instance = null;
  
    public RazasDB() {
    }

 
    
    public static RazasDB getInstance() {
        if (instance == null) {
            instance = new RazasDB();
        }
        return instance;
    }

    public static void agregarRaza(Raza p) {
    listaRazasTemp.add(p);
   
    }

     public static void eliminarRaza(int codEspecie) {
        for (int i = 0; i < listaRazasTemp.size(); i++) {
            if (listaRazasTemp.get(i).getCodEspecie()== codEspecie) {
                listaRazasTemp.remove(i);
            }
        }
    }

   public void ConsultarRaza(String desc) {
    Raza raza = null;  // Declaramos la variable fuera del ciclo

    for (int i = 0; i < listaRazasTemp.size(); i++) {
        if (listaRazasTemp.get(i).getDescripcion()== desc) {
            raza = listaRazasTemp.get(i);
            break;  // Salimos del ciclo una vez encontramos la especie
        }
    }
    
    if (raza == null) {
        JOptionPane.showMessageDialog(null, "No se encontró la raza con el código proporcionado.");
    } else {
        JOptionPane.showMessageDialog(null, "Raza encontrada:" + "\nDescripción: " + raza.getDescripcion());
    }
}
    
    
    
    public static void modificarRaza(Raza raza, int i) {
        listaRazasTemp.set(i, raza);      
    }

    public void escribir() {
        ObjectOutputStream salida = null;
        try {
            // Crear un flujo de salida de objetos y abrir el archivo para escritura
            salida = new ObjectOutputStream(new FileOutputStream(ruta_txt));

            // Escribir el ArrayList de objetos
            salida.writeObject(listaRazasTemp);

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
        listaRazasTemp = new ArrayList<>();

        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(ruta_txt))) {
            listaRazasTemp = (ArrayList<Raza>) entrada.readObject();
           
            JOptionPane.showMessageDialog(null, "Se leyeron los datos");
        } catch (EOFException eofEx) {
            JOptionPane.showMessageDialog(null, "El archivo está vacío, no se leyeron datos.");
        } catch (IOException | ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(null, "Error al leer los datos: " + ex.getMessage());
        }
    }

    public ArrayList<Raza> getListaRazas() {
        return listaRazasTemp;
    }  
}
