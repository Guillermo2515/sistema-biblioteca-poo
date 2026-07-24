package com.biblioteca.modelo;

public class Libro extends Material {

    private String autor;
    private String isbn;
    private String genero;

    public Libro(int id, String codigo, String titulo, int anioPublicacion,
                 int cantidadTotal, String autor, String isbn, String genero) {
        super(id, codigo, titulo, anioPublicacion, cantidadTotal);
        this.autor = autor;
        this.isbn = isbn;
        this.genero = genero;
    }

    @Override
    public String obtenerTipo() {
        return "LIBRO";
    }

    @Override
    public String obtenerDetalleEspecifico() {
        return "Autor: " + autor + " | ISBN: " + isbn + " | Género: " + genero;
    }

    @Override
    public int obtenerDiasPrestamo() {
        return 14; // los libros se prestan por 14 días
    }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
}
