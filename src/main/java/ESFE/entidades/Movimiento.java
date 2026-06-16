package ESFE.entidades;

import java.time.LocalDate;

/**
 * Clase entidad que representa un movimiento financiero (ingreso o gasto).
 * Cada movimiento está asociado a un usuario y a una categoría.
 */
public class Movimiento {

    // Atributos privados (encapsulamiento)
    private int idMovimiento;
    private String tipoMovimiento;  // "Ingreso" o "Gasto"
    private String descripcion;
    private double monto;
    private LocalDate fecha;
    private int idCategoria;
    private int idUsuario;

    // Campo adicional para mostrar en la tabla (JOIN con Categorias)
    private String nombreCategoria;

    /**
     * Constructor vacío requerido para instanciación sin parámetros.
     */
    public Movimiento() {
    }

    /**
     * Constructor completo con todos los campos principales.
     *
     * @param idMovimiento   Identificador único del movimiento
     * @param tipoMovimiento Tipo: "Ingreso" o "Gasto"
     * @param descripcion    Descripción del movimiento
     * @param monto          Monto del movimiento
     * @param fecha          Fecha del movimiento
     * @param idCategoria    ID de la categoría asociada
     * @param idUsuario      ID del usuario propietario
     */
    public Movimiento(int idMovimiento, String tipoMovimiento, String descripcion,
                      double monto, LocalDate fecha, int idCategoria, int idUsuario) {
        this.idMovimiento = idMovimiento;
        this.tipoMovimiento = tipoMovimiento;
        this.descripcion = descripcion;
        this.monto = monto;
        this.fecha = fecha;
        this.idCategoria = idCategoria;
        this.idUsuario = idUsuario;
    }

    // ==================== Getters y Setters ====================

    public int getIdMovimiento() {
        return idMovimiento;
    }

    public void setIdMovimiento(int idMovimiento) {
        this.idMovimiento = idMovimiento;
    }

    public String getTipoMovimiento() {
        return tipoMovimiento;
    }

    public void setTipoMovimiento(String tipoMovimiento) {
        this.tipoMovimiento = tipoMovimiento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }

    /**
     * Representación en texto del movimiento.
     */
    @Override
    public String toString() {
        return "Movimiento{" +
                "idMovimiento=" + idMovimiento +
                ", tipo='" + tipoMovimiento + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", monto=" + monto +
                ", fecha=" + fecha +
                '}';
    }
}
