/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.tcswpractica01;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author zallix
 */
public final class SingletonSample {

    
    private static SingletonSample instancia;


    private int a;

    private SingletonSample() {
        Logger.getLogger(SingletonSample.class.getName()).log(Level.INFO, "CONSTRUCTOR PRIVADO EJECUTADO");
    }

    public static synchronized SingletonSample getInstance() {
        if (instancia == null) {
            instancia = new SingletonSample();
        }
        return instancia;
    }

    public void principal() {
        Logger.getLogger(SingletonSample.class.getName()).log(Level.INFO, "METODO");
    }

    static {
        Logger.getLogger(SingletonSample.class.getName()).log(Level.INFO, "BLOQUE estático");
    }

    public int getA() {
        return a;
    }

    public void setA(int a) {
        this.a = a;
    }
}
