package com.biblioteca.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * PATRON DE DISEÑO: SINGLETON
 * Garantiza que exista una única instancia de conexión reutilizable
 * en toda la aplicación, evitando abrir conexiones innecesarias.
 *
 * IMPORTANTE: Cambia HOST, PUERTO, BD, USUARIO y CLAVE según tu entorno.
 * - Para MySQL LOCAL (XAMPP/MySQL Workbench): host = "localhost"
 * - Para MySQL EN LA NUBE: usa el host que te da tu proveedor
 *   (ver instrucciones en el README del proyecto).
 */
public class ConexionBD {

    private static ConexionBD instancia;
    private Connection conexion;

    // ---- CONFIGURACION: EDITA ESTOS VALORES ----
    private static final String HOST = "localhost";      // o el host de tu BD en la nube
    private static final String PUERTO = "3306";
    private static final String BASE_DATOS = "biblioteca_db";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";               // tu contraseña de MySQL

    // useSSL=false y allowPublicKeyRetrieval=true ayudan en conexiones locales;
    // para la nube normalmente se recomienda useSSL=true (ver README)
    private static final String URL = "jdbc:mysql://" + HOST + ":" + PUERTO + "/" + BASE_DATOS
            + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    private ConexionBD() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.conexion = DriverManager.getConnection(URL, USUARIO, CLAVE);
            System.out.println("Conexión a la base de datos establecida correctamente.");
        } catch (ClassNotFoundException e) {
            System.err.println("No se encontró el driver de MySQL (mysql-connector-j). "
                    + "Verifica que el .jar esté agregado a las librerías del proyecto.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Error al conectar con la base de datos: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static ConexionBD getInstancia() {
        if (instancia == null) {
            instancia = new ConexionBD();
        }
        return instancia;
    }

    public Connection getConexion() {
        try {
            if (conexion == null || conexion.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conexion = DriverManager.getConnection(URL, USUARIO, CLAVE);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conexion;
    }

    public void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
