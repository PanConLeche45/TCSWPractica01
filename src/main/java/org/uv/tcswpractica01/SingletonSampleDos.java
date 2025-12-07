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
public class SingletonSampleDos {
    
    private static SingletonSampleDos sin = null;
    
    private SingletonSampleDos() {
        Logger.getLogger(SingletonSampleDos.class.getName()).log(Level.INFO, "CONSTRUCTOR CREADO");
    }
    
    public static SingletonSampleDos getInstance(){
        if (sin == null)
            sin = new SingletonSampleDos();
        return sin;
    }
}
