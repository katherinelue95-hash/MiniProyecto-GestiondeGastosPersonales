package ESFE.negocio;

import ESFE.entidades.Usuario;
import ESFE.persistencia.UsuarioDAO;

/**
 * Clase de lógica de negocio para la entidad Usuario.
 * Gestiona las reglas de negocio relacionadas con la autenticación.
 */
public class UsuarioBL {

    // Instancia del DAO para acceso a datos
    private final UsuarioDAO usuarioDAO;

    /**
     * Constructor que inicializa el DAO.
     */
    public UsuarioBL() {
        this.usuarioDAO = new UsuarioDAO();
    }

    /**
     * Autentica un usuario validando sus credenciales.
     *
     * @param usuario Nombre de usuario
     * @param clave   Contraseña
     * @return Objeto Usuario si las credenciales son válidas, null si no lo son
     */
    public Usuario autenticar(String usuario, String clave) {
        // Validar que los campos no estén vacíos
        if (usuario == null || usuario.trim().isEmpty()) {
            return null;
        }
        if (clave == null || clave.trim().isEmpty()) {
            return null;
        }

        // Delegar la autenticación al DAO
        return usuarioDAO.autenticar(usuario.trim(), clave);
    }
}
