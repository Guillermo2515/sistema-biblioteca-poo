package com.biblioteca.modelo;

public abstract class Usuario {

    protected int id;
    protected String codigo;
    protected String nombre;
    protected String email;

    public Usuario(int id, String codigo, String nombre, String email) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.email = email;
    }

    // Cada tipo de usuario tiene reglas distintas (POLIMORFISMO)
    public abstract int obtenerLimitePrestamos();

    public abstract String obtenerRol();

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%s)", obtenerRol(), codigo, nombre, email);
    }
}
