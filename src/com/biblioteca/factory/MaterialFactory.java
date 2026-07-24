package com.biblioteca.factory;

import com.biblioteca.modelo.DVD;
import com.biblioteca.modelo.Libro;
import com.biblioteca.modelo.Material;
import com.biblioteca.modelo.Revista;

/**
 * PATRON DE DISEÑO: FACTORY METHOD
 * Centraliza la creación de objetos Material, evitando que el resto
 * del sistema conozca los detalles de construcción de cada subclase.
 */
public class MaterialFactory {

    public static Material crearLibro(int id, String codigo, String titulo, int anio,
                                       int cantidad, String autor, String isbn, String genero) {
        return new Libro(id, codigo, titulo, anio, cantidad, autor, isbn, genero);
    }

    public static Material crearRevista(int id, String codigo, String titulo, int anio,
                                         int cantidad, int edicion, String periodicidad) {
        return new Revista(id, codigo, titulo, anio, cantidad, edicion, periodicidad);
    }

    public static Material crearDVD(int id, String codigo, String titulo, int anio,
                                     int cantidad, int duracion, String director) {
        return new DVD(id, codigo, titulo, anio, cantidad, duracion, director);
    }
}
