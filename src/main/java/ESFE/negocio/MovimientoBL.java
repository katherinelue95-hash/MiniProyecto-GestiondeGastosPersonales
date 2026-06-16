package ESFE.negocio;

import ESFE.entidades.Movimiento;
import ESFE.persistencia.MovimientoDAO;

import java.time.LocalDate;
import java.util.List;

/**
 * Clase de lógica de negocio para la entidad Movimiento.
 * Aplica todas las reglas de negocio antes de operar con el DAO.
 */
public class MovimientoBL {

    // Instancia del DAO para acceso a datos
    private final MovimientoDAO movimientoDAO;

    /**
     * Constructor que inicializa el DAO.
     */
    public MovimientoBL() {
        this.movimientoDAO = new MovimientoDAO();
    }

    /**
     * Obtiene todos los movimientos de un usuario.
     *
     * @param idUsuario ID del usuario logueado
     * @return Lista de movimientos
     */
    public List<Movimiento> listar(int idUsuario) {
        return movimientoDAO.listar(idUsuario);
    }

    /**
     * Agrega un nuevo movimiento validando todas las reglas de negocio.
     *
     * @param movimiento Objeto Movimiento a agregar
     * @return Mensaje de resultado (null si todo es válido, o mensaje de error)
     */
    public String agregar(Movimiento movimiento) {
        // Validar las reglas de negocio
        String validacion = validarMovimiento(movimiento);
        if (validacion != null) {
            return validacion;
        }

        movimientoDAO.agregar(movimiento);
        return "Movimiento registrado exitosamente.";
    }

    /**
     * Modifica un movimiento existente validando todas las reglas de negocio.
     *
     * @param movimiento Objeto Movimiento con los datos actualizados
     * @return Mensaje de resultado
     */
    public String modificar(Movimiento movimiento) {
        // Validar que se haya seleccionado un movimiento
        if (movimiento.getIdMovimiento() <= 0) {
            return "Debe seleccionar un movimiento para modificar.";
        }

        // Validar las reglas de negocio
        String validacion = validarMovimiento(movimiento);
        if (validacion != null) {
            return validacion;
        }

        movimientoDAO.modificar(movimiento);
        return "Movimiento modificado exitosamente.";
    }

    /**
     * Elimina un movimiento por su ID.
     *
     * @param idMovimiento ID del movimiento a eliminar
     * @return Mensaje de resultado
     */
    public String eliminar(int idMovimiento) {
        if (idMovimiento <= 0) {
            return "Debe seleccionar un movimiento para eliminar.";
        }

        movimientoDAO.eliminar(idMovimiento);
        return "Movimiento eliminado exitosamente.";
    }

    // ==================== Métodos de Búsqueda ====================

    /**
     * Busca movimientos por descripción.
     */
    public List<Movimiento> buscarPorDescripcion(String descripcion, int idUsuario) {
        return movimientoDAO.buscarPorDescripcion(descripcion, idUsuario);
    }

    /**
     * Busca movimientos por categoría.
     */
    public List<Movimiento> buscarPorCategoria(int idCategoria, int idUsuario) {
        return movimientoDAO.buscarPorCategoria(idCategoria, idUsuario);
    }

    /**
     * Busca movimientos por fecha.
     */
    public List<Movimiento> buscarPorFecha(LocalDate fecha, int idUsuario) {
        return movimientoDAO.buscarPorFecha(fecha, idUsuario);
    }

    /**
     * Busca movimientos por rango de fechas.
     */
    public List<Movimiento> buscarPorRangoFechas(LocalDate fechaDesde, LocalDate fechaHasta, int idUsuario) {
        return movimientoDAO.buscarPorRangoFechas(fechaDesde, fechaHasta, idUsuario);
    }

    /**
     * Busca movimientos por monto.
     */
    public List<Movimiento> buscarPorMonto(double monto, int idUsuario) {
        return movimientoDAO.buscarPorMonto(monto, idUsuario);
    }

    // ==================== Métodos de Reportes ====================

    /**
     * Obtiene el total de gastos del usuario.
     */
    public double obtenerTotalGastos(int idUsuario) {
        return movimientoDAO.obtenerTotalGastos(idUsuario);
    }

    /**
     * Obtiene el total acumulado por tipo de movimiento (Ingreso/Gasto).
     */
    public double obtenerTotalPorTipo(int idUsuario, String tipoMovimiento) {
        return movimientoDAO.obtenerTotalPorTipo(idUsuario, tipoMovimiento);
    }

    /**
     * Obtiene el total gastado por categoría.
     */
    public List<Object[]> obtenerTotalPorCategoria(int idUsuario) {
        return movimientoDAO.obtenerTotalPorCategoria(idUsuario);
    }

    /**
     * Obtiene el total acumulado agrupado por categoría, filtrado por tipo.
     */
    public List<Object[]> obtenerTotalPorCategoria(int idUsuario, String tipoMovimiento) {
        return movimientoDAO.obtenerTotalPorCategoria(idUsuario, tipoMovimiento);
    }

    /**
     * Obtiene los gastos del mes actual.
     */
    public List<Movimiento> obtenerGastosMesActual(int idUsuario) {
        return movimientoDAO.obtenerGastosMesActual(idUsuario);
    }

    // ==================== Validación de Reglas de Negocio ====================

    /**
     * Valida todas las reglas de negocio para un movimiento.
     *
     * @param movimiento Objeto Movimiento a validar
     * @return null si todo es válido, o un mensaje de error
     */
    private String validarMovimiento(Movimiento movimiento) {
        // Regla: La descripción es obligatoria
        if (movimiento.getDescripcion() == null || movimiento.getDescripcion().trim().isEmpty()) {
            return "La descripción del movimiento es obligatoria.";
        }

        // Regla: No permitir montos negativos
        if (movimiento.getMonto() < 0) {
            return "El monto no puede ser negativo.";
        }

        // Regla: No permitir montos iguales a cero
        if (movimiento.getMonto() == 0) {
            return "El monto no puede ser cero.";
        }

        // Regla: No permitir fechas futuras
        if (movimiento.getFecha() != null && movimiento.getFecha().isAfter(LocalDate.now())) {
            return "La fecha no puede ser una fecha futura.";
        }

        // Regla: La fecha es obligatoria
        if (movimiento.getFecha() == null) {
            return "La fecha del movimiento es obligatoria.";
        }

        // Regla: La categoría es obligatoria
        if (movimiento.getIdCategoria() <= 0) {
            return "Debe seleccionar una categoría.";
        }

        // Regla: El tipo de movimiento es obligatorio
        if (movimiento.getTipoMovimiento() == null || movimiento.getTipoMovimiento().trim().isEmpty()) {
            return "Debe seleccionar el tipo de movimiento (Ingreso o Gasto).";
        }

        // Regla: Todo movimiento debe pertenecer a un usuario registrado
        if (movimiento.getIdUsuario() <= 0) {
            return "El movimiento debe estar asociado a un usuario válido.";
        }

        // Todas las validaciones pasaron
        return null;
    }
}
