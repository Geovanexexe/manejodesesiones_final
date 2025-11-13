/*
 * Estudiante: Geovany
 * Clase: Conexion
 * Descripción: Clase de utilidad para gestionar la conexión a la base de datos usando JDBC.
 */

package org.geovany.webapp.manejosesion.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static String url = "jdbc:postgresql://localhost:5432/manejosessiones";
    private static String userName = "postgres";
    private static String password = "1234";

    static {
        try {
            Class.forName("org.postgresql.Driver");
            System.out.println("✔ Driver PostgreSQL cargado correctamente");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ No se encontró el driver de PostgreSQL");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, userName, password);
    }
}
