/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaalquilerairbnb.vista;
import com.mycompany.sistemaalquilerairbnb.controlador.AirbnbControlador;
import com.mycompany.sistemaalquilerairbnb.excepciones.AlquilerException;
import com.mycompany.sistemaalquilerairbnb.modelo.*;
import java.awt.*;
import java.util.List;
import java.util.function.Consumer;
import javax.swing.*;
import java.util.Date;
import java.util.Calendar;
import java.time.LocalDate;
import java.time.ZoneId;
/**
 *
 * @author Cristhian Navarro
 */
public class PanelReservas extends JPanel {
    private final AirbnbControlador controlador;
    private final PanelRegistroCliente panelCliente;
    private final Consumer<Reserva> onReservaCreada;
    private final Runnable onEstadoCambiado;

    private final JComboBox<Huesped> cmbHuespedes;
    private final JComboBox<Propiedad> cmbPropiedades;
    private final JSpinner spnFechaEntrada;
private final JSpinner spnFechaSalida;
    private final DefaultListModel<Reserva> modeloListaReservas;
    private final JList<Reserva> listaReservas;
    private final JProgressBar barraLimpieza;
    private final JLabel lblEstadoPropiedad;
    private JButton btnModificarReserva;
    private JButton btnEliminarReserva;
    
    public PanelReservas(AirbnbControlador controlador,
        PanelRegistroCliente panelCliente,
        Consumer<Reserva> onReservaCreada,
        Runnable onEstadoCambiado) {
        this.controlador = controlador;
        this.panelCliente = panelCliente;
        this.onReservaCreada = onReservaCreada;
        this.onEstadoCambiado = onEstadoCambiado;

        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        setBackground(new Color(241, 245, 249));

        JLabel lblTitulo = new JLabel("Reservas y Check-Out con Limpieza");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(15, 23, 42));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridLayout(1, 2, 20, 0));
        centro.setOpaque(false);

        // Columna izquierda: Crear reserva
        JPanel panelForm = new JPanel();
        panelForm.setLayout(new BoxLayout(panelForm, BoxLayout.Y_AXIS));
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225), 1, true),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        cmbHuespedes = new JComboBox<>();
        cmbPropiedades = new JComboBox<>();
       spnFechaEntrada = crearSelectorFecha();
spnFechaSalida = crearSelectorFecha();
        lblEstadoPropiedad = new JLabel("Estado: -");
        lblEstadoPropiedad.setFont(new Font("SansSerif", Font.BOLD, 12));

        cmbPropiedades.addActionListener(e -> actualizarEtiquetaEstado());

        panelForm.add(crearFila("Huésped:", cmbHuespedes));
        panelForm.add(crearFila("Propiedad:", cmbPropiedades));
       panelForm.add(crearFila("Fecha de entrada:", spnFechaEntrada));
panelForm.add(crearFila("Fecha de salida:", spnFechaSalida));

        JPanel filaEstado = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 6));
        filaEstado.setOpaque(false);
        filaEstado.add(lblEstadoPropiedad);
        panelForm.add(filaEstado);

        panelForm.add(Box.createVerticalStrut(12));

        JButton btnReservar = new JButton("Crear Reserva");
        btnReservar.setBackground(new Color(22, 163, 74));
        btnReservar.setForeground(Color.WHITE);
        btnReservar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnReservar.setFocusPainted(false);
        btnReservar.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnReservar.addActionListener(e -> crearReserva());
        panelForm.add(btnReservar);
        
     
        // Columna derecha: Reservas y Check-Out
        JPanel panelDerecha = new JPanel(new BorderLayout(10, 10));
        panelDerecha.setBackground(Color.WHITE);
        panelDerecha.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225), 1, true),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        modeloListaReservas = new DefaultListModel<>();
        listaReservas = new JList<>(modeloListaReservas);
        listaReservas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        panelDerecha.add(new JScrollPane(listaReservas), BorderLayout.CENTER);

        JPanel panelAcciones = new JPanel(new BorderLayout(8, 8));
        panelAcciones.setOpaque(false);

        JButton btnCheckOut = new JButton("Realizar Check-Out e Iniciar Limpieza");
        btnCheckOut.setBackground(new Color(217, 119, 6));
        btnCheckOut.setForeground(Color.WHITE);
        btnCheckOut.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnCheckOut.setFocusPainted(false);
        btnCheckOut.addActionListener(e -> ejecutarCheckOut());

        barraLimpieza = new JProgressBar(0, 100);
        barraLimpieza.setStringPainted(true);
        barraLimpieza.setString("Limpieza inactiva");

        panelAcciones.add(btnCheckOut, BorderLayout.NORTH);
        panelAcciones.add(barraLimpieza, BorderLayout.SOUTH);
        panelDerecha.add(panelAcciones, BorderLayout.SOUTH);

        centro.add(panelForm);
        centro.add(panelDerecha);
        add(centro, BorderLayout.CENTER);

        refrescarDatos();
    }

    private JPanel crearFila(String etiqueta, JComponent componente) {
        JPanel fila = new JPanel(new BorderLayout(8, 4));
        fila.setOpaque(false);
        fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        JLabel lbl = new JLabel(etiqueta);
        lbl.setPreferredSize(new Dimension(135, 24));
        fila.add(lbl, BorderLayout.WEST);
        fila.add(componente, BorderLayout.CENTER);
        return fila;
    }
    private JSpinner crearSelectorFecha() {
    SpinnerDateModel modelo = new SpinnerDateModel();
    JSpinner selector = new JSpinner(modelo);
    selector.setEditor(new JSpinner.DateEditor(selector, "dd/MM/yyyy"));
    return selector;
}

    public void refrescarDatos() {
       Huesped seleccionadoHuesped = (Huesped) cmbHuespedes.getSelectedItem();
        Propiedad seleccionadaProp = (Propiedad) cmbPropiedades.getSelectedItem();

        List<Huesped> huespedesActuales = controlador.listarHuespedes();
        cmbHuespedes.removeAllItems();
        for (Huesped h : huespedesActuales) {
            cmbHuespedes.addItem(h);
        }
        if (seleccionadoHuesped != null && huespedesActuales.contains(seleccionadoHuesped)) {
            cmbHuespedes.setSelectedItem(seleccionadoHuesped);
        } else if (cmbHuespedes.getItemCount() > 0) {
            cmbHuespedes.setSelectedIndex(cmbHuespedes.getItemCount() - 1);
        }

        cmbPropiedades.removeAllItems();
        for (Propiedad p : controlador.listarPropiedades()) {
            cmbPropiedades.addItem(p);
        }
        if (seleccionadaProp != null) {
            cmbPropiedades.setSelectedItem(seleccionadaProp);
        }

        modeloListaReservas.clear();
        for (Reserva r : controlador.listarReservas()) {
            modeloListaReservas.addElement(r);
        }

        actualizarEtiquetaEstado();
    }

    public void setPropiedadSeleccionada(Propiedad propiedad) {
        if (propiedad != null) {
            cmbPropiedades.setSelectedItem(propiedad);
            actualizarEtiquetaEstado();
        }
    }

    private void actualizarEtiquetaEstado() {
        Propiedad p = (Propiedad) cmbPropiedades.getSelectedItem();
        if (p == null) {
            lblEstadoPropiedad.setText("Estado: -");
            lblEstadoPropiedad.setForeground(Color.DARK_GRAY);
            return;
        }
        String estado = p.getEstado();
        lblEstadoPropiedad.setText("Estado: " + estado + " | $" + String.format("%.2f", p.getTarifaPorNoche()) + "/noche");
        if ("Disponible".equalsIgnoreCase(estado)) {
            lblEstadoPropiedad.setForeground(new Color(22, 163, 74));
        } else if ("Ocupado".equalsIgnoreCase(estado)) {
            lblEstadoPropiedad.setForeground(new Color(220, 38, 38));
        } else {
            lblEstadoPropiedad.setForeground(new Color(217, 119, 6));
        }
    }

    private void crearReserva() {
    Huesped huesped = (Huesped) cmbHuespedes.getSelectedItem();
    Propiedad propiedad = (Propiedad) cmbPropiedades.getSelectedItem();

    Date fechaEntradaDate = (Date) spnFechaEntrada.getValue();
    Date fechaSalidaDate = (Date) spnFechaSalida.getValue();

    LocalDate fechaEntrada = fechaEntradaDate.toInstant()
            .atZone(ZoneId.systemDefault()).toLocalDate();

    LocalDate fechaSalida = fechaSalidaDate.toInstant()
            .atZone(ZoneId.systemDefault()).toLocalDate();

    List<ServicioExtra> extras = (panelCliente != null)
            ? panelCliente.getExtrasSeleccionados()
            : java.util.Collections.emptyList();

    double cargoMascota = (panelCliente != null)
            ? panelCliente.getCargoMascota()
            : 0.0;

    try {
        Reserva reserva = controlador.crearReserva(
                huesped, propiedad, fechaEntrada, fechaSalida,
                extras, cargoMascota
        );

        refrescarDatos();
        listaReservas.setSelectedValue(reserva, true);

        if (onReservaCreada != null) {
            onReservaCreada.accept(reserva);
        }

        if (onEstadoCambiado != null) {
            onEstadoCambiado.run();
        }

        JOptionPane.showMessageDialog(this,
                "Reserva " + reserva.getIdReserva() + " creada con éxito.",
                "Reserva Confirmada", JOptionPane.INFORMATION_MESSAGE);

    } catch (AlquilerException ex) {
        JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "No se pudo reservar (" + ex.getEstadoActual() + ")",
                JOptionPane.WARNING_MESSAGE);
    }
}

    private void ejecutarCheckOut() {
        Reserva seleccionada = listaReservas.getSelectedValue();
        try {
            controlador.realizarCheckOut(seleccionada, barraLimpieza, () -> {
                refrescarDatos();
                if (onEstadoCambiado != null) {
                    onEstadoCambiado.run();
                }
            });
            refrescarDatos();
            if (onEstadoCambiado != null) {
                onEstadoCambiado.run();
            }
        } catch (AlquilerException ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Error en Check-Out",
                    JOptionPane.WARNING_MESSAGE);
        }
    }
}
