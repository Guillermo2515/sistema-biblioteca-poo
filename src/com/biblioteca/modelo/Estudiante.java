package com.biblioteca.modelo;

public class Estudiante extends Usuario {

    private String carrera;

    public Estudiante(int id, String codigo, String nombre, String email, String carrera) {
        super(id, codigo, nombre, email);
        this.carrera = carrera;
    }

    @Override
    public int obtenerLimitePrestamos() {
        return 3; // un estudiante puede tener máximo 3 préstamos activos
    }

    @Override
    public String obtenerRol() {
        return "ESTUDIANTE";
    }

    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }
}
