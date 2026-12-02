/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaalquilerairbnb.excepciones;

/**
 *
 * @author Cristhian Navarro
 */
public class AlquilerException extends Exception {
    private final String estadoActual;

    public AlquilerException(String mensaje, String estadoActual) {
        super(mensaje);
        this.estadoActual = estadoActual;
    }

    public String getEstadoActual() {
        return estadoActual;
    }
}
