
package com.mycompany.sistemaalquilerairbnb.modelo;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Reserva {
    private String idReserva;
    private Huesped huesped;
    private Propiedad propiedad;
    private int noches;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private List<ServicioExtra> extras = new ArrayList<>();
    private boolean activa = true;

    public Reserva(String idReserva, Huesped huesped,
            Propiedad propiedad, int noches) {
        this.idReserva = idReserva;
        this.huesped = huesped;
        this.propiedad = propiedad;
        this.noches = noches;
    }

    public Reserva(String idReserva, Huesped huesped,
            Propiedad propiedad, LocalDate fechaEntrada,
            LocalDate fechaSalida) {
        this.idReserva = idReserva;
        this.huesped = huesped;
        this.propiedad = propiedad;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.noches = (int) java.time.temporal.ChronoUnit.DAYS
                .between(fechaEntrada, fechaSalida);
    }

    public void agregarExtra(ServicioExtra extra) {
        if (extra != null) {
            extras.add(extra);
        }
    }

    public double calcularTotalExtras() {
        double total = 0;
        for (ServicioExtra ex : extras) {
            total += ex.getCosto();
        }
        return total;
    }

    public String getIdReserva() { return idReserva; }
    public Huesped getHuesped() { return huesped; }
    public Propiedad getPropiedad() { return propiedad; }
    public int getNoches() { return noches; }
    public LocalDate getFechaEntrada() { return fechaEntrada; }
    public LocalDate getFechaSalida() { return fechaSalida; }
    public List<ServicioExtra> getExtras() { return extras; }
    public boolean isActiva() { return activa; }
    public void setActiva(boolean activa) { this.activa = activa; }

    @Override
public String toString() {
    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    if (fechaEntrada != null && fechaSalida != null) {
        return idReserva
                + " | " + propiedad.getNombre()
                + " | " + huesped.getNombreCompleto()
                + " | Entrada: " + fechaEntrada.format(formato)
                + " | Salida: " + fechaSalida.format(formato)
                + " | Noches: " + noches;
    }

    return idReserva + " | " + propiedad.getNombre()
            + " | " + huesped.getNombreCompleto()
            + " | Noches: " + noches;
}
}
