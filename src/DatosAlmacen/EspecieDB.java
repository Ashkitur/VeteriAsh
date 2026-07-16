/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DatosAlmacen;

import Lógica.Especie;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import javax.swing.JOptionPane;

/**
 *
 * @author Ashkitur
 */
public class EspecieDB {
    private static ArrayList<Especie> listaEspecieTemp = new ArrayList<Especie>();
    private final String ruta_txt = System.getProperty("user.dir") + "\\src\\DatosAlmacen\\Especie.txt";
 
    private static EspecieDB instance = null;
   private static int ultimoCodigoEspecie = 0;
    public EspecieDB() {
    }

 
    
    public static EspecieDB getInstance() {
        if (instance == null) {
            instance = new EspecieDB();
        }
        return instance;
    }

    public static void agregarEspecie(Especie p) {
     p.setCodEspecie(ultimoCodigoEspecie + 1);
    listaEspecieTemp.add(p);
    ultimoCodigoEspecie = p.getCodEspecie(); 
    }

     public static void eliminarEspecie(int codEspecie) {
        for (int i = 0; i < listaEspecieTemp.size(); i++) {
            if (listaEspecieTemp.get(i).getCodEspecie() == codEspecie) {
                listaEspecieTemp.remove(i);
            }
        }
    }

   public void consultarEspecie(int codEspecie) {
    Especie especie = null;  // Declaramos la variable fuera del ciclo

    for (int i = 0; i < listaEspecieTemp.size(); i++) {
        if (listaEspecieTemp.get(i).getCodEspecie() == codEspecie) {
            especie = listaEspecieTemp.get(i);
            break;  // Salimos del ciclo una vez encontramos la especie
        }
    }
    
    if (especie == null) {
        JOptionPane.showMessageDialog(null, "No se encontró la especie con el código proporcionado.");
    } else {
        JOptionPane.showMessageDialog(null, "Especie encontrada:\nCódigo: " + especie.getCodEspecie() + "\nEspecie: " + especie.getDescripcionEspecie() + "\nRaza: " + especie.getRaza().getDescripcion());
    }
}
    
    
    
    public static void modificarEspecie(Especie especie, int i) {
        listaEspecieTemp.set(i, especie);      
    }

    public void escribir() {
        ObjectOutputStream salida = null;
        try {
            // Crear un flujo de salida de objetos y abrir el archivo para escritura
            salida = new ObjectOutputStream(new FileOutputStream(ruta_txt));

            // Escribir el ArrayList de objetos
            salida.writeObject(listaEspecieTemp);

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
  listaEspecieTemp = new ArrayList<>();
   
   try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(ruta_txt))) {
       listaEspecieTemp = (ArrayList<Especie>) entrada.readObject();
     
       if (!listaEspecieTemp.isEmpty()) {
           // Buscar el último código de especie de manera más simple
           ultimoCodigoEspecie = 0;
           for (Especie especie : listaEspecieTemp) {
               if (especie.getCodEspecie() > ultimoCodigoEspecie) {
                   ultimoCodigoEspecie = especie.getCodEspecie();
               }
           }
       }
       
       JOptionPane.showMessageDialog(null, "Se leyeron los datos");
   } catch (EOFException eofEx) {

   } catch (IOException | ClassNotFoundException ex) {
       
   }
}

    public ArrayList<Especie> getListaEspecies() {
        return listaEspecieTemp;
    }  
}
