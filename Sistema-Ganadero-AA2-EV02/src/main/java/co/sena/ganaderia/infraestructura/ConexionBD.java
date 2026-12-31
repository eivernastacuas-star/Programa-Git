package co.sena.ganaderia.infraestructura;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/** Centraliza la conexión SQLite y la creación inicial de la tabla. */
public final class ConexionBD {
    private static final String URL = "jdbc:sqlite:sistema_ganadero_web.db";
    private static boolean inicializada;

    private ConexionBD() { }

    public static Connection obtenerConexion() throws SQLException {
        // Carga explícita para que el controlador SQLite quede disponible al desplegar en Tomcat.
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el controlador JDBC de SQLite. Compruebe que sqlite-jdbc esté en WEB-INF/lib.", e);
        }
        Connection conexion = DriverManager.getConnection(URL);
        if (!inicializada) {
            synchronized (ConexionBD.class) {
                if (!inicializada) {
                    try (Statement sentencia = conexion.createStatement()) {
                        sentencia.executeUpdate("CREATE TABLE IF NOT EXISTS animales ("
                                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                                + "identificacion TEXT NOT NULL UNIQUE, raza TEXT NOT NULL,"
                                + "sexo TEXT NOT NULL, fecha_nacimiento TEXT NOT NULL)");
                    }
                    inicializada = true;
                }
            }
        }
        return conexion;
    }
}
