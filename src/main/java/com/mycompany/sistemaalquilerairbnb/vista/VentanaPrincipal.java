/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaalquilerairbnb.vista;

import com.mycompany.sistemaalquilerairbnb.controlador.AirbnbControlador;
import com.mycompany.sistemaalquilerairbnb.modelo.Propiedad;
import java.awt.*;
import javax.swing.*;
/**
 *
 * @author Cristhian Navarro
 */
public class VentanaPrincipal extends JFrame {

    private static final String CARD_HUESPED = "HUESPED";
    private static final String CARD_PROPIEDADES = "PROPIEDADES";
    private static final String CARD_RESERVAS = "RESERVAS";
    private static final String CARD_LIQUIDACION = "LIQUIDACION";
    private static final String CARD_REPORTE = "REPORTE";
    private static final String CARD_ADMIN = "ADMIN";

    private final AirbnbControlador controlador;
    private final CardLayout cardLayout;
    private final JPanel panelContenedor;

    private final PanelRegistroCliente panelRegistro;
    private final JPanel panelSlotCompanera;
    private final PanelReservas panelReservas;
    private final PanelLiquidacion panelLiquidacion;
    private final ReporteGrafico reporteGrafico;

    private boolean esAdmin = false;

    private JButton btnAdmin;
    private JButton btnCambiarRol;

    private PanelAdministracion panelAdmin;
    
    private PanelPropiedad panelPropiedad;

    public VentanaPrincipal() {

        this.controlador = new AirbnbControlador();
        this.cardLayout = new CardLayout();
        this.panelContenedor = new JPanel(cardLayout);

        this.panelContenedor.setBackground(Estilo.FONDO_APP);

        setTitle("Sistema de Alquiler Airbnb");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(980, 620);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        getContentPane().setBackground(Estilo.FONDO_APP);

        JPanel barraNav = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 10)
        );

        barraNav.setBackground(Estilo.TEXTO_OSCURO);

        JButton btnHuesped = crearBotonNav("1. Huésped y Extras");
        JButton btnPropiedades = crearBotonNav("2. Propiedades");
        JButton btnReservas = crearBotonNav("3. Reservas y Check-Out");
        JButton btnLiquidacion = crearBotonNav("4. Liquidación (15% ISV)");
        JButton btnReporte = crearBotonNav("5. Reporte Gráfico");

        barraNav.add(btnHuesped);
        barraNav.add(btnPropiedades);
        barraNav.add(btnReservas);
        barraNav.add(btnLiquidacion);
        barraNav.add(btnReporte);

        btnAdmin = crearBotonNav("6. Administración");
        btnAdmin.setVisible(false);

        btnAdmin.addActionListener(e -> {
            panelAdmin.refrescarDatos();
            cardLayout.show(panelContenedor, CARD_ADMIN);
        });

        barraNav.add(btnAdmin);

        barraNav.add(Box.createHorizontalGlue());

        btnCambiarRol = new JButton("Rol: Cliente [Cambiar]");
        btnCambiarRol.setBackground(Estilo.CORAL_PRINCIPAL);
        btnCambiarRol.setForeground(Estilo.TARJETA_BLANCA);
        btnCambiarRol.setFocusPainted(false);

        btnCambiarRol.addActionListener(e -> alternarRol());

        barraNav.add(btnCambiarRol);

        add(barraNav, BorderLayout.NORTH);

        panelRegistro = new PanelRegistroCliente(controlador, null);
        panelSlotCompanera = crearSlotReservadoCompanera();
        panelLiquidacion = new PanelLiquidacion(controlador);
        reporteGrafico = new ReporteGrafico();

        panelReservas = new PanelReservas(
                controlador,
                panelRegistro,
                reserva -> {
                    panelLiquidacion.seleccionarReserva(reserva);
                    actualizarReporte();
                },
                this::actualizarReporte
        );

        panelRegistro.setOnHuespedRegistrado(
                huesped -> panelReservas.refrescarDatos()
        );

        panelRegistro.setOnHuespedEliminado(
                () -> panelReservas.refrescarDatos()
        );

        panelContenedor.add(panelRegistro, CARD_HUESPED);
        panelContenedor.add(panelSlotCompanera, CARD_PROPIEDADES);
        panelContenedor.add(panelReservas, CARD_RESERVAS);
        panelContenedor.add(panelLiquidacion, CARD_LIQUIDACION);
        panelContenedor.add(reporteGrafico, CARD_REPORTE);

        panelAdmin = new PanelAdministracion(controlador, () -> {
            panelRegistro.actualizarPreciosDesdeControlador();
            panelReservas.refrescarDatos();
        });

        panelContenedor.add(panelAdmin, CARD_ADMIN);

        add(panelContenedor, BorderLayout.CENTER);

        btnHuesped.addActionListener(e ->
                mostrarPantalla(CARD_HUESPED)
        );

        btnPropiedades.addActionListener(e ->
                mostrarPantalla(CARD_PROPIEDADES)
        );

        btnReservas.addActionListener(e -> {
            panelReservas.refrescarDatos();
            mostrarPantalla(CARD_RESERVAS);
        });

        btnLiquidacion.addActionListener(e -> {
            panelLiquidacion.refrescarReservas();
            mostrarPantalla(CARD_LIQUIDACION);
        });

        btnReporte.addActionListener(e -> {
            actualizarReporte();
            mostrarPantalla(CARD_REPORTE);
        });

        actualizarReporte();

        mostrarPantalla(CARD_HUESPED);
    }

    private JButton crearBotonNav(String texto) {

        JButton btn = new JButton(texto);

        btn.setBackground(Estilo.CORAL_PRINCIPAL);
        btn.setForeground(Estilo.TARJETA_BLANCA);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setFocusPainted(false);

        return btn;
    }

    private JPanel crearSlotReservadoCompanera() {

        JPanel slot = new JPanel(new BorderLayout(10, 10));

        slot.setBorder(
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        slot.setBackground(Estilo.FONDO_APP);

        panelPropiedad = new PanelPropiedad(
                controlador,
                propiedad -> alSeleccionarPropiedad(propiedad)
        );

        slot.add(panelPropiedad, BorderLayout.CENTER);

        return slot;
    }

    public void alSeleccionarPropiedad(Propiedad propiedad) {

        panelReservas.setPropiedadSeleccionada(propiedad);
        mostrarPantalla(CARD_RESERVAS);
    }

    public void actualizarEstadoPropiedad() {

        panelPropiedad.actualizarPropiedades();
        actualizarReporte();
    }

    private void mostrarPantalla(String card) {

        cardLayout.show(panelContenedor, card);
    }

    private void actualizarReporte() {

        reporteGrafico.actualizarDatos(
                controlador.listarPropiedades(),
                controlador.obtenerPropiedadMasPopular()
        );
    }
    
    private void alternarRol() {

        if (!esAdmin) {

            String clave = JOptionPane.showInputDialog(
                    this,
                    "Ingrese la contraseña de Administrador:",
                    "Acceso Administrador",
                    JOptionPane.PLAIN_MESSAGE
            );

            if (clave == null) {
                return;
            }

            if ("admin123".equals(clave)) {

                esAdmin = true;
                btnAdmin.setVisible(true);
                btnCambiarRol.setText("Rol: Admin [Salir]");
                panelAdmin.refrescarDatos();
                cardLayout.show(panelContenedor, CARD_ADMIN);

                JOptionPane.showMessageDialog(
                        this,
                        "Modo Administrador activado."
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Contraseña incorrecta.",
                        "Acceso denegado",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } else {

            esAdmin = false;
            btnAdmin.setVisible(false);
            btnCambiarRol.setText("Rol: Cliente [Cambiar]");
            panelRegistro.actualizarPreciosDesdeControlador();
            cardLayout.show(panelContenedor, CARD_HUESPED);

            JOptionPane.showMessageDialog(
                    this,
                    "Modo Cliente activado. Los precios están bloqueados."
            );
        }
    }
}