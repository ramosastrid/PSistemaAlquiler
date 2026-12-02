/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaalquilerairbnb.vista;

import com.mycompany.sistemaalquilerairbnb.controlador.AirbnbControlador;
import com.mycompany.sistemaalquilerairbnb.modelo.Huesped;
import com.mycompany.sistemaalquilerairbnb.modelo.ServicioExtra;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import javax.swing.*;
/**
 *
 * @author Cristhian Navarro
 */
public class PanelRegistroCliente extends JPanel {
    private final AirbnbControlador controlador;
    private  Consumer<Huesped> onHuespedRegistrado;
    private Runnable onHuespedEliminado;

    private final JTextField txtIdPasaporte;
    private final JTextField txtNombreCompleto;
    private final JTextField txtContacto;

    private final JRadioButton rbMascotaSi;
    private final JRadioButton rbMascotaNo;
    private final JTextField txtCargoMascota;

    private final JCheckBox chkCamaExtra;
    private final JTextField txtCostoCamaExtra;
    private final JCheckBox chkDesayuno;
    private final JTextField txtCostoDesayuno;

    private JCheckBox chkJacuzzi;
    private JTextField txtCostoJacuzzi;

    private JCheckBox chkPiscinaClimatizada;
    private JTextField txtCostoPiscinaClimatizada;

    private JCheckBox chkChefPrivado;
    private JTextField txtCostoChefPrivado;

    private JCheckBox chkSpaMasajes;
    private JTextField txtCostoSpaMasajes;

    private JCheckBox chkTrasladoVIP;
    private JTextField txtCostoTrasladoVIP;
    
    private JButton btnModificar;
    private JButton btnEliminar;
    private int indiceSeleccionado = -1;
    
    private final JEditorPane areaResumen;
    private Huesped ultimoHuesped;

    public PanelRegistroCliente(AirbnbControlador controlador, Consumer<Huesped> onHuespedRegistrado) {
        this.controlador = controlador;
        this.onHuespedRegistrado = onHuespedRegistrado;

        setLayout(new BorderLayout(15, 15));
        setBackground(Estilo.FONDO_APP);
        setBackground(new Color(241, 245, 249));

        JLabel lblTitulo = new JLabel("Registro de Huésped, Mascota y Extras");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTitulo.setForeground(Estilo.TEXTO_OSCURO);
        add(lblTitulo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridLayout(1, 2, 20, 0));
        centro.setOpaque(false);

        JPanel formulario = new JPanel();
        formulario.setLayout(new BoxLayout(formulario, BoxLayout.Y_AXIS));
        formulario.setBackground(Color.WHITE);
        formulario.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225), 1, true),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        txtIdPasaporte = new JTextField();
        txtNombreCompleto = new JTextField();
        txtContacto = new JTextField();

        formulario.add(crearSeccion("DATOS DEL HUÉSPED"));
        formulario.add(crearFila("ID / Pasaporte:", txtIdPasaporte));
        formulario.add(crearFila("Nombre Completo:", txtNombreCompleto));
        formulario.add(crearFila("Teléfono / Correo:", txtContacto));

        formulario.add(Box.createVerticalStrut(12));
        formulario.add(crearSeccion("MASCOTA Y SERVICIOS EXTRA"));

        JPanel filaMascota = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        filaMascota.setOpaque(false);
        filaMascota.add(new JLabel("¿Lleva mascota?"));

        rbMascotaSi = new JRadioButton("Sí");
        rbMascotaNo = new JRadioButton("No", true);
        ButtonGroup grupoMascota = new ButtonGroup();
        grupoMascota.add(rbMascotaSi);
        grupoMascota.add(rbMascotaNo);

        txtCargoMascota = new JTextField("25.00", 6);
        txtCargoMascota.setEnabled(false);

        rbMascotaSi.addActionListener(e -> txtCargoMascota.setEnabled(true));
        rbMascotaNo.addActionListener(e -> {
            txtCargoMascota.setEnabled(false);
            txtCargoMascota.setText("25.00");
        });

        filaMascota.add(rbMascotaSi);
        filaMascota.add(rbMascotaNo);
        filaMascota.add(new JLabel("Cargo ($):"));
        filaMascota.add(txtCargoMascota);
        formulario.add(filaMascota);

        chkCamaExtra = new JCheckBox("Cama extra");
        txtCostoCamaExtra = new JTextField("20.00", 6);
        txtCostoCamaExtra.setEnabled(false);
        chkCamaExtra.addActionListener(e -> txtCostoCamaExtra.setEnabled(chkCamaExtra.isSelected()));

        JPanel filaCama = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        filaCama.setOpaque(false);
        filaCama.add(chkCamaExtra);
        filaCama.add(new JLabel("Costo ($):"));
        filaCama.add(txtCostoCamaExtra);
        formulario.add(filaCama);

        chkDesayuno = new JCheckBox("Desayuno");
        txtCostoDesayuno = new JTextField("15.00", 6);
        txtCostoDesayuno.setEnabled(false);
        chkDesayuno.addActionListener(e -> txtCostoDesayuno.setEnabled(chkDesayuno.isSelected()));

        JPanel filaDesayuno = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        filaDesayuno.setOpaque(false);
        filaDesayuno.add(chkDesayuno);
        filaDesayuno.add(new JLabel("Costo ($):"));
        filaDesayuno.add(txtCostoDesayuno);
        formulario.add(filaDesayuno);
        formulario.add(Box.createVerticalStrut(12));
        formulario.add(crearSeccion("AMENIDADES Y SERVICIOS DE LUJO"));

        chkJacuzzi = new JCheckBox("Jacuzzi privado");
        txtCostoJacuzzi = new JTextField("0.00", 6);
        txtCostoJacuzzi.setEnabled(false);
        txtCostoJacuzzi.setEditable(false);
        chkJacuzzi.addActionListener(e -> aplicarEstadoCostoLujo(chkJacuzzi, txtCostoJacuzzi));
        formulario.add(crearFilaExtra(chkJacuzzi, txtCostoJacuzzi));

        chkPiscinaClimatizada = new JCheckBox("Piscina climatizada");
        txtCostoPiscinaClimatizada = new JTextField("0.00", 6);
        txtCostoPiscinaClimatizada.setEnabled(false);
        txtCostoPiscinaClimatizada.setEditable(false);
        chkPiscinaClimatizada.addActionListener(e -> aplicarEstadoCostoLujo(chkPiscinaClimatizada, txtCostoPiscinaClimatizada));
        formulario.add(crearFilaExtra(chkPiscinaClimatizada, txtCostoPiscinaClimatizada));

        chkChefPrivado = new JCheckBox("Chef privado");
        txtCostoChefPrivado = new JTextField("0.00", 6);
        txtCostoChefPrivado.setEnabled(false);
        txtCostoChefPrivado.setEditable(false);
        chkChefPrivado.addActionListener(e -> aplicarEstadoCostoLujo(chkChefPrivado, txtCostoChefPrivado));
        formulario.add(crearFilaExtra(chkChefPrivado, txtCostoChefPrivado));

        chkSpaMasajes = new JCheckBox("Spa y masajes");
        txtCostoSpaMasajes = new JTextField("0.00", 6);
        txtCostoSpaMasajes.setEnabled(false);
        txtCostoSpaMasajes.setEditable(false);
        chkSpaMasajes.addActionListener(e -> aplicarEstadoCostoLujo(chkSpaMasajes, txtCostoSpaMasajes));
        formulario.add(crearFilaExtra(chkSpaMasajes, txtCostoSpaMasajes));

        chkTrasladoVIP = new JCheckBox("Traslado VIP");
        txtCostoTrasladoVIP = new JTextField("0.00", 6);
        txtCostoTrasladoVIP.setEnabled(false);
        txtCostoTrasladoVIP.setEditable(false);
        chkTrasladoVIP.addActionListener(e -> aplicarEstadoCostoLujo(chkTrasladoVIP, txtCostoTrasladoVIP));
        formulario.add(crearFilaExtra(chkTrasladoVIP, txtCostoTrasladoVIP));
        formulario.add(Box.createVerticalStrut(15));

        JButton btnRegistrar = new JButton("Guardar Huésped");
        btnRegistrar.setBackground(Estilo.CORAL_PRINCIPAL);
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnRegistrar.setFocusPainted(false);
        btnRegistrar.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnRegistrar.addActionListener(e -> registrar());
        formulario.add(btnRegistrar);

        formulario.add(Box.createVerticalStrut(10));

JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
panelBotones.setOpaque(false);
panelBotones.setAlignmentX(Component.LEFT_ALIGNMENT);

btnModificar = new JButton("Limpiar Campos");
btnModificar.setBackground(new Color(100, 116, 139));
btnModificar.setForeground(Estilo.TARJETA_BLANCA);
btnModificar.setFocusPainted(false);

btnModificar.addActionListener(e -> {
    txtIdPasaporte.setText("");
    txtNombreCompleto.setText("");
    txtContacto.setText("");
    rbMascotaNo.setSelected(true);
    txtCargoMascota.setEnabled(false);

    chkCamaExtra.setSelected(false);
    txtCostoCamaExtra.setEnabled(false);
    chkDesayuno.setSelected(false);
    txtCostoDesayuno.setEnabled(false);

    chkJacuzzi.setSelected(false);
    txtCostoJacuzzi.setEnabled(false);
    chkPiscinaClimatizada.setSelected(false);
    txtCostoPiscinaClimatizada.setEnabled(false);
    chkChefPrivado.setSelected(false);
    txtCostoChefPrivado.setEnabled(false);
    chkSpaMasajes.setSelected(false);
    txtCostoSpaMasajes.setEnabled(false);
    chkTrasladoVIP.setSelected(false);
    txtCostoTrasladoVIP.setEnabled(false);

    actualizarPreciosDesdeControlador();
    txtIdPasaporte.requestFocus();
});
    
btnEliminar = new JButton("Eliminar");
btnEliminar.setBackground(Estilo.TEXTO_OSCURO);
btnEliminar.setForeground(Estilo.TARJETA_BLANCA);
btnEliminar.setFocusPainted(false);

panelBotones.add(btnModificar);
panelBotones.add(btnEliminar);
formulario.add(panelBotones);
btnEliminar.addActionListener(e -> {
    if (indiceSeleccionado < 0) {
        JOptionPane.showMessageDialog(this, "Selecciona o carga un huésped para eliminar.");
        return;
    }
    int confirm = JOptionPane.showConfirmDialog(
            this,
            "¿Seguro que deseas eliminar este huésped?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION
    );
   if (confirm == JOptionPane.YES_OPTION) {
    controlador.eliminarHuesped(ultimoHuesped);
ultimoHuesped = null;
    indiceSeleccionado = -1;
    ultimoHuesped = null;
    limpiarFormulario();
    if (onHuespedEliminado != null) {
    onHuespedEliminado.run();
}
    JOptionPane.showMessageDialog(this, "Huésped eliminado.");
}
});
        areaResumen = new JEditorPane("text/html", "");
areaResumen.setEditable(false);
areaResumen.setBackground(Estilo.FONDO_APP);
areaResumen.putClientProperty(JEditorPane.HONOR_DISPLAY_PROPERTIES, Boolean.TRUE);
areaResumen.setFont(new Font("SansSerif", Font.PLAIN, 13));
areaResumen.setText("<html><body style='font-family:SansSerif;background:#F8FAFC;padding:16px;color:#64748B;'>"
        + "<div style='background:#FFFFFF;border:1px solid #E2E8F0;padding:16px;'>"
        + "<div style='font-weight:bold;color:#0F172A;font-size:15px;'>Resumen del Huésped</div>"
        + "<p style='margin-top:6px;'>Completa los datos y presiona <b>Guardar Huésped</b> para ver la tarjeta.</p>"
        + "</div></body></html>");
        
        JScrollPane scrollFormulario = new JScrollPane(formulario);
        scrollFormulario.setBorder(Estilo.bordeTarjeta());
        scrollFormulario.getViewport().setBackground(Estilo.TARJETA_BLANCA);
        centro.add(scrollFormulario);
        centro.add(new JScrollPane(areaResumen));
        add(centro, BorderLayout.CENTER);
        
        actualizarPreciosDesdeControlador();
    }

    private JLabel crearSeccion(String titulo) {
        JLabel lbl = new JLabel(titulo);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 12));
        lbl.setForeground(new Color(51, 65, 85));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }
    private JPanel crearFilaExtra(JCheckBox check, JTextField campoCosto) {
        JPanel fila = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        fila.setOpaque(false);
        check.setOpaque(false);
        check.setForeground(Estilo.TEXTO_OSCURO);
        fila.add(check);
        JLabel lbl = new JLabel("Costo ($):");
        lbl.setForeground(Estilo.TEXTO_SUAVE);
        fila.add(lbl);
        fila.add(campoCosto);
        return fila;
    }
    private JPanel crearFila(String etiqueta, JTextField campo) {
        JPanel fila = new JPanel(new BorderLayout(8, 4));
        fila.setOpaque(false);
        fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        JLabel lbl = new JLabel(etiqueta);
        lbl.setPreferredSize(new Dimension(135, 24));
        fila.add(lbl, BorderLayout.WEST);
        fila.add(campo, BorderLayout.CENTER);
        return fila;
    }

    private double leerMonto(String texto, double defecto) {
        try {
            return Math.max(0.0, Double.parseDouble(texto.trim()));
        } catch (NumberFormatException ex) {
            return defecto;
        }
    }

    private void registrar() {
        String id = txtIdPasaporte.getText().trim();
        String nombre = txtNombreCompleto.getText().trim();
        String contacto = txtContacto.getText().trim();

        if (id.isEmpty() || nombre.isEmpty() || contacto.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Completa ID/Pasaporte, Nombre Completo y Teléfono/Correo.",
                    "Campos requeridos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean llevaMascota = rbMascotaSi.isSelected();
        ultimoHuesped = controlador.registrarHuesped(id, nombre, contacto, llevaMascota);
        indiceSeleccionado = 0;

        List<ServicioExtra> extras = getExtrasSeleccionados();
StringBuilder filas = new StringBuilder();
double totalExtras = getCargoMascota();
if (llevaMascota) {
    filas.append("<tr><td style='padding:4px 0;'>Mascota</td><td style='text-align:right;font-weight:bold;'>$")
         .append(String.format("%.2f", getCargoMascota())).append("</td></tr>");
}
for (ServicioExtra ex : extras) {
    totalExtras += ex.getCosto();
    filas.append("<tr><td style='padding:4px 0;'>").append(ex.getNombre())
         .append("</td><td style='text-align:right;font-weight:bold;'>$")
         .append(String.format("%.2f", ex.getCosto())).append("</td></tr>");
}
if (filas.length() == 0) {
    filas.append("<tr><td colspan='2' style='color:#64748B;padding:4px 0;'>Sin extras seleccionados</td></tr>");
}

String html = "<html><body style='font-family:SansSerif;background:#F8FAFC;padding:16px;color:#1E293B;'>"
        + "<div style='background:#FFFFFF;border:1px solid #E2E8F0;padding:16px;'>"
        + "<div style='font-size:11px;font-weight:bold;color:#FF385C;'>RESUMEN DEL HUÉSPED</div>"
        + "<div style='font-size:18px;font-weight:bold;color:#0F172A;margin:4px 0 12px 0;'>" + ultimoHuesped.getNombreCompleto() + "</div>"
        + "<table style='width:100%;font-size:12px;border-collapse:collapse;margin-bottom:10px;'>"
        + "<tr><td style='color:#64748B;padding:3px 0;'>ID / Pasaporte</td><td style='text-align:right;font-weight:bold;'>" + ultimoHuesped.getIdPasaporte() + "</td></tr>"
        + "<tr><td style='color:#64748B;padding:3px 0;'>Contacto</td><td style='text-align:right;font-weight:bold;'>" + ultimoHuesped.getTelefonoCorreo() + "</td></tr>"
        + "</table><hr style='border:0;border-top:1px solid #E2E8F0;'>"
        + "<div style='font-weight:bold;font-size:12px;margin:8px 0 4px 0;'>Extras y Servicios</div>"
        + "<table style='width:100%;font-size:12px;border-collapse:collapse;'>" + filas + "</table>"
        + "<div style='margin-top:12px;padding:10px;background:#FFF1F2;color:#BE123C;font-weight:bold;'>Total Extras: $"
        + String.format("%.2f", totalExtras) + "</div></div></body></html>";
areaResumen.setText(html);
       

        if (onHuespedRegistrado != null) {
            onHuespedRegistrado.accept(ultimoHuesped);
        }
    }

    public Huesped getUltimoHuesped() {
        return ultimoHuesped;
    }

    public double getCargoMascota() {
        return rbMascotaSi.isSelected() ? leerMonto(txtCargoMascota.getText(), 25.0) : 0.0;
    }

    public List<ServicioExtra> getExtrasSeleccionados() {
        List<ServicioExtra> extras = new ArrayList<>();
        if (chkCamaExtra.isSelected()) {
            extras.add(new ServicioExtra("Cama extra", leerMonto(txtCostoCamaExtra.getText(), 20.0)));
        }
        if (chkDesayuno.isSelected()) {
            extras.add(new ServicioExtra("Desayuno", leerMonto(txtCostoDesayuno.getText(), 15.0)));
        }
        if (chkJacuzzi.isSelected()) {
         extras.add(new ServicioExtra("Jacuzzi privado", leerMonto(txtCostoJacuzzi.getText(), controlador.getPrecioJacuzzi())));
     }
     if (chkPiscinaClimatizada.isSelected()) {
         extras.add(new ServicioExtra("Piscina climatizada", leerMonto(txtCostoPiscinaClimatizada.getText(), controlador.getPrecioPiscinaClimatizada())));
     }
     if (chkChefPrivado.isSelected()) {
         extras.add(new ServicioExtra("Chef privado", leerMonto(txtCostoChefPrivado.getText(), controlador.getPrecioChefPrivado())));
     }
     if (chkSpaMasajes.isSelected()) {
         extras.add(new ServicioExtra("Spa y masajes", leerMonto(txtCostoSpaMasajes.getText(), controlador.getPrecioSpaMasajes())));
     }
     if (chkTrasladoVIP.isSelected()) {
         extras.add(new ServicioExtra("Traslado VIP", leerMonto(txtCostoTrasladoVIP.getText(), controlador.getPrecioTrasladoVIP())));
     }
        return extras;
    }
    
    public void setOnHuespedRegistrado(Consumer<Huesped> onHuespedRegistrado) {
        this.onHuespedRegistrado = onHuespedRegistrado;
    }
    public void setOnHuespedEliminado(Runnable onHuespedEliminado) {
    this.onHuespedEliminado = onHuespedEliminado;
}
    public void actualizarPreciosDesdeControlador() {
    txtCargoMascota.setText(String.format("%.2f", controlador.getPrecioMascota()));
        txtCostoCamaExtra.setText(String.format("%.2f", controlador.getPrecioCamaExtra()));
        txtCostoDesayuno.setText(String.format("%.2f", controlador.getPrecioDesayuno()));

        txtCostoJacuzzi.setText(String.format("%.2f", controlador.getPrecioJacuzzi()));
        txtCostoPiscinaClimatizada.setText(String.format("%.2f", controlador.getPrecioPiscinaClimatizada()));
        txtCostoChefPrivado.setText(String.format("%.2f", controlador.getPrecioChefPrivado()));
        txtCostoSpaMasajes.setText(String.format("%.2f", controlador.getPrecioSpaMasajes()));
        txtCostoTrasladoVIP.setText(String.format("%.2f", controlador.getPrecioTrasladoVIP()));

        txtCargoMascota.setEditable(false);
        txtCostoCamaExtra.setEditable(false);
        txtCostoDesayuno.setEditable(false);
        txtCostoJacuzzi.setEditable(false);
        txtCostoPiscinaClimatizada.setEditable(false);
        txtCostoChefPrivado.setEditable(false);
        txtCostoSpaMasajes.setEditable(false);
        txtCostoTrasladoVIP.setEditable(false);

    }
    
    private Huesped construirHuespedDesdeFormulario() {
        String id = txtIdPasaporte.getText().trim();
        String nombre = txtNombreCompleto.getText().trim();
        String contacto = txtContacto.getText().trim();
        boolean llevaMascota = rbMascotaSi.isSelected();
        return controlador.registrarHuesped(id, nombre, contacto, llevaMascota);
    }

    private void limpiarFormulario() {
        txtIdPasaporte.setText("");
        txtNombreCompleto.setText("");
        txtContacto.setText("");
        rbMascotaNo.setSelected(true);
        txtCargoMascota.setEnabled(false);

        chkCamaExtra.setSelected(false);
        txtCostoCamaExtra.setEnabled(false);
        chkDesayuno.setSelected(false);
        txtCostoDesayuno.setEnabled(false);

        chkJacuzzi.setSelected(false);
        chkPiscinaClimatizada.setSelected(false);
        chkChefPrivado.setSelected(false);
        chkSpaMasajes.setSelected(false);
        chkTrasladoVIP.setSelected(false);

        areaResumen.setText("");
        ultimoHuesped = null;
        actualizarPreciosDesdeControlador();
    }
    private void aplicarEstadoCostoLujo(JCheckBox chk, JTextField campo) {
    boolean sel = chk.isSelected();
    campo.setEnabled(sel);
    campo.setEditable(false);
    campo.setFont(new Font("SansSerif", sel ? Font.BOLD : Font.PLAIN, 12));
    campo.setForeground(sel ? Estilo.TEXTO_OSCURO : Estilo.TEXTO_SUAVE);
}
}

