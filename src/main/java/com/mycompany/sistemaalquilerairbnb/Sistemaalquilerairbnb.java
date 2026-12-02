/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistemaalquilerairbnb;

import com.mycompany.sistemaalquilerairbnb.vista.VentanaPrincipal;
import javax.swing.SwingUtilities;

/**
 *
 * @author Cristhian Navarro
 */
public class Sistemaalquilerairbnb {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });
    }
}
