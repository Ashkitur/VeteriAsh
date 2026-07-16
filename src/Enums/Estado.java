/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package Enums;

/**
 *
 * @author Ashkitur
 */
public enum Estado {
    Normal{
        @Override
        public String toString() {
            return "Normal";
        }
      
        
    },
    Anormal{
        @Override
        public String toString() {
            return "Anormal";
        }
   
        
        
    };
}
