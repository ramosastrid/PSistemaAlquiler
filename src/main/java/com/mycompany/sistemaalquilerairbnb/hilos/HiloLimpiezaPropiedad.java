/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaalquilerairbnb.hilos;
import com.mycompany.sistemaalquilerairbnb.modelo.Propiedad;
import javax.swing.JProgressBar;
import javax.swing.SwingUtilities;
/**
 *
 * @author Cristhian Navarro
 */
public class HiloLimpiezaPropiedad extends Thread {
    private final Propiedad propiedad;
    private final JProgressBar barra;
    private final Runnable alTerminar;

    public HiloLimpiezaPropiedad(Propiedad propiedad, JProgressBar barra, Runnable alTerminar) {
        this.propiedad = propiedad;
        this.barra = barra;
        this.alTerminar = alTerminar;
    }

    @Override
    public void run() {
        propiedad.setEstado("En Limpieza");

        SwingUtilities.invokeLater(() -> {
            barra.setMinimum(0);
            barra.setMaximum(100);
            barra.setValue(0);
            barra.setStringPainted(true);
            barra.setString("Limpiando " + propiedad.getNombre() + "... 0%");
        });

        for (int i = 1; i <= 100; i++) {
            try {
                Thread.sleep(60);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            final int progreso = i;
            SwingUtilities.invokeLater(() -> {
                barra.setValue(progreso);
                barra.setString("Limpiando " + propiedad.getNombre() + "... " + progreso + "%");
            });
        }

        propiedad.setEstado("Disponible");

        SwingUtilities.invokeLater(() -> {
            barra.setString(propiedad.getNombre() + " disponible (100%)");
            if (alTerminar != null) {
                alTerminar.run();
            }
        });
    }
}
