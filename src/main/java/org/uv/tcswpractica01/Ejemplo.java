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
public class Ejemplo {

    private static final Logger LOGGER = Logger.getLogger(Ejemplo.class.getName());

    private int a;
    private int b;

    public Ejemplo() {
        this(10, 10);
    }

    public Ejemplo(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public int getA() {
        return a;
    }

    public void setA(int a) {
        this.a = a;
    }

    public int getB() {
        return b;
    }

    public void setB(int b) {
        this.b = b;
    }
    
//    SUMA Y DEVUELVE EL RESULTADO, ADEMAS DE REGISTRARLO 
    public int suma() {
        int c = a + b;
        LOGGER.log(Level.INFO, "SUMA {0}", c);
        return c;
    }
}
