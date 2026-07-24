package com.example.demo.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase de configuración para la conexión a la base de datos MySQL.
 * Provee un método estático para obtener una conexión (Connection) usando el patrón Singleton o factoría,
 * aislando los detalles de URL, usuario y contraseña del resto del código.
 */
public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/pawtok";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}