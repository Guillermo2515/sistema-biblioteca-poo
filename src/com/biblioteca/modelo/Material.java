package com.biblioteca.modelo;

import com.biblioteca.interfaces.Prestable;

/**
 * Clase ABSTRACTA que representa cualquier material del inventario
 * de la biblioteca. No se puede instanciar directamente: solo sus
 * subclases concretas (Libro, Revista, DVD) pueden existir como objetos.
 *
 * Pilares aplicados:
 * - ENCAPSULAMIENTO: atributos privados con getters/setters.
 * - ABSTRACCION: métodos abstractos que cada subclase debe implementar.
 * - HERENCIA: es la superclase de Libro, Revista y DVD.
 */
public abstract class Material implements Prestable {

    protected int id;
    protected String codigo;
    protected String titulo;
    protected int anioPublicacion;
    protected int cantidadTotal;
    protected int cantidadDisponible;

    public Material(int id, String codigo, String titulo, int anioPublicacion, int cantidadTotal) {
        this.id = id;
        this.codigo = codigo;
        this.titulo = titulo;
        this.anioPublicacion = anioPublicacion;
        this.cantidadTotal = cantidadTotal;
        this.cantidadDisponible = cantidadTotal;
    }

    // ---- Métodos abstractos: cada subclase decide su propia lógica (POLIMORFISMO) ----
    public abstract String obtenerTipo();

    public abstract String obtenerDetalleEspecifico();

    // ---- Implementación común de Prestable ----
    @Override
    public boolean prestar() {
        if (cantidadDisponible > 0) {
            cantidadDisponible--;
            return true;
        }
        return false;
    }

    @Override
    public void devolver() {
        if (cantidadDisponible < cantidadTotal) {
            cantidadDisponible++;
        }
    }

    @Override
    public boolean estaDisponible() {
        return cantidadDisponible > 0;
    }

    // ---- Encapsulamiento: getters y setters ----
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public int getAnioPublicacion() { return anioPublicacion; }
    public void setAnioPublicacion(int anioPublicacion) { this.anioPublicacion = anioPublicacion; }

    public int getCantidadTotal() { return cantidadTotal; }
    public void setCantidadTotal(int cantidadTotal) { this.cantidadTotal = cantidadTotal; }

    public int getCantidadDisponible() { return cantidadDisponible; }
    public void setCantidadDisponible(int cantidadDisponible) { this.cantidadDisponible = cantidadDisponible; }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%d) | Disponibles: %d/%d",
                obtenerTipo(), codigo, titulo, anioPublicacion, cantidadDisponible, cantidadTotal);
    }
}
