/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.tcswpractica01;

/**
 *
 * @author zallix
 */
public interface Mensaje {

    default void imprimir() {
        msg();
    }

    void msg();
}
