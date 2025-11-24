/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.tcswpractica01;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author sinoe
 */
public final class SingletonSample {

    // INSTANCIA UNICA
    private static SingletonSample instancia;

    // VARIABLE DE EJEMPLO (AHORA PRIVADA)
    private int a;

    // CONSTRUCTOR PRIVADO
    private SingletonSample() {
        Logger.getLogger(SingletonSample.class.getName()).log(Level.INFO, "CONSTRUCTOR PRIVADO EJECUTADO");
    }

    // METEODO DE ACCESO AL SINGLETON (LAZY INITIALIZATION)
    public static synchronized SingletonSample getInstance() {
        if (instancia == null) {
            instancia = new SingletonSample();
        }
        return instancia;
    }

    // METODOS DE UTILIDAD
    public void principal() {
        Logger.getLogger(SingletonSample.class.getName()).log(Level.INFO, "METODO");
    }

    static {
        Logger.getLogger(SingletonSample.class.getName()).log(Level.INFO, "BLOQUE estático");
    }

    // GETTERS Y SETTERS PARA 'a'
    public int getA() {
        return a;
    }

    public void setA(int a) {
        this.a = a;
    }
}
