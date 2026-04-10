package com.barberia.model;

public class Reserva {
    private String nombre;
    private String telefono;
    private String fecha;
    private String hora;
    private String servicio;

    public Reserva() {}

    public Reserva(String nombre, String telefono, String fecha, String hora, String servicio) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.fecha = fecha;
        this.hora = hora;
        this.servicio = servicio;
    }

    public String toFileString() {
        return nombre + "," + telefono + "," + fecha + "," + hora + "," + servicio;
    }

    public static Reserva fromFileString(String linea) {
        String[] p = linea.split(",");
        return new Reserva(p[0], p[1], p[2], p[3], p[4]);
    }

    // getters y setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getHora() { return hora; }
    public void setHora(String hora) { this.hora = hora; }

    public String getServicio() { return servicio; }
    public void setServicio(String servicio) { this.servicio = servicio; }
}