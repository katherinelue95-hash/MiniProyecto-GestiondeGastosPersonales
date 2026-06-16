package ESFE.entidades;

/**
 * Clase entidad que representa una categoría de movimiento financiero.
 * Ejemplo: Alimentación, Transporte, Servicios, etc.
 */
public class Categoria {

    // Atributos privados (encapsulamiento)
    private int idCategoria;
    private String nombre;

    /**
     * Constructor vacío requerido para instanciación sin parámetros.
     */
    public Categoria() {
    }

    /**
     * Constructor completo con todos los campos.
     *
     * @param idCategoria Identificador único de la categoría
     * @param nombre      Nombre descriptivo de la categoría
     */
    public Categoria(int idCategoria, String nombre) {
        this.idCategoria = idCategoria;
        this.nombre = nombre;
    }

    // ==================== Getters y Setters ====================

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Retorna el nombre de la categoría.
     * Esto permite que JComboBox muestre el nombre directamente.
     */
    @Override
    public String toString() {
        return nombre;
    }
}
