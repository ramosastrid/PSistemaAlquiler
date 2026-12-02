/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaalquilerairbnb.vista;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;
/**
 *
 * @author Cristhian Navarro
 */
public class Estilo {
    public static final Color FONDO_APP = new Color(247, 247, 247);
    public static final Color TARJETA_BLANCA = Color.WHITE;
    public static final Color CORAL_PRINCIPAL = new Color(255, 56, 92);
    public static final Color CORAL_OSCURO = new Color(215, 4, 102);
    public static final Color TEXTO_OSCURO = new Color(34, 34, 34);
    public static final Color TEXTO_SUAVE = new Color(113, 113, 113);
    public static final Color BORDE_SUTIL = new Color(221, 221, 221);
    public static final Color VERDE_EXITO = new Color(0, 138, 5);

    public static Border bordeTarjeta() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE_SUTIL, 1, true),
                BorderFactory.createEmptyBorder(18, 20, 18, 20)
        );
    }

    public static JButton botonCoral(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(CORAL_PRINCIPAL);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static JButton botonNavModerno(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(TARJETA_BLANCA);
        btn.setForeground(TEXTO_OSCURO);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE_SUTIL, 1, true),
                BorderFactory.createEmptyBorder(8, 14, 8, 14)
        ));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }
}
