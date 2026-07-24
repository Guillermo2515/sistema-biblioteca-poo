package com.biblioteca.modelo;

public class DVD extends Material {

    private int duracionMinutos;
    private String director;

    public DVD(int id, String codigo, String titulo, int anioPublicacion,
               int cantidadTotal, int duracionMinutos, String director) {
        super(id, codigo, titulo, anioPublicacion, cantidadTotal);
        this.duracionMinutos = duracionMinutos;
        this.director = director;
    }

    @Override
    public String obtenerTipo() {
        return "DVD";
    }

    @Override
    public String obtenerDetalleEspecifico() {
        return "Director: " + director + " | Duración: " + duracionMinutos + " min";
    }

    @Override
    public int obtenerDiasPrestamo() {
        return 3; // los DVD se prestan por 3 días
    }

    public int getDuracionMinutos() { return duracionMinutos; }
    public void setDuracionMinutos(int duracionMinutos) { this.duracionMinutos = duracionMinutos; }

    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }
}
