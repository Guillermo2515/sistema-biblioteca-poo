package com.biblioteca.interfaces;

import java.util.List;

/**
 * Interfaz GENERICA. El tipo T se define en tiempo de uso
 * (Material, Usuario, Prestamo, etc). Esto evita duplicar
 * código de búsqueda para cada entidad del sistema.
 */
public interface Buscable<T> {

    T buscarPorId(int id);

    List<T> listarTodos();

    List<T> buscarPorCoincidencia(String texto);
}
