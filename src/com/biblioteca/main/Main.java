package com.biblioteca.main;

import com.biblioteca.factory.MaterialFactory;
import com.biblioteca.modelo.*;
import com.biblioteca.servicio.BibliotecaService;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final BibliotecaService servicio = new BibliotecaService();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Elige una opción: ");
            switch (opcion) {
                case 1 -> registrarMaterial();
                case 2 -> registrarUsuario();
                case 3 -> listarMateriales();
                case 4 -> listarUsuarios();
                case 5 -> registrarPrestamo();
                case 6 -> registrarDevolucion();
                case 7 -> verReportes();
                case 0 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n===== SISTEMA DE GESTIÓN DE BIBLIOTECA =====");
        System.out.println("1. Registrar material (libro/revista/DVD)");
        System.out.println("2. Registrar usuario (estudiante/docente)");
        System.out.println("3. Listar materiales");
        System.out.println("4. Listar usuarios");
        System.out.println("5. Registrar préstamo");
        System.out.println("6. Registrar devolución");
        System.out.println("7. Ver reportes (streams/lambdas)");
        System.out.println("0. Salir");
    }

    private static void registrarMaterial() {
        System.out.println("Tipo: 1) Libro  2) Revista  3) DVD");
        int tipo = leerEntero("Opción: ");
        System.out.print("Código: "); String codigo = sc.nextLine();
        System.out.print("Título: "); String titulo = sc.nextLine();
        int anio = leerEntero("Año de publicación: ");
        int cantidad = leerEntero("Cantidad de ejemplares: ");

        Material material;
        switch (tipo) {
            case 1 -> {
                System.out.print("Autor: "); String autor = sc.nextLine();
                System.out.print("ISBN: "); String isbn = sc.nextLine();
                System.out.print("Género: "); String genero = sc.nextLine();
                material = MaterialFactory.crearLibro(0, codigo, titulo, anio, cantidad, autor, isbn, genero);
            }
            case 2 -> {
                int edicion = leerEntero("Número de edición: ");
                System.out.print("Periodicidad: "); String periodicidad = sc.nextLine();
                material = MaterialFactory.crearRevista(0, codigo, titulo, anio, cantidad, edicion, periodicidad);
            }
            case 3 -> {
                int duracion = leerEntero("Duración (min): ");
                System.out.print("Director: "); String director = sc.nextLine();
                material = MaterialFactory.crearDVD(0, codigo, titulo, anio, cantidad, duracion, director);
            }
            default -> {
                System.out.println("Tipo inválido.");
                return;
            }
        }
        boolean ok = servicio.getMaterialDAO().insertar(material);
        System.out.println(ok ? "Material registrado correctamente." : "Error al registrar el material.");
    }

    private static void registrarUsuario() {
        System.out.println("Tipo: 1) Estudiante  2) Docente");
        int tipo = leerEntero("Opción: ");
        System.out.print("Código: "); String codigo = sc.nextLine();
        System.out.print("Nombre: "); String nombre = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();

        Usuario usuario;
        if (tipo == 1) {
            System.out.print("Carrera: "); String carrera = sc.nextLine();
            usuario = new Estudiante(0, codigo, nombre, email, carrera);
        } else {
            System.out.print("Departamento: "); String depto = sc.nextLine();
            usuario = new Docente(0, codigo, nombre, email, depto);
        }
        boolean ok = servicio.getUsuarioDAO().insertar(usuario);
        System.out.println(ok ? "Usuario registrado correctamente." : "Error al registrar el usuario.");
    }

    private static void listarMateriales() {
        List<Material> materiales = servicio.getMaterialDAO().listarTodos();
        materiales.forEach(m -> System.out.println(m + " | " + m.obtenerDetalleEspecifico()));
    }

    private static void listarUsuarios() {
        servicio.getUsuarioDAO().listarTodos().forEach(System.out::println);
    }

    private static void registrarPrestamo() {
        int idMaterial = leerEntero("ID del material: ");
        int idUsuario = leerEntero("ID del usuario: ");
        System.out.println(servicio.registrarPrestamo(idMaterial, idUsuario));
    }

    private static void registrarDevolucion() {
        int idPrestamo = leerEntero("ID del préstamo: ");
        System.out.println(servicio.registrarDevolucion(idPrestamo));
    }

    private static void verReportes() {
        System.out.println("\n-- Préstamos vencidos --");
        servicio.obtenerPrestamosVencidos().forEach(System.out::println);

        System.out.println("\n-- Materiales agrupados por tipo --");
        Map<String, List<Material>> agrupado = servicio.agruparMaterialesPorTipo();
        agrupado.forEach((tipo, lista) -> System.out.println(tipo + ": " + lista.size() + " materiales"));

        System.out.println("\n-- Disponibles por tipo --");
        servicio.contarDisponiblesPorTipo().forEach((tipo, cant) ->
                System.out.println(tipo + ": " + cant + " disponibles"));

        System.out.println("\n-- 5 materiales más antiguos --");
        servicio.materialesMasAntiguos(5).forEach(System.out::println);
    }

    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextInt()) {
            System.out.print("Ingresa un número válido: ");
            sc.next();
        }
        int valor = sc.nextInt();
        sc.nextLine(); // limpiar buffer
        return valor;
    }
}
