/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaalquilerairbnb.modelo;

/**
 *
 * @author Cristhian Navarro
 */
public class Huesped {
    private String idPasaporte;
    private String nombreCompleto;
    private String telefonoCorreo;
    private boolean llevaMascota;

    
    public Huesped (String idPasaporte, String nombreCompleto, String telefonoCorreo, boolean llevaMascota) {
        this.idPasaporte = idPasaporte;
        this.nombreCompleto = nombreCompleto;
        this.telefonoCorreo = telefonoCorreo;
        this.llevaMascota = llevaMascota;
    }

    public String getIdPasaporte() { return idPasaporte; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getTelefonoCorreo() { return telefonoCorreo; }
    public boolean isLlevaMascota() { return llevaMascota; }

    @Override
    public String toString() {
        return nombreCompleto + " (" + idPasaporte + ")";
    }
}
