package com.biblioteca.modelo;

public class Docente extends Usuario {

    private String departamento;

    public Docente(int id, String codigo, String nombre, String email, String departamento) {
        super(id, codigo, nombre, email);
        this.departamento = departamento;
    }

    @Override
    public int obtenerLimitePrestamos() {
        return 6; // un docente puede tener máximo 6 préstamos activos
    }

    @Override
    public String obtenerRol() {
        return "DOCENTE";
    }

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
}
