package com.siga.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase responsable de gestionar la conexión con la base de datos MySQL.
 * Implementa el patrón Singleton para garantizar una única instancia de conexión.
 *
 * @author Elías Farak - Grupo 5
 * @version 1.0
 * @since 2026
 */
public class ConexionDB {

    // Parámetros de conexión a la base de datos
    private static final String URL_CONEXION = "jdbc:mysql://localhost:3306/siga";
    private static final String USUARIO_DB = "siga_user";
    private static final String CONTRASENA_DB = "1234";
    
    private static Connection conexionActiva = null;

    /**
     * Constructor privado para evitar instanciación directa.
     */
    private ConexionDB() {}

    /**
     * Retorna la conexión activa con la base de datos.
     * Si no existe una conexión abierta, la crea.
     *
     * @return Connection objeto de conexión JDBC
     * @throws SQLException si ocurre un error al conectar
     */
    public static Connection obtenerConexion() throws SQLException {
    if (conexionActiva == null || conexionActiva.isClosed()) {
        conexionActiva = DriverManager.getConnection(
            URL_CONEXION, USUARIO_DB, CONTRASENA_DB
        );
        System.out.println("[SIGA] Conexión establecida con la base de datos.");
    }
    return conexionActiva;
}

    /**
     * Cierra la conexión activa con la base de datos.
     */
    public static void cerrarConexion() {
        try {
            if (conexionActiva != null && !conexionActiva.isClosed()) {
                conexionActiva.close();
                System.out.println("[SIGA] Conexión cerrada correctamente.");
            }
        } catch (SQLException e) {
            System.err.println("[SIGA] Error al cerrar la conexión: " + e.getMessage());
        }
    }
}
