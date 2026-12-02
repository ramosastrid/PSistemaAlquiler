/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaalquilerairbnb.vista;

import com.mycompany.sistemaalquilerairbnb.controlador.AirbnbControlador;
import com.mycompany.sistemaalquilerairbnb.excepciones.AlquilerException;
import com.mycompany.sistemaalquilerairbnb.modelo.Propiedad;
import java.awt.*;
import javax.swing.*;
/**
 *
 * @author Cristhian Navarro
 */
public class PanelAdministracion extends JPanel{
    private final AirbnbControlador controlador;
    private final Runnable onCambiosGuardados;

    private final JComboBox<Propiedad> cmbPropiedades;
    private final JTextField txtNombrePropiedad;
    private final JTextField txtTarifaNoche;
    private final JTextField txtTarifaLimpieza;

    private final JTextField txtPrecioMascota;
    private final JTextField txtPrecioCamaExtra;
    private final JTextField txtPrecioDesayuno;
    private JTextField txtPrecioJacuzzi;
    private JTextField txtPrecioPiscinaClimatizada;
    private JTextField txtPrecioChefPrivado;
    private JTextField txtPrecioSpaMasajes;
    private JTextField txtPrecioTrasladoVIP;

    public PanelAdministracion(AirbnbControlador controlador, Runnable onCambiosGuardados) {
        this.controlador = controlador;
        this.onCambiosGuardados = onCambiosGuardados;

        setBackground(Estilo.FONDO_APP);
        setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        setBackground(new Color(241, 245, 249));

        JLabel lblTitulo = new JLabel("Panel de Administración: Propiedades y Tarifas");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
       lblTitulo.setForeground(Estilo.TEXTO_OSCURO);
        add(lblTitulo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridLayout(1, 2, 20, 0));
        centro.setOpaque(false);

        // Columna Izquierda: Editar Propiedades
        JPanel cardProp = crearTarjeta("Editar Propiedad");
        cmbPropiedades = new JComboBox<>();
        txtNombrePropiedad = new JTextField();
        txtTarifaNoche = new JTextField();
        txtTarifaLimpieza = new JTextField();

        cmbPropiedades.addActionListener(e -> cargarDatosPropiedadSeleccionada());

        cardProp.add(crearFila("Seleccionar:", cmbPropiedades));
        cardProp.add(crearFila("Nombre:", txtNombrePropiedad));
        cardProp.add(crearFila("Tarifa / Noche ($):", txtTarifaNoche));
        cardProp.add(crearFila("Limpieza ($):", txtTarifaLimpieza));
        cardProp.add(Box.createVerticalStrut(12));

        JButton btnGuardarProp = new JButton("Actualizar Propiedad");
        btnGuardarProp.setBackground(new Color(37, 99, 235));
        btnGuardarProp.setForeground(Color.WHITE);
        btnGuardarProp.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnGuardarProp.addActionListener(e -> guardarPropiedad());
        cardProp.add(btnGuardarProp);

        // Columna Derecha: Editar Precios de Extras
        JPanel cardExtras = crearTarjeta("Precios de Servicios Extras");
        txtPrecioMascota = new JTextField(String.valueOf(controlador.getPrecioMascota()));
        txtPrecioCamaExtra = new JTextField(String.valueOf(controlador.getPrecioCamaExtra()));
        txtPrecioDesayuno = new JTextField(String.valueOf(controlador.getPrecioDesayuno()));
        txtPrecioJacuzzi = new JTextField(String.valueOf(controlador.getPrecioJacuzzi()));
        txtPrecioPiscinaClimatizada = new JTextField(String.valueOf(controlador.getPrecioPiscinaClimatizada()));
        txtPrecioChefPrivado = new JTextField(String.valueOf(controlador.getPrecioChefPrivado()));
        txtPrecioSpaMasajes = new JTextField(String.valueOf(controlador.getPrecioSpaMasajes()));
        txtPrecioTrasladoVIP = new JTextField(String.valueOf(controlador.getPrecioTrasladoVIP()));

        cardExtras.add(crearFila("Cargo Mascota ($):", txtPrecioMascota));
        cardExtras.add(crearFila("Cama Extra ($):", txtPrecioCamaExtra));
        cardExtras.add(crearFila("Desayuno ($):", txtPrecioDesayuno));
        cardExtras.add(crearFila("Jacuzzi Privado ($):", txtPrecioJacuzzi));
        cardExtras.add(crearFila("Piscina Climatizada ($):", txtPrecioPiscinaClimatizada));
        cardExtras.add(crearFila("Chef Privado ($):", txtPrecioChefPrivado));
        cardExtras.add(crearFila("Spa y Masajes ($):", txtPrecioSpaMasajes));
        cardExtras.add(crearFila("Traslado VIP ($):", txtPrecioTrasladoVIP));
        cardExtras.add(Box.createVerticalStrut(12));

        JButton btnGuardarExtras = new JButton("Actualizar Precios Extras");
        btnGuardarExtras.setBackground(new Color(22, 163, 74));
        btnGuardarExtras.setForeground(Color.WHITE);
        btnGuardarExtras.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnGuardarExtras.addActionListener(e -> guardarPreciosExtras());
        cardExtras.add(btnGuardarExtras);

        centro.add(cardProp);
        centro.add(cardExtras);
        add(centro, BorderLayout.CENTER);

        refrescarDatos();
    }

    private JPanel crearTarjeta(String titulo) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225), 1, true),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        JLabel lbl = new JLabel(titulo);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 14));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(lbl);
        p.add(Box.createVerticalStrut(10));
        return p;
    }

    private JPanel crearFila(String etiqueta, JComponent comp) {
        JPanel fila = new JPanel(new BorderLayout(8, 4));
        fila.setOpaque(false);
        fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        JLabel lbl = new JLabel(etiqueta);
        lbl.setPreferredSize(new Dimension(130, 24));
        fila.add(lbl, BorderLayout.WEST);
        fila.add(comp, BorderLayout.CENTER);
        return fila;
    }

    public void refrescarDatos() {
        Propiedad actual = (Propiedad) cmbPropiedades.getSelectedItem();
        cmbPropiedades.removeAllItems();
        for (Propiedad p : controlador.listarPropiedades()) {
            cmbPropiedades.addItem(p);
        }
        if (actual != null) {
            cmbPropiedades.setSelectedItem(actual);
        }
        cargarDatosPropiedadSeleccionada();
        txtPrecioMascota.setText(String.format("%.2f", controlador.getPrecioMascota()));
        txtPrecioCamaExtra.setText(String.format("%.2f", controlador.getPrecioCamaExtra()));
        txtPrecioDesayuno.setText(String.format("%.2f", controlador.getPrecioDesayuno()));
        txtPrecioJacuzzi.setText(String.valueOf(controlador.getPrecioJacuzzi()));
        txtPrecioPiscinaClimatizada.setText(String.valueOf(controlador.getPrecioPiscinaClimatizada()));
        txtPrecioChefPrivado.setText(String.valueOf(controlador.getPrecioChefPrivado()));
        txtPrecioSpaMasajes.setText(String.valueOf(controlador.getPrecioSpaMasajes()));
        txtPrecioTrasladoVIP.setText(String.valueOf(controlador.getPrecioTrasladoVIP()));
    }

    private void cargarDatosPropiedadSeleccionada() {
        Propiedad p = (Propiedad) cmbPropiedades.getSelectedItem();
        if (p != null) {
            txtNombrePropiedad.setText(p.getNombre());
            txtTarifaNoche.setText(String.valueOf(p.getTarifaPorNoche()));
            txtTarifaLimpieza.setText(String.valueOf(p.getTarifaLimpieza()));
        }
    }

    private void guardarPropiedad() {
        Propiedad p = (Propiedad) cmbPropiedades.getSelectedItem();
        try {
            String nombre = txtNombrePropiedad.getText();
            double noche = Double.parseDouble(txtTarifaNoche.getText().trim());
            double limpieza = Double.parseDouble(txtTarifaLimpieza.getText().trim());

            controlador.actualizarPropiedad(p, nombre, noche, limpieza);
            refrescarDatos();
            if (onCambiosGuardados != null) {
                onCambiosGuardados.run();
            }
            JOptionPane.showMessageDialog(this, "Propiedad actualizada correctamente.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese montos numéricos válidos.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (AlquilerException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void guardarPreciosExtras() {
        try {
            double mascota = Double.parseDouble(txtPrecioMascota.getText().trim());
            double cama = Double.parseDouble(txtPrecioCamaExtra.getText().trim());
            double desayuno = Double.parseDouble(txtPrecioDesayuno.getText().trim());

            if (mascota < 0 || cama < 0 || desayuno < 0) {
                JOptionPane.showMessageDialog(this, "Los precios no pueden ser negativos.");
                return;
            }

            controlador.setPrecioMascota(mascota);
            controlador.setPrecioCamaExtra(cama);
            controlador.setPrecioDesayuno(desayuno);
            controlador.setPrecioJacuzzi(Double.parseDouble(txtPrecioJacuzzi.getText().trim()));
            controlador.setPrecioPiscinaClimatizada(Double.parseDouble(txtPrecioPiscinaClimatizada.getText().trim()));
            controlador.setPrecioChefPrivado(Double.parseDouble(txtPrecioChefPrivado.getText().trim()));
            controlador.setPrecioSpaMasajes(Double.parseDouble(txtPrecioSpaMasajes.getText().trim()));
            controlador.setPrecioTrasladoVIP(Double.parseDouble(txtPrecioTrasladoVIP.getText().trim()));

            if (onCambiosGuardados != null) {
                onCambiosGuardados.run();
            }
            JOptionPane.showMessageDialog(this, "Precios de extras actualizados.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese precios numéricos válidos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
