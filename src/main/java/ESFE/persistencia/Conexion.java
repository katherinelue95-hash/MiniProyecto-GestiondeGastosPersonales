package ESFE.persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase utilitaria para gestionar la conexión a la base de datos SQL Server.
 * Centraliza la configuración de conexión JDBC.
 */
public class Conexion {

    // Parámetros de conexión a SQL Server
    private static final String URL = "jdbc:sqlserver://localhost:1433;"
            + "databaseName=GestionFinanzasDB;"
            + "encrypt=false;"
            + "trustServerCertificate=true";
    private static final String USUARIO = "sa";
    private static final String CLAVE = "admin123"; // Cambiar según tu configuración

    /**
     * Obtiene una nueva conexión a la base de datos.
     *
     * @return Objeto Connection activo
     * @throws SQLException Si ocurre un error al conectar
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Cargar el driver de SQL Server
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el driver de SQL Server. "
                    + "Verifique que la dependencia mssql-jdbc esté en el pom.xml.", e);
        }

        Connection conexion = DriverManager.getConnection(URL, USUARIO, CLAVE);
        return conexion;
    }

    /**
     * Prueba la conexión a la base de datos.
     * Útil para verificar la configuración.
     */
    public static void probarConexion() {
        try (Connection conn = getConnection()) {
            if (conn != null && !conn.isClosed()) {
                System.out.println("✓ Conexión exitosa a GestionFinanzasDB");
            }
        } catch (SQLException e) {
            System.err.println("✗ Error al conectar: " + e.getMessage());
        }
    }
}
