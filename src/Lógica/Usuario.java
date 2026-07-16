/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lógica;

import java.io.Serializable;
import java.util.logging.Logger;

/**
 *
 * @author Ashkitur
 */
public class Usuario implements Serializable{
 private String User;
 private String paswrod;

    public Usuario(String User, String paswrod) {
        this.User = User;
        this.paswrod = paswrod;
    }

    public String getUser() {
        return User;
    }

    public String getPaswrod() {
        return paswrod;
    }

    public void setUser(String User) {
        this.User = User;
    }

    public void setPaswrod(String paswrod) {
        this.paswrod = paswrod;
    }

    @Override
    public String toString() {
        return "Usuario{" + "User=" + User + ", paswrod=" + paswrod + '}';
    }
 
 
 
}
