package com.biblioteca.interfaces;

/**
 * Interfaz que define el comportamiento de cualquier material
 * que pueda ser prestado dentro del sistema de biblioteca.
 * Representa el pilar de ABSTRACCION: define QUE debe hacer
 * un material prestable, sin importar COMO lo hace cada clase concreta.
 */
public interface Prestable {

    /**
     * Intenta prestar el material.
     * @return true si el préstamo fue exitoso, false si no había disponibilidad.
     */
    boolean prestar();

    /**
     * Registra la devolución del material.
     */
    void devolver();

    /**
     * Indica si el material está disponible para préstamo.
     */
    boolean estaDisponible();

    /**
     * Cada tipo de material define cuántos días dura su préstamo
     * (un libro no se presta igual que un DVD).
     */
    int obtenerDiasPrestamo();
}
