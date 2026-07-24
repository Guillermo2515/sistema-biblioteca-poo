package com.biblioteca.dao;

import java.util.List;

/**
 * Interfaz GENERICA para el patrón DAO (Data Access Object).
 * T representa cualquier entidad (Material, Usuario, Prestamo...).
 * Cada DAO concreto implementa estas operaciones según su tabla.
 */
public interface GenericDAO<T> {

    boolean insertar(T entidad);

    boolean actualizar(T entidad);

    boolean eliminar(int id);

    T buscarPorId(int id);

    List<T> listarTodos();
}
