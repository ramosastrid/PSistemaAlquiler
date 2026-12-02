/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaalquilerairbnb.vista;

import com.mycompany.sistemaalquilerairbnb.controlador.AirbnbControlador;
import com.mycompany.sistemaalquilerairbnb.excepciones.AlquilerException;
import com.mycompany.sistemaalquilerairbnb.modelo.*;
import java.awt.*;
import javax.swing.*;
/**
 *
 * @author Cristhian Navarro
 */
public class PanelLiquidacion extends JPanel {
    private final AirbnbControlador controlador;
    private final JComboBox<Reserva> cmbReservas;
    private final JComboBox<String> cmbMetodoPago;
    private final JEditorPane areaDetalle;

    public PanelLiquidacion(AirbnbControlador controlador) {
        this.controlador = controlador;

        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        setBackground(new Color(241, 245, 249));

        JLabel lblTitulo = new JLabel("Liquidación y Cobro (15% ISV)");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(15, 23, 42));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel panelControles = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 8));
        panelControles.setBackground(Color.WHITE);
        panelControles.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225), 1, true),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));

        cmbReservas = new JComboBox<>();
        cmbReservas.setPreferredSize(new Dimension(260, 28));

        cmbMetodoPago = new JComboBox<>(new String[]{"Efectivo", "Tarjeta", "Transferencia"});
        cmbMetodoPago.setPreferredSize(new Dimension(140, 28));

        JButton btnCalcular = new JButton("Generar Liquidación");
       btnCalcular.setBackground(Estilo.CORAL_PRINCIPAL);
        btnCalcular.setForeground(Color.WHITE);
        btnCalcular.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnCalcular.setFocusPainted(false);
        btnCalcular.addActionListener(e -> generarLiquidacion());

        panelControles.add(new JLabel("Reserva:"));
        panelControles.add(cmbReservas);
        panelControles.add(new JLabel("Pago:"));
        panelControles.add(cmbMetodoPago);
        panelControles.add(btnCalcular);

        add(panelControles, BorderLayout.CENTER);

       areaDetalle = new JEditorPane("text/html", "");
areaDetalle.setEditable(false);
areaDetalle.setBackground(Estilo.FONDO_APP);
areaDetalle.putClientProperty(JEditorPane.HONOR_DISPLAY_PROPERTIES, Boolean.TRUE);
areaDetalle.setFont(new Font("SansSerif", Font.PLAIN, 13));
areaDetalle.setText("<html><body style='font-family:SansSerif;background:#F8FAFC;padding:16px;color:#64748B;'>"
        + "<div style='background:#FFFFFF;border:1px solid #E2E8F0;padding:18px;'>"
        + "<div style='font-size:11px;font-weight:bold;color:#FF385C;'>COMPROBANTE DE LIQUIDACIÓN</div>"
        + "<div style='font-size:16px;font-weight:bold;color:#0F172A;margin:4px 0 6px 0;'>Listo para facturar</div>"
        + "<p style='margin:0;font-size:12px;'>Selecciona una reserva y el método de pago, luego presiona <b>Generar Liquidación</b>.</p>"
        + "</div></body></html>");

        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setOpaque(false);
        panelInferior.add(new JScrollPane(areaDetalle), BorderLayout.CENTER);

        JPanel wrapperCentro = new JPanel(new BorderLayout(0, 12));
        wrapperCentro.setOpaque(false);
        wrapperCentro.add(panelControles, BorderLayout.NORTH);
        wrapperCentro.add(panelInferior, BorderLayout.CENTER);

        remove(panelControles);
        add(wrapperCentro, BorderLayout.CENTER);

        refrescarReservas();
    }

    public void refrescarReservas() {
        Reserva actual = (Reserva) cmbReservas.getSelectedItem();
        cmbReservas.removeAllItems();
        for (Reserva r : controlador.listarReservas()) {
            cmbReservas.addItem(r);
        }
        if (actual != null) {
            cmbReservas.setSelectedItem(actual);
        }
    }

    public void seleccionarReserva(Reserva reserva) {
        refrescarReservas();
        if (reserva != null) {
            cmbReservas.setSelectedItem(reserva);
        }
    }

    private void generarLiquidacion() {
        Reserva reserva = (Reserva) cmbReservas.getSelectedItem();
        String metodoPago = (String) cmbMetodoPago.getSelectedItem();

        try {
            Liquidacion liq = controlador.generarLiquidacion(reserva, metodoPago);
            Propiedad p = reserva.getPropiedad();
            double estadia = p.getTarifaPorNoche() * reserva.getNoches();
            double limpieza = p.getTarifaLimpieza();
            double extras = reserva.calcularTotalExtras();

         StringBuilder filasExtras = new StringBuilder();
if (!reserva.getExtras().isEmpty()) {
    for (ServicioExtra ex : reserva.getExtras()) {
        filasExtras.append("<tr><td style='padding:3px 0 3px 12px;color:#64748B;'>• ")
                   .append(ex.getNombre())
                   .append("</td><td style='text-align:right;color:#475569;'>$")
                   .append(String.format("%.2f", ex.getCosto()))
                   .append("</td></tr>");
    }
}

String html = "<html><body style='font-family:SansSerif;background:#F8FAFC;padding:16px;color:#1E293B;'>"
        + "<div style='background:#FFFFFF;border:1px solid #E2E8F0;padding:18px;'>"
        + "<div style='font-size:11px;font-weight:bold;color:#FF385C;'>COMPROBANTE DE LIQUIDACIÓN • " + reserva.getIdReserva() + "</div>"
        + "<div style='font-size:18px;font-weight:bold;color:#0F172A;margin:4px 0 12px 0;'>" + reserva.getHuesped().getNombreCompleto() + "</div>"
        + "<table style='width:100%;font-size:12px;border-collapse:collapse;margin-bottom:10px;'>"
        + "<tr><td style='color:#64748B;padding:3px 0;'>Propiedad</td><td style='text-align:right;font-weight:bold;'>" + p.getNombre() + " (" + p.getCodigo() + ")</td></tr>"
        + "<tr><td style='color:#64748B;padding:3px 0;'>Ambiente</td><td style='text-align:right;font-weight:bold;'>" + p.getAmbiente() + "</td></tr>"
        + "<tr><td style='color:#64748B;padding:3px 0;'>Método de pago</td><td style='text-align:right;font-weight:bold;'>" + liq.getMetodoPago() + "</td></tr>"
        + "</table>"
        + "<hr style='border:0;border-top:1px solid #E2E8F0;'>"
        + "<table style='width:100%;font-size:12px;border-collapse:collapse;margin-top:8px;'>"
        + "<tr><td style='padding:4px 0;'>Estadía (" + reserva.getNoches() + " noches × $" + String.format("%.2f", p.getTarifaPorNoche()) + ")</td><td style='text-align:right;font-weight:bold;'>$" + String.format("%.2f", estadia) + "</td></tr>"
        + "<tr><td style='padding:4px 0;'>Tarifa de limpieza</td><td style='text-align:right;font-weight:bold;'>$" + String.format("%.2f", limpieza) + "</td></tr>"
        + "<tr><td style='padding:4px 0;'>Mascota y extras</td><td style='text-align:right;font-weight:bold;'>$" + String.format("%.2f", extras) + "</td></tr>"
        + filasExtras
        + "</table>"
        + "<hr style='border:0;border-top:1px solid #E2E8F0;'>"
        + "<table style='width:100%;font-size:12px;border-collapse:collapse;margin-top:6px;'>"
        + "<tr><td style='color:#64748B;padding:3px 0;'>Subtotal</td><td style='text-align:right;font-weight:bold;'>$" + String.format("%.2f", liq.getSubtotal()) + "</td></tr>"
        + "<tr><td style='color:#64748B;padding:3px 0;'>ISV (15%)</td><td style='text-align:right;font-weight:bold;'>$" + String.format("%.2f", liq.getIsv()) + "</td></tr>"
        + "</table>"
        + "<div style='margin-top:12px;padding:12px;background:#FFF1F2;color:#BE123C;font-weight:bold;font-size:14px;'>"
        + "TOTAL A PAGAR: $" + String.format("%.2f", liq.getTotalPagar())
        + "</div></div></body></html>";

areaDetalle.setText(html);
        } catch (AlquilerException ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Liquidación no disponible",
                    JOptionPane.WARNING_MESSAGE);
        }
    }
}
