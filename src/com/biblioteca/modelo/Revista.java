package com.biblioteca.modelo;

public class Revista extends Material {

    private int numeroEdicion;
    private String periodicidad; // mensual, semanal, etc.

    public Revista(int id, String codigo, String titulo, int anioPublicacion,
                    int cantidadTotal, int numeroEdicion, String periodicidad) {
        super(id, codigo, titulo, anioPublicacion, cantidadTotal);
        this.numeroEdicion = numeroEdicion;
        this.periodicidad = periodicidad;
    }

    @Override
    public String obtenerTipo() {
        return "REVISTA";
    }

    @Override
    public String obtenerDetalleEspecifico() {
        return "Edición N°" + numeroEdicion + " | Periodicidad: " + periodicidad;
    }

    @Override
    public int obtenerDiasPrestamo() {
        return 7; // las revistas se prestan por 7 días
    }

    public int getNumeroEdicion() { return numeroEdicion; }
    public void setNumeroEdicion(int numeroEdicion) { this.numeroEdicion = numeroEdicion; }

    public String getPeriodicidad() { return periodicidad; }
    public void setPeriodicidad(String periodicidad) { this.periodicidad = periodicidad; }
}
