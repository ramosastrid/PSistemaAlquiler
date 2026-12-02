/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaalquilerairbnb.modelo;

/**
 *
 * @author Cristhian Navarro
 */
public class Propiedad {
    private String codigo;
    private String nombre;
    private String ambiente; // "Romántico" o "Vacacional"
    private double tarifaPorNoche;
    private double tarifaLimpieza;
    private String estado; // "Disponible", "Ocupado", "En Limpieza"
    private int vecesSolicitada;

    public Propiedad(String codigo, String nombre, String ambiente, double tarifaPorNoche, double tarifaLimpieza) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.ambiente = ambiente;
        this.tarifaPorNoche = tarifaPorNoche;
        this.tarifaLimpieza = tarifaLimpieza;
        this.estado = "Disponible";
        this.vecesSolicitada = 0;
    }

    public void registrarSolicitud() {
        this.vecesSolicitada++;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
public void setAmbiente(String ambiente) {
    this.ambiente = ambiente;
}

public String getAmbiente() {
    return ambiente;
}
    public double getTarifaPorNoche() { return tarifaPorNoche; }
    public double getTarifaLimpieza() { return tarifaLimpieza; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public int getVecesSolicitada() { return vecesSolicitada; }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " (" + estado + ")";
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTarifaPorNoche(double tarifaPorNoche) {
        this.tarifaPorNoche = tarifaPorNoche;
    }

    public void setTarifaLimpieza(double tarifaLimpieza) {
        this.tarifaLimpieza = tarifaLimpieza;
    }
}
