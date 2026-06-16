package ESFE.persistencia;

import ESFE.entidades.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Clase DAO para la entidad Usuario.
 * Gestiona las operaciones de acceso a datos relacionadas con la autenticación.
 */
public class UsuarioDAO {

    /**
     * Autentica un usuario verificando sus credenciales en la base de datos.
     *
     * @param usuario Nombre de usuario ingresado
     * @param clave   Contraseña ingresada
     * @return Objeto Usuario si las credenciales son válidas, null si no lo son
     */
    public Usuario autenticar(String usuario, String clave) {
        // Consulta SQL para buscar al usuario con las credenciales proporcionadas
        String sql = "SELECT idUsuario, usuario, clave FROM Usuarios WHERE usuario = ? AND clave = ?";

        // Try-with-resources para cerrar automáticamente Connection, PreparedStatement y ResultSet
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Establecer los parámetros de la consulta
            ps.setString(1, usuario);
            ps.setString(2, clave);

            try (ResultSet rs = ps.executeQuery()) {
                // Si se encontró un registro, las credenciales son válidas
                if (rs.next()) {
                    Usuario u = new Usuario();
                    u.setIdUsuario(rs.getInt("idUsuario"));
                    u.setUsuario(rs.getString("usuario"));
                    u.setClave(rs.getString("clave"));
                    return u;
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al autenticar usuario: " + e.getMessage());
        }

        // Retorna null si las credenciales no coinciden
        return null;
    }
}
