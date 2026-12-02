/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaalquilerairbnb.vista;
import com.mycompany.sistemaalquilerairbnb.modelo.Propiedad;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;
/**
 *
 * @author Cristhian Navarro
 */
public class ReporteGrafico extends JPanel {
    private List<Propiedad> propiedades = new ArrayList<>();
    private Propiedad propiedadMasPopular;

    public ReporteGrafico() {
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(700, 340));
    }

    public void actualizarDatos(List<Propiedad> listaPropiedades, Propiedad masPopular) {
        this.propiedades = (listaPropiedades != null) ? new ArrayList<>(listaPropiedades) : new ArrayList<>();
        this.propiedadMasPopular = masPopular;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int ancho = getWidth();
        int alto = getHeight();

        g2.setFont(new Font("SansSerif", Font.BOLD, 16));
        g2.setColor(new Color(30, 41, 59));
        g2.drawString("Reporte Gráfico - Solicitudes por Propiedad", 25, 30);

        String textoPopular = "Propiedad más popular: Sin solicitudes aún";
        if (propiedadMasPopular != null && propiedadMasPopular.getVecesSolicitada() > 0) {
            textoPopular = "Propiedad más popular: " + propiedadMasPopular.getNombre()
                    + " (" + propiedadMasPopular.getVecesSolicitada() + " solicitudes)";
        }

        g2.setFont(new Font("SansSerif", Font.BOLD, 13));
        g2.setColor(new Color(22, 101, 52));
        g2.fillRoundRect(25, 45, Math.max(360, ancho - 50), 30, 10, 10);
        g2.setColor(new Color(220, 252, 231));
        g2.drawString(textoPopular, 38, 65);

        if (propiedades.isEmpty()) {
            g2.setFont(new Font("SansSerif", Font.ITALIC, 13));
            g2.setColor(Color.GRAY);
            g2.drawString("No hay propiedades registradas para graficar.", 25, 115);
            g2.dispose();
            return;
        }

        int baseY = alto - 55;
        int inicioX = 55;
        int areaGraficoAlto = Math.max(90, baseY - 105);
        int areaGraficoAncho = Math.max(200, ancho - inicioX - 40);

        g2.setColor(new Color(148, 163, 184));
        g2.setStroke(new BasicStroke(2f));
        g2.drawLine(inicioX, baseY, inicioX + areaGraficoAncho, baseY);

        int maxSolicitudes = 1;
        for (Propiedad p : propiedades) {
            if (p.getVecesSolicitada() > maxSolicitudes) {
                maxSolicitudes = p.getVecesSolicitada();
            }
        }

        int cantidad = propiedades.size();
        int espacioPorBarra = areaGraficoAncho / cantidad;
        int anchoBarra = Math.max(32, Math.min(85, espacioPorBarra - 28));

        for (int i = 0; i < cantidad; i++) {
            Propiedad p = propiedades.get(i);
            int solicitudes = p.getVecesSolicitada();

            int altoBarra = (int) ((solicitudes / (double) maxSolicitudes) * areaGraficoAlto);
            int x = inicioX + (i * espacioPorBarra) + ((espacioPorBarra - anchoBarra) / 2);
            int y = baseY - altoBarra;

            boolean esPopular = (propiedadMasPopular != null
                    && p.getCodigo().equals(propiedadMasPopular.getCodigo())
                    && solicitudes > 0);

            g2.setColor(esPopular ? new Color(37, 99, 235) : new Color(100, 116, 139));
            g2.fillRoundRect(x, y, anchoBarra, altoBarra, 8, 8);

            g2.setFont(new Font("SansSerif", Font.BOLD, 12));
            g2.setColor(new Color(15, 23, 42));
            g2.drawString(String.valueOf(solicitudes), x + (anchoBarra / 2) - 4, y - 6);

            g2.setFont(new Font("SansSerif", Font.PLAIN, 11));
            g2.setColor(new Color(51, 65, 85));
            g2.drawString(p.getCodigo(), x + (anchoBarra / 2) - 12, baseY + 18);
        }

        g2.dispose();
    }
}
