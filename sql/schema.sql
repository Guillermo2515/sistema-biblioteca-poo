-- =========================================================
-- Sistema de Gestión de Biblioteca - Script de creación de BD
-- =========================================================

CREATE DATABASE IF NOT EXISTS biblioteca_db
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE biblioteca_db;

-- Tabla de materiales (libros, revistas, DVDs)
CREATE TABLE IF NOT EXISTS materiales (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(20) NOT NULL UNIQUE,
    titulo VARCHAR(150) NOT NULL,
    anio_publicacion INT NOT NULL,
    cantidad_total INT NOT NULL DEFAULT 1,
    cantidad_disponible INT NOT NULL DEFAULT 1,
    tipo ENUM('LIBRO', 'REVISTA', 'DVD') NOT NULL,
    detalle_json VARCHAR(255),
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabla de usuarios (estudiantes, docentes)
CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(20) NOT NULL UNIQUE,
    nombre VARCHAR(120) NOT NULL,
    email VARCHAR(120) NOT NULL,
    rol ENUM('ESTUDIANTE', 'DOCENTE') NOT NULL,
    detalle VARCHAR(120),
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabla de préstamos
CREATE TABLE IF NOT EXISTS prestamos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_material INT NOT NULL,
    id_usuario INT NOT NULL,
    titulo_material VARCHAR(150) NOT NULL,
    nombre_usuario VARCHAR(120) NOT NULL,
    fecha_prestamo DATE NOT NULL,
    fecha_devolucion_esperada DATE NOT NULL,
    fecha_devolucion_real DATE NULL,
    estado ENUM('ACTIVO', 'DEVUELTO', 'VENCIDO') NOT NULL DEFAULT 'ACTIVO',
    FOREIGN KEY (id_material) REFERENCES materiales(id),
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id)
);

-- =========================================================
-- Datos de ejemplo (opcional, para probar el sistema)
-- =========================================================

INSERT INTO materiales (codigo, titulo, anio_publicacion, cantidad_total, cantidad_disponible, tipo, detalle_json)
VALUES
('LIB-001', 'Cien Años de Soledad', 1967, 3, 3, 'LIBRO', 'Autor: G. García Márquez | ISBN: 9780307474728 | Género: Novela'),
('LIB-002', 'Clean Code', 2008, 2, 2, 'LIBRO', 'Autor: Robert C. Martin | ISBN: 9780132350884 | Género: Tecnología'),
('REV-001', 'National Geographic', 2024, 5, 5, 'REVISTA', 'Edición N°302 | Periodicidad: Mensual'),
('DVD-001', 'El Padrino', 1972, 2, 2, 'DVD', 'Director: F. F. Coppola | Duración: 175 min');

INSERT INTO usuarios (codigo, nombre, email, rol, detalle)
VALUES
('EST-001', 'Ana Torres', 'ana.torres@correo.com', 'ESTUDIANTE', 'Ingeniería de Sistemas'),
('DOC-001', 'Carlos Ruiz', 'carlos.ruiz@correo.com', 'DOCENTE', 'Departamento de Ciencias');
