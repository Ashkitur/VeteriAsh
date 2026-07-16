/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DatosAlmacen;

import Lógica.PruebaLabotario;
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
public class PruebasLabDB {
     private static ArrayList<PruebaLabotario> listaPruebasLabTemp = new ArrayList<PruebaLabotario>();
    private final String ruta_txt = System.getProperty("user.dir") + "\\src\\DatosAlmacen\\PruebasLab.txt";
 
    private static PruebasLabDB instance = null;
  
    public PruebasLabDB() {
    }

 
    
    public static PruebasLabDB getInstance() {
        if (instance == null) {
            instance = new PruebasLabDB();
        }
        return instance;
    }

    public  void agregarPruebaLab(PruebaLabotario p) {
    listaPruebasLabTemp.add(p);
   
    }

     public  void eliminarPruebaLab(int codPrueva) {
       // Buscar y eliminar la prueba
        for (int i = 0; i < listaPruebasLabTemp.size(); i++) {
            if (listaPruebasLabTemp.get(i).getNumPrueba() == codPrueva) {
                listaPruebasLabTemp.remove(i);
                return;
            }
        }
        throw new RuntimeException("No se encontró la prueba con número " + codPrueva);
    }

   public void consultarPruebaLab(int codPrueba) {
    PruebasLabDB instancia = getInstance();
    boolean encontrado = false;
    
    // Buscar la prueba en la lista
    for(PruebaLabotario prueba : instancia.listaPruebasLabTemp) {
        if(prueba.getNumPrueba() == codPrueba) {
            // Si encuentra la prueba, muestra sus datos
            JOptionPane.showMessageDialog(null, 
                "Número: " + prueba.getNumPrueba() + "\n" +
                "Tipo: " + prueba.getTipoPrueba() + "\n" +
                "Categoría: " + prueba.getCategoria() + "\n" +
                "Precio: $" + prueba.getPrecio()  + " Cólones \n" +
                "Descripción: " + prueba.getDescripcion() 
                    );
                    
            encontrado = true;
            break;
        }
    }
    
    // Si no encontró la prueba
    if(!encontrado) {
        JOptionPane.showMessageDialog(null, "No se encontró la prueba con ese número");
    }
}
    
    
    

    public void escribir() {
        ObjectOutputStream salida = null;
        try {
            // Crear un flujo de salida de objetos y abrir el archivo para escritura
            salida = new ObjectOutputStream(new FileOutputStream(ruta_txt));

            // Escribir el ArrayList de objetos
            salida.writeObject(listaPruebasLabTemp);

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
    listaPruebasLabTemp = new ArrayList<>();
   
   try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(ruta_txt))) {
       listaPruebasLabTemp = (ArrayList<PruebaLabotario>) entrada.readObject();
     
       if (!listaPruebasLabTemp.isEmpty()) {
           // Buscar el número más alto de paciente
           int ultimoNumero = 0;
           for (PruebaLabotario prueba : listaPruebasLabTemp) {
               if (prueba.getNumPrueba() > ultimoNumero) {
                   ultimoNumero = prueba.getNumPrueba();
               }
           }
           
           // Actualizar el contador estático  
           PruebaLabotario.setContar(ultimoNumero + 1);
       }
       
       JOptionPane.showMessageDialog(null, "Se leyeron los datos");
   } catch (EOFException eofEx) {
       JOptionPane.showMessageDialog(null, "El archivo está vacío, no se leyeron datos.");
   } catch (IOException | ClassNotFoundException ex) {
       JOptionPane.showMessageDialog(null, "Error al leer los datos: " + ex.getMessage());
   }
}
    public ArrayList<PruebaLabotario> getListaPruebasLab() {
        return listaPruebasLabTemp;
    }  
}
