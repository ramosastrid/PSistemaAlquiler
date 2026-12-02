/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaalquilerairbnb.controlador;

import com.mycompany.sistemaalquilerairbnb.excepciones.AlquilerException;
import com.mycompany.sistemaalquilerairbnb.hilos.HiloLimpiezaPropiedad;
import com.mycompany.sistemaalquilerairbnb.modelo.*;
import com.mycompany.sistemaalquilerairbnb.repositorio.RepositorioGenerico;
import java.util.*;
import javax.swing.JProgressBar;
import java.time.LocalDate;


/**
 *
 * @author Cristhian Navarro
 */
public class AirbnbControlador {
    private final RepositorioGenerico<Huesped> repoHuespedes = new RepositorioGenerico<>();
    private final RepositorioGenerico<Propiedad> repoPropiedades = new RepositorioGenerico<>();
    private final RepositorioGenerico<Reserva> repoReservas = new RepositorioGenerico<>();
    private final RepositorioGenerico<Liquidacion> repoLiquidaciones = new RepositorioGenerico<>();
    private final List<Huesped> listaHuespedes = repoHuespedes.listarTodos();
    private final List<Reserva> listaReservas = repoReservas.listarTodos();
    private int contadorReservas = 1;

    public AirbnbControlador() {
        cargarPropiedadesBase();
    }

    private void cargarPropiedadesBase() {
        repoPropiedades.agregar(new Propiedad("P-01", "Casa del Bosque", "Romántico", 120.0, 25.0));
        repoPropiedades.agregar(new Propiedad("P-02", "Villa Sol", "Vacacional", 150.0, 35.0));
        repoPropiedades.agregar(new Propiedad("P-03", "Loft Mirador", "Romántico", 95.0, 20.0));
        repoPropiedades.agregar(new Propiedad("P-04", "Quinta Palma", "Vacacional", 180.0, 40.0));
    }

    public Huesped registrarHuesped(String idPasaporte, String nombreCompleto, String telefonoCorreo, boolean llevaMascota) {
        Huesped huesped = new Huesped(idPasaporte, nombreCompleto, telefonoCorreo, llevaMascota);
        repoHuespedes.agregar(huesped);
        return huesped;
    }

    public void agregarPropiedad(Propiedad propiedad) {
        if (propiedad != null) {
            repoPropiedades.agregar(propiedad);
        }
    }

    public List<Huesped> listarHuespedes() {
        return repoHuespedes.listarTodos();
    }

    public List<Propiedad> listarPropiedades() {
        return repoPropiedades.listarTodos();
    }

    public List<Reserva> listarReservas() {
        return repoReservas.listarTodos();
    }

    public List<Liquidacion> listarLiquidaciones() {
        return repoLiquidaciones.listarTodos();
    }

    public Reserva crearReserva(Huesped huesped, Propiedad propiedad,
        int noches, List<ServicioExtra> extras, double cargoMascota)
        throws AlquilerException {

    LocalDate entrada = LocalDate.now();
    LocalDate salida = entrada.plusDays(noches);

    return crearReserva(huesped, propiedad, entrada, salida,
            extras, cargoMascota);
}

public Reserva crearReserva(Huesped huesped, Propiedad propiedad,
        LocalDate fechaEntrada, LocalDate fechaSalida,
        List<ServicioExtra> extras, double cargoMascota)
        throws AlquilerException {

    if (huesped == null) {
        throw new AlquilerException("Debe seleccionar o registrar un huésped antes de reservar.", "SIN_HUESPED");
    }

    if (propiedad == null) {
        throw new AlquilerException("Debe seleccionar una propiedad para continuar.", "SIN_PROPIEDAD");
    }

    if (fechaEntrada == null || fechaSalida == null
            || !fechaSalida.isAfter(fechaEntrada)) {
        throw new AlquilerException("La fecha de salida debe ser posterior a la fecha de entrada.", propiedad.getEstado());
    }

    String estadoActual = propiedad.getEstado();

    if (!"Disponible".equalsIgnoreCase(estadoActual)) {
        throw new AlquilerException(
                "La propiedad '" + propiedad.getNombre()
                + "' no está disponible (Estado: " + estadoActual + ").",
                estadoActual
        );
    }

    String idReserva = "RES-" + String.format("%03d", contadorReservas++);

    Reserva reserva = new Reserva(
            idReserva, huesped, propiedad, fechaEntrada, fechaSalida
    );

    if (huesped.isLlevaMascota() && cargoMascota > 0) {
        reserva.agregarExtra(new ServicioExtra("Cargo por Mascota", cargoMascota));
    }

    if (extras != null) {
        for (ServicioExtra extra : extras) {
            if (extra != null) {
                reserva.agregarExtra(extra);
            }
        }
    }

    propiedad.setEstado("Ocupado");
    propiedad.registrarSolicitud();
    repoReservas.agregar(reserva);

    return reserva;
}

    public Liquidacion generarLiquidacion(Reserva reserva, String metodoPago) throws AlquilerException {
        if (reserva == null) {
            throw new AlquilerException("Seleccione una reserva para calcular la liquidación.", "SIN_RESERVA");
        }
        Liquidacion liquidacion = new Liquidacion(reserva, metodoPago);
        repoLiquidaciones.agregar(liquidacion);
        return liquidacion;
    }

    public void realizarCheckOut(Reserva reserva, JProgressBar barraLimpieza, Runnable alTerminarLimpieza)
            throws AlquilerException {

        if (reserva == null || !reserva.isActiva()) {
            throw new AlquilerException("La reserva seleccionada no está activa.", "INACTIVA");
        }

        reserva.setActiva(false);
        Propiedad propiedad = reserva.getPropiedad();

        HiloLimpiezaPropiedad hilo = new HiloLimpiezaPropiedad(propiedad, barraLimpieza, alTerminarLimpieza);
        hilo.start();
    }

    public Map<String, Integer> contarPorEstado() {
        Map<String, Integer> conteo = new LinkedHashMap<>();
        conteo.put("Disponible", 0);
        conteo.put("Ocupado", 0);
        conteo.put("En Limpieza", 0);

        for (Propiedad p : repoPropiedades.listarTodos()) {
            String estado = p.getEstado();
            conteo.put(estado, conteo.getOrDefault(estado, 0) + 1);
        }
        return conteo;
    }

    public Propiedad obtenerPropiedadMasPopular() {
        Propiedad popular = null;
        for (Propiedad p : repoPropiedades.listarTodos()) {
            if (popular == null || p.getVecesSolicitada() > popular.getVecesSolicitada()) {
                popular = p;
            }
        }
        return popular;
    }
    
 public boolean modificarHuesped(int indice, Huesped huespedActualizado) {
        List<Huesped> actuales = repoHuespedes.listarTodos();
        if (indice < 0 || indice >= actuales.size() || huespedActualizado == null) {
            return false;
        }
        actuales.set(indice, huespedActualizado);
        return true;
    }

    public boolean eliminarHuesped(Huesped huesped) {
        if (huesped == null) {
            return false;
        }
       return repoHuespedes.eliminar(huesped);
    }

public boolean modificarReserva(int indice, Reserva reservaActualizada) {
    if (indice < 0 || indice >= listaReservas.size() || reservaActualizada == null) {
        return false;
    }
    listaReservas.set(indice, reservaActualizada);
    return true;
}

public boolean eliminarReserva(int indice) {
    if (indice < 0 || indice >= listaReservas.size()) {
        return false;
    }
    listaReservas.remove(indice);
    return true;
}
    // Precios globales configurables por el Administrador
    private double precioMascota = 25.0;
    private double precioCamaExtra = 20.0;
    private double precioDesayuno = 15.0;

    public double getPrecioMascota() {
        return precioMascota;
    }

    public void setPrecioMascota(double precioMascota) {
        this.precioMascota = precioMascota;
    }

    public double getPrecioCamaExtra() {
        return precioCamaExtra;
    }

    public void setPrecioCamaExtra(double precioCamaExtra) {
        this.precioCamaExtra = precioCamaExtra;
    }

    public double getPrecioDesayuno() {
        return precioDesayuno;
    }

    public void setPrecioDesayuno(double precioDesayuno) {
        this.precioDesayuno = precioDesayuno;
    }

    // extras de lujo configurables por el Administrador
    private double precioJacuzzi = 45.0;
    private double precioPiscinaClimatizada = 60.0;
    private double precioChefPrivado = 120.0;
    private double precioSpaMasajes = 85.0;
    private double precioTrasladoVIP = 50.0;

    public double getPrecioJacuzzi() 
    { 
        return precioJacuzzi; 
    }
    public void setPrecioJacuzzi(double precioJacuzzi) 
    { 
        this.precioJacuzzi = precioJacuzzi; 
    }

    public double getPrecioPiscinaClimatizada() 
    { 
        return precioPiscinaClimatizada; 
    }
    public void setPrecioPiscinaClimatizada(double precioPiscinaClimatizada) 
    { 
        this.precioPiscinaClimatizada = precioPiscinaClimatizada; 
    }

    public double getPrecioChefPrivado()
    { 
        return precioChefPrivado; 
    }
    public void setPrecioChefPrivado(double precioChefPrivado) 
    { 
        this.precioChefPrivado = precioChefPrivado;
    }

    public double getPrecioSpaMasajes() 
    { 
        return precioSpaMasajes; 
    }
    public void setPrecioSpaMasajes(double precioSpaMasajes) 
    {
        this.precioSpaMasajes = precioSpaMasajes;
    }

    public double getPrecioTrasladoVIP() 
    { 
        return precioTrasladoVIP;
    }
    public void setPrecioTrasladoVIP(double precioTrasladoVIP) 
    { 
        this.precioTrasladoVIP = precioTrasladoVIP;
    }
    
    public void actualizarPropiedad(Propiedad propiedad, String nuevoNombre, double nuevaTarifaNoche, double nuevaTarifaLimpieza) throws AlquilerException {
        if (propiedad == null) {
            throw new AlquilerException("Seleccione una propiedad válida.", "Sin selección");
        }
        if (nuevoNombre == null || nuevoNombre.trim().isEmpty()) {
            throw new AlquilerException("El nombre de la propiedad no puede estar vacío.", propiedad.getEstado());
        }
        if (nuevaTarifaNoche <= 0 || nuevaTarifaLimpieza < 0) {
            throw new AlquilerException("Las tarifas deben ser valores positivos.", propiedad.getEstado());
        }
        propiedad.setNombre(nuevoNombre.trim());
        propiedad.setTarifaPorNoche(nuevaTarifaNoche);
        propiedad.setTarifaLimpieza(nuevaTarifaLimpieza);
    }
}
