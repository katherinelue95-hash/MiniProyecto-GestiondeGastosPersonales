package ESFE.entidades;

/**
 * Clase entidad que representa a un usuario del sistema.
 * Contiene las credenciales de autenticación.
 */
public class Usuario {

    // Atributos privados (encapsulamiento)
    private int idUsuario;
    private String usuario;
    private String clave;

    /**
     * Constructor vacío requerido para instanciación sin parámetros.
     */
    public Usuario() {
    }

    /**
     * Constructor completo con todos los campos.
     *
     * @param idUsuario Identificador único del usuario
     * @param usuario   Nombre de usuario para login
     * @param clave     Contraseña del usuario
     */
    public Usuario(int idUsuario, String usuario, String clave) {
        this.idUsuario = idUsuario;
        this.usuario = usuario;
        this.clave = clave;
    }

    // ==================== Getters y Setters ====================

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    /**
     * Representación en texto del usuario.
     */
    @Override
    public String toString() {
        return "Usuario{" +
                "idUsuario=" + idUsuario +
                ", usuario='" + usuario + '\'' +
                '}';
    }
}
