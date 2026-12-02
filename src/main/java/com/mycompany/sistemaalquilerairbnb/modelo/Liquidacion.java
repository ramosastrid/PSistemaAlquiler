/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaalquilerairbnb.modelo;

/**
 *
 * @author Cristhian Navarro
 */
public class Liquidacion {
    private Reserva reserva;
    private double subtotal;
    private double isv; // 15%
    private double totalPagar;
    private String metodoPago;

    public Liquidacion(Reserva reserva, String metodoPago) {
        this.reserva = reserva;
        this.metodoPago = metodoPago;
        calcular();
    }

    private void calcular() {
        Propiedad p = reserva.getPropiedad();
        double costoEstadia = p.getTarifaPorNoche() * reserva.getNoches();
        double costoLimpieza = p.getTarifaLimpieza();
        double costoExtras = reserva.calcularTotalExtras();

        this.subtotal = costoEstadia + costoLimpieza + costoExtras;
        this.isv = this.subtotal * 0.15;
        this.totalPagar = this.subtotal + this.isv;
    }

    public Reserva getReserva() 
    { 
        return reserva; 
    }
    
    public double getSubtotal() 
    { 
        return subtotal;
    }
    
    public double getIsv() 
    { 
        return isv; 
    }
    
    public double getTotalPagar() 
    { 
        return totalPagar; 
    }
    
    public String getMetodoPago() 
    { 
        return metodoPago; 
    }
}
