/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Interfaz;

import DatosAlmacen.EspecieDB;
import DatosAlmacen.RazasDB;
import Lógica.Especie;
import Lógica.Perro;
import Lógica.Raza;
import Lógica.Usuario;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Arrays;
import javax.swing.DefaultListModel;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class MantenimientoEspeciesRazas extends javax.swing.JFrame {

  Usuario useer;  
   EspecieDB baseEspecie = EspecieDB.getInstance();
    RazasDB baseRaza = RazasDB.getInstance();
   
DefaultTableModel tablaEspecie;
   
    public MantenimientoEspeciesRazas(Usuario user) {
        initComponents();
     useer = user;   
      tablaEspecie = (DefaultTableModel) Jtablaespecie.getModel();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jFormattedTextField1 = new javax.swing.JFormattedTextField();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jcbespecies = new javax.swing.JComboBox<>();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel3 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jcbrazas = new javax.swing.JComboBox<>();
        jSeparator2 = new javax.swing.JSeparator();
        jButton1 = new javax.swing.JButton();
        jbtnAgregarEspecie = new javax.swing.JButton();
        jbtnEliminarEspecie = new javax.swing.JButton();
        jbtnConsultar = new javax.swing.JButton();
        JbtnModificar = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        Jtablaespecie = new javax.swing.JTable();

        jLabel1.setFont(new java.awt.Font("Microsoft YaHei", 1, 32)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(242, 121, 131));
        jLabel1.setText("¡Bienvenid@!");

        jLabel4.setBackground(new java.awt.Color(204, 204, 204));
        jLabel4.setFont(new java.awt.Font("Gill Sans MT", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setText("Nombre de Usuario");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jFormattedTextField1.setText("jFormattedTextField1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(58, 183, 183));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Gill Sans MT", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(242, 121, 131));
        jLabel2.setText("Mantenimiento de Especies y razas");

        jLabel5.setBackground(new java.awt.Color(204, 204, 204));
        jLabel5.setFont(new java.awt.Font("Gill Sans MT", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 102, 102));
        jLabel5.setText("Especie");

        jcbespecies.setBackground(new java.awt.Color(255, 255, 255));
        jcbespecies.setFont(new java.awt.Font("Gill Sans MT", 1, 14)); // NOI18N
        jcbespecies.setForeground(new java.awt.Color(102, 102, 102));
        jcbespecies.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(242, 121, 131)));
        jcbespecies.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jcbespeciesMouseClicked(evt);
            }
        });
        jcbespecies.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jcbespeciesActionPerformed(evt);
            }
        });

        jSeparator1.setBackground(new java.awt.Color(191, 164, 164));
        jSeparator1.setForeground(new java.awt.Color(191, 164, 164));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/mascotas (1).png"))); // NOI18N

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/ladrar.png"))); // NOI18N

        jLabel7.setBackground(new java.awt.Color(204, 204, 204));
        jLabel7.setFont(new java.awt.Font("Gill Sans MT", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(102, 102, 102));
        jLabel7.setText("Raza");

        jcbrazas.setBackground(new java.awt.Color(255, 255, 255));
        jcbrazas.setFont(new java.awt.Font("Gill Sans MT", 1, 14)); // NOI18N
        jcbrazas.setForeground(new java.awt.Color(102, 102, 102));
        jcbrazas.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(242, 121, 131)));

        jButton1.setBackground(new java.awt.Color(255, 255, 255));
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/angulo-doble-izquierda.png"))); // NOI18N
        jButton1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jbtnAgregarEspecie.setText("Agregar Especie y Raza");
        jbtnAgregarEspecie.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnAgregarEspecieActionPerformed(evt);
            }
        });

        jbtnEliminarEspecie.setText("Eliminar Especie y raza");
        jbtnEliminarEspecie.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnEliminarEspecieActionPerformed(evt);
            }
        });

        jbtnConsultar.setText("Consultar");
        jbtnConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnConsultarActionPerformed(evt);
            }
        });

        JbtnModificar.setText("Modificar");
        JbtnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JbtnModificarActionPerformed(evt);
            }
        });

        Jtablaespecie.setFont(new java.awt.Font("Gill Sans MT", 1, 12)); // NOI18N
        Jtablaespecie.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código Raza", "Especie", "Raza"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.Object.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(Jtablaespecie);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(84, 84, 84)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel3)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel5))
                                    .addComponent(jcbespecies, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(77, 77, 77)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jcbrazas, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel7)))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addGap(132, 132, 132)
                                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 287, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jButton1)))
                .addGap(230, 230, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(156, 156, 156)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 472, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(119, 119, 119))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(128, 128, 128))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jbtnAgregarEspecie, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jbtnEliminarEspecie, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jbtnConsultar, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(JbtnModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(46, 46, 46))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel6))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jcbrazas, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jcbespecies, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel5)
                        .addComponent(jLabel7)))
                .addGap(46, 46, 46)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE, false)
                    .addComponent(jbtnEliminarEspecie, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jbtnAgregarEspecie, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jbtnConsultar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JbtnModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton1)
                .addGap(349, 349, 349))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 536, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
         baseEspecie.leer();
         baseRaza.leer();
         llenarTablaEspecie();

         
         
        jcbespecies.addItem("Perro");
        jcbespecies.addItem("Gato");
        
     jcbespecies.setSelectedIndex(-1);
 ///////////////////////////////////////////////////////////////*       
    



 jcbespecies.addActionListener(new ActionListener() {
          
            @Override
            public void actionPerformed(ActionEvent e) {
             
                   jcbrazas.removeAllItems();
                  String selectedAnimal = (String) jcbespecies.getSelectedItem();   
                
                  
 String[] catBreeds = {
                "Abyssinian", "American Bobtail", "American Curl", "American Shorthair",
                "American Wirehair", "Balinese", "Bengal", "Birman", "Bombay", "British Shorthair",
                "Burmese", "Burmilla", "Chartreux", "Cornish Rex", "Devon Rex",
                "Egyptian Mau", "Exotic Shorthair", "Havana Brown", "Himalayan", "Japanese Bobtail",
                "Javanese", "Korat", "LaPerm", "Maine Coon", "Manx",
                "Norwegian Forest Cat", "Ocicat", "Oriental Shorthair", "Persian", "Ragamuffin",
                "Ragdoll", "Russian Blue", "Scottish Fold", "Selkirk Rex", "Siamese",
                "Siberian", "Singapura", "Snowshoe", "Somali", "Sphynx",
                "Tonkinese", "Turkish Angora", "Turkish Van"
            };                 
                  
                  
                  
                if ("Gato".equals(selectedAnimal)) {
                    for (String gatos : catBreeds) {
                jcbrazas.addItem(gatos);
                        
                        
                    }
 
                }else if ("Perro".equals(selectedAnimal)) {
    
                    String[] dogBreeds = {
                "Labrador Retriever", "Pastor Alemán", "Bulldog Francés", "Golden Retriever",
                "Beagle", "Poodle (Caniche)", "Rottweiler", "Yorkshire Terrier", "Boxer", "Chihuahua",
                "Akita", "Alaskan Malamute", "Bullmastiff", "Doberman Pinscher", "Great Dane (Gran Danés)",
                "Mastiff", "Saint Bernard (San Bernardo)", "Siberian Husky", "Bichon Frisé",
                "Boston Terrier", "Cavalier King Charles Spaniel", "Maltese (Maltés)", "Pomeranian (Pomerania)",
                "Pug", "Shih Tzu", "Afghan Hound (Lebrel Afgano)", "Basenji", "Borzoi", "Cocker Spaniel",
                "Dalmatian (Dálmata)", "Great Pyrenees (Gran Pirineo)", "Irish Setter", "Weimaraner",
                "Bloodhound", "Dachshund", "Foxhound", "Greyhound", "Irish Wolfhound", "Lhasa Apso",
                "Pekingese (Pekinés)", "Samoyed", "Shar Pei", "Australian Shepherd (Pastor Australiano)",
                "Border Collie", "Old English Sheepdog (Bobtail)", "Shetland Sheepdog", "Welsh Corgi",
                "Airedale Terrier", "Bull Terrier", "Cairn Terrier", "Jack Russell Terrier", "Scottish Terrier",
                "West Highland White Terrier", "American Water Spaniel", "Portuguese Water Dog (Perro de Agua Portugués)",
                "Spanish Water Dog (Perro de Agua Español)"
            };                
                    
             for (String perros : dogBreeds) {
                jcbrazas.addItem(perros);
     
                
                    }         
                    
                    
                    
                }

    
            }
      });
 
    }//GEN-LAST:event_formWindowOpened

    private void jcbespeciesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jcbespeciesMouseClicked
     
    }//GEN-LAST:event_jcbespeciesMouseClicked

    private void jcbespeciesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jcbespeciesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jcbespeciesActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
         setVisible(false);
        VentanaInicio inicio = new VentanaInicio(useer);
        inicio.setVisible(true);
        inicio.setLocationRelativeTo(null);

    }//GEN-LAST:event_jButton1ActionPerformed
public void llenarTablaEspecie() {
 tablaEspecie.setRowCount(0);  // Limpiar la tabla

    Object[] vValores = new Object[3];

    ArrayList<Especie> especies = baseEspecie.getListaEspecies();
    ArrayList<Raza> razas = baseRaza.getListaRazas();

    for (Especie e : especies) {
        boolean hasRaza = false;  // Variable para comprobar si la especie tiene razas

        for (Raza raza : razas) {
            if (raza.getCodEspecie() == e.getCodEspecie()) {
                vValores[0] = e.getCodEspecie();
                vValores[1] = e.getDescripcionEspecie();
                vValores[2] = raza.getDescripcion();
                tablaEspecie.addRow(vValores);  // Añadir la fila a la tabla
                hasRaza = true;
            }
        }

        if (!hasRaza) {
            // Si la especie no tiene razas, añadirla sin descripción de raza
            vValores[0] = e.getCodEspecie();
            vValores[1] = e.getDescripcionEspecie();
            vValores[2] = "";  // Sin raza
            tablaEspecie.addRow(vValores);
        }
    }
}
        
    private void jbtnAgregarEspecieActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnAgregarEspecieActionPerformed
  
      
     try {
    Especie especie = null;
    String especieSeleccionada = (String) jcbespecies.getSelectedItem();
    String razaSeleccionada = (String) jcbrazas.getSelectedItem();

    // Verificar que se hayan seleccionado valores
    if (especieSeleccionada == null || razaSeleccionada == null) {
        JOptionPane.showMessageDialog(null, "Seleccione una especie y raza válida.");
        return;
    }

    // Crear la especie según la selección
    if ("Gato".equals(especieSeleccionada)) {
        especie = new Especie("Gato");
    } else if ("Perro".equals(especieSeleccionada)) {
        especie = new Especie("Perro");
    }

    // Verificar que se haya creado la especie correctamente
    if (especie != null) {
        // Primero agregar la especie
        EspecieDB.getInstance().agregarEspecie(especie);
        EspecieDB.getInstance().escribir();
       
        // Luego crear y agregar la raza
        Raza nuevaRaza = new Raza(especie.getCodEspecie(), razaSeleccionada);
        especie.setRaza(nuevaRaza);
        RazasDB.agregarRaza(nuevaRaza);
        RazasDB.getInstance().escribir();

        llenarTablaEspecie();  // Actualizar la tabla
        JOptionPane.showMessageDialog(null, "La especie y raza han sido agregadas correctamente.");
    } else {
        JOptionPane.showMessageDialog(null, "Error al crear la especie.");
    }
} catch (Exception e) {
    e.printStackTrace();
    JOptionPane.showMessageDialog(null, "Error al agregar la especie y raza: " + e.getMessage());
}



        
    }//GEN-LAST:event_jbtnAgregarEspecieActionPerformed

    private void jbtnEliminarEspecieActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnEliminarEspecieActionPerformed
       
        
if (Jtablaespecie.getRowCount() > 0) {
    int selectedRow = Jtablaespecie.getSelectedRow();
    if (selectedRow != -1) {
        // Mostrar diálogo de confirmación antes de eliminar
        int confirmacion = JOptionPane.showConfirmDialog(null, 
            "¿Está seguro de eliminar esta especie y sus razas asociadas?", 
            "Confirmar eliminación", 
            JOptionPane.YES_NO_OPTION);
            
        if (confirmacion == JOptionPane.YES_OPTION) {
            try {
                // Obtener el código de especie
                Object ob = Jtablaespecie.getValueAt(selectedRow, 0);
                if (ob == null) {
                    throw new Exception("El código de especie es inválido");
                }
                
                int codEspecie = Integer.parseInt(ob.toString());
                
                // Primero eliminar las razas asociadas
                RazasDB.eliminarRaza(codEspecie);
                RazasDB.getInstance().escribir();
                
                // Luego eliminar la especie
                EspecieDB.getInstance().eliminarEspecie(codEspecie);
                EspecieDB.getInstance().escribir();
                
                // Actualizar la tabla
                ((DefaultTableModel) Jtablaespecie.getModel()).removeRow(selectedRow);
                
                JOptionPane.showMessageDialog(null, 
                    "Especie y razas asociadas eliminadas correctamente.",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);
                    
                // Opcional: Actualizar cualquier otro componente que muestre razas
                // actualizarComboBoxRazas(); // Si tienes este método
                
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, 
                    "Error en el formato del código de especie.", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, 
                    "Error al eliminar la especie y razas: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        }
    } else {
        JOptionPane.showMessageDialog(null, 
            "Por favor, seleccione una especie para eliminar.",
            "Aviso",
            JOptionPane.WARNING_MESSAGE);
    }
} else {
    JOptionPane.showMessageDialog(null, 
        "La tabla está vacía. No hay especies para eliminar.",
        "Información",
        JOptionPane.INFORMATION_MESSAGE);
}
        
        
        
        
        
        
        
        
        
    }//GEN-LAST:event_jbtnEliminarEspecieActionPerformed

    private void jbtnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnConsultarActionPerformed
        try {
            
         Especie especie = null;

        // Verifica el valor seleccionado en el JComboBox
        if ("Gato".equals(jcbespecies.getSelectedItem())) {
            especie = new Especie("Gato");
        } else if ("Perro".equals(jcbespecies.getSelectedItem())) {
            especie = new Especie("Perro");
        }   
            
          int CodigoEspecieConsulta = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese el código de la especie y raza a consultar: " ));
          
          EspecieDB.getInstance().consultarEspecie(CodigoEspecieConsulta);
          
          
          
          
        } catch (Exception e) {
        }
        
    }//GEN-LAST:event_jbtnConsultarActionPerformed

    private void JbtnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnModificarActionPerformed
   try {
        int selectedRow = Jtablaespecie.getSelectedRow();
        if (selectedRow != -1) {
            // Obtener la especie actual y su código
            int codEspecie = (int) Jtablaespecie.getValueAt(selectedRow, 0);
            String especieActual = (String) Jtablaespecie.getValueAt(selectedRow, 1); // Asumiendo que la columna 1 tiene el nombre de la especie
            String nuevaRaza = (String) jcbrazas.getSelectedItem();
            String especieSeleccionada = (String) jcbespecies.getSelectedItem();

            // Verificar que la especie seleccionada coincida con la especie actual
            if (!especieActual.equals(especieSeleccionada)) {
                JOptionPane.showMessageDialog(null, 
                    "Error: No puedes cambiar una raza de " + especieActual + " por una raza de " + especieSeleccionada,
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Verificar que la nueva raza corresponda a la especie
            boolean razaValida = false;
            if (especieActual.equals("Perro")) {
                razaValida = esRazaDePerro(nuevaRaza); // Debes implementar este método
            } else if (especieActual.equals("Gato")) {
                razaValida = esRazaDeGato(nuevaRaza); // Debes implementar este método
            }

            if (!razaValida) {
                JOptionPane.showMessageDialog(null, 
                    "Error: La raza seleccionada no corresponde a la especie " + especieActual,
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Si llegamos aquí, la validación fue exitosa
            Raza razaModificada = null;
            for (Raza razas : baseRaza.getListaRazas()) {
                if (razas.getCodEspecie() == codEspecie) {
                    razaModificada = razas;
                    razaModificada.setDescripcion(nuevaRaza);
                    break;
                }
            }

            if (razaModificada != null) {
                baseRaza.escribir();
                llenarTablaEspecie();
                JOptionPane.showMessageDialog(null, 
                    "La raza ha sido modificada correctamente.",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, 
                    "No se encontró la raza para modificar.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(null, 
                "Por favor, selecciona una especie para modificar.",
                "Aviso",
                JOptionPane.WARNING_MESSAGE);
        }
    } catch (Exception e) {
      
    }
    }//GEN-LAST:event_JbtnModificarActionPerformed

    private boolean esRazaDePerro(String raza) {
    
    String[] dogBreeds = {
                "Labrador Retriever", "Pastor Alemán", "Bulldog Francés", "Golden Retriever",
                "Beagle", "Poodle (Caniche)", "Rottweiler", "Yorkshire Terrier", "Boxer", "Chihuahua",
                "Akita", "Alaskan Malamute", "Bullmastiff", "Doberman Pinscher", "Great Dane (Gran Danés)",
                "Mastiff", "Saint Bernard (San Bernardo)", "Siberian Husky", "Bichon Frisé",
                "Boston Terrier", "Cavalier King Charles Spaniel", "Maltese (Maltés)", "Pomeranian (Pomerania)",
                "Pug", "Shih Tzu", "Afghan Hound (Lebrel Afgano)", "Basenji", "Borzoi", "Cocker Spaniel",
                "Dalmatian (Dálmata)", "Great Pyrenees (Gran Pirineo)", "Irish Setter", "Weimaraner",
                "Bloodhound", "Dachshund", "Foxhound", "Greyhound", "Irish Wolfhound", "Lhasa Apso",
                "Pekingese (Pekinés)", "Samoyed", "Shar Pei", "Australian Shepherd (Pastor Australiano)",
                "Border Collie", "Old English Sheepdog (Bobtail)", "Shetland Sheepdog", "Welsh Corgi",
                "Airedale Terrier", "Bull Terrier", "Cairn Terrier", "Jack Russell Terrier", "Scottish Terrier",
                "West Highland White Terrier", "American Water Spaniel", "Portuguese Water Dog (Perro de Agua Portugués)",
                "Spanish Water Dog (Perro de Agua Español)"
            }; 
    return Arrays.asList(dogBreeds).contains(raza);
}
private boolean esRazaDeGato(String raza) {
  
    String[] catBreeds = {
                "Abyssinian", "American Bobtail", "American Curl", "American Shorthair",
                "American Wirehair", "Balinese", "Bengal", "Birman", "Bombay", "British Shorthair",
                "Burmese", "Burmilla", "Chartreux", "Cornish Rex", "Devon Rex",
                "Egyptian Mau", "Exotic Shorthair", "Havana Brown", "Himalayan", "Japanese Bobtail",
                "Javanese", "Korat", "LaPerm", "Maine Coon", "Manx",
                "Norwegian Forest Cat", "Ocicat", "Oriental Shorthair", "Persian", "Ragamuffin",
                "Ragdoll", "Russian Blue", "Scottish Fold", "Selkirk Rex", "Siamese",
                "Siberian", "Singapura", "Snowshoe", "Somali", "Sphynx",
                "Tonkinese", "Turkish Angora", "Turkish Van"
            };  
    return Arrays.asList(catBreeds).contains(raza);
}
    
    
    
   
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton JbtnModificar;
    private javax.swing.JTable Jtablaespecie;
    private javax.swing.JButton jButton1;
    private javax.swing.JFormattedTextField jFormattedTextField1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JTable jTable1;
    private javax.swing.JButton jbtnAgregarEspecie;
    private javax.swing.JButton jbtnConsultar;
    private javax.swing.JButton jbtnEliminarEspecie;
    private javax.swing.JComboBox<Object> jcbespecies;
    private javax.swing.JComboBox<String> jcbrazas;
    // End of variables declaration//GEN-END:variables
}
