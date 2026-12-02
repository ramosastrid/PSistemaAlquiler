/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaalquilerairbnb.modelo;

/**
 *
 * @author Cristhian Navarro
 */
public class ServicioExtra {
    
    private String nombre;
    private double costo;

    public ServicioExtra(String nombre, double costo) {
        this.nombre = nombre;
        this.costo = costo;
    }

    public String getNombre() { return nombre; }
    public double getCosto() { return costo; }

    @Override
    public String toString() {
        return nombre + " ($" + String.format("%.2f", costo) + ")";
    }
}
