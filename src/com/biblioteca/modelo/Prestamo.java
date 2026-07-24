package com.biblioteca.modelo;

import java.time.LocalDate;

public class Prestamo {

    private int id;
    private int idMaterial;
    private int idUsuario;
    private String tituloMaterial;   // desnormalizado para reportes rápidos
    private String nombreUsuario;    // desnormalizado para reportes rápidos
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucionEsperada;
    private LocalDate fechaDevolucionReal; // null si aún no se devuelve
    private String estado; // ACTIVO, DEVUELTO, VENCIDO

    public Prestamo(int id, int idMaterial, int idUsuario, String tituloMaterial, String nombreUsuario,
                     LocalDate fechaPrestamo, LocalDate fechaDevolucionEsperada,
                     LocalDate fechaDevolucionReal, String estado) {
        this.id = id;
        this.idMaterial = idMaterial;
        this.idUsuario = idUsuario;
        this.tituloMaterial = tituloMaterial;
        this.nombreUsuario = nombreUsuario;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucionEsperada = fechaDevolucionEsperada;
        this.fechaDevolucionReal = fechaDevolucionReal;
        this.estado = estado;
    }

    public boolean estaVencido() {
        return fechaDevolucionReal == null && LocalDate.now().isAfter(fechaDevolucionEsperada);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdMaterial() { return idMaterial; }
    public void setIdMaterial(int idMaterial) { this.idMaterial = idMaterial; }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public String getTituloMaterial() { return tituloMaterial; }
    public void setTituloMaterial(String tituloMaterial) { this.tituloMaterial = tituloMaterial; }

    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario = nombreUsuario; }

    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public void setFechaPrestamo(LocalDate fechaPrestamo) { this.fechaPrestamo = fechaPrestamo; }

    public LocalDate getFechaDevolucionEsperada() { return fechaDevolucionEsperada; }
    public void setFechaDevolucionEsperada(LocalDate f) { this.fechaDevolucionEsperada = f; }

    public LocalDate getFechaDevolucionReal() { return fechaDevolucionReal; }
    public void setFechaDevolucionReal(LocalDate f) { this.fechaDevolucionReal = f; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return String.format("Préstamo #%d | %s -> %s | Desde: %s | Vence: %s | Estado: %s",
                id, nombreUsuario, tituloMaterial, fechaPrestamo, fechaDevolucionEsperada, estado);
    }
}
