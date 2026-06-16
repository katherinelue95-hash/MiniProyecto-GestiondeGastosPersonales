package ESFE.persistencia;

import ESFE.entidades.Movimiento;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase DAO para la entidad Movimiento.
 * Implementa operaciones CRUD, búsquedas y reportes financieros.
 */
public class MovimientoDAO {

    /**
     * Obtiene todos los movimientos de un usuario, incluyendo el nombre de la categoría.
     *
     * @param idUsuario ID del usuario logueado
     * @return Lista de movimientos con nombre de categoría
     */
    public List<Movimiento> listar(int idUsuario) {
        List<Movimiento> movimientos = new ArrayList<>();
        String sql = "SELECT m.idMovimiento, m.tipoMovimiento, m.descripcion, m.monto, "
                + "m.fecha, m.idCategoria, m.idUsuario, c.nombre AS nombreCategoria "
                + "FROM Movimientos m "
                + "INNER JOIN Categorias c ON m.idCategoria = c.idCategoria "
                + "WHERE m.idUsuario = ? "
                + "ORDER BY m.fecha DESC";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    movimientos.add(mapearMovimiento(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al listar movimientos: " + e.getMessage());
        }

        return movimientos;
    }

    /**
     * Agrega un nuevo movimiento a la base de datos.
     *
     * @param movimiento Objeto Movimiento con los datos a insertar
     */
    public void agregar(Movimiento movimiento) {
        String sql = "INSERT INTO Movimientos (tipoMovimiento, descripcion, monto, fecha, idCategoria, idUsuario) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, movimiento.getTipoMovimiento());
            ps.setString(2, movimiento.getDescripcion());
            ps.setDouble(3, movimiento.getMonto());
            ps.setDate(4, Date.valueOf(movimiento.getFecha()));
            ps.setInt(5, movimiento.getIdCategoria());
            ps.setInt(6, movimiento.getIdUsuario());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al agregar movimiento: " + e.getMessage());
        }
    }

    /**
     * Modifica un movimiento existente en la base de datos.
     *
     * @param movimiento Objeto Movimiento con los datos actualizados
     */
    public void modificar(Movimiento movimiento) {
        String sql = "UPDATE Movimientos SET tipoMovimiento = ?, descripcion = ?, monto = ?, "
                + "fecha = ?, idCategoria = ? WHERE idMovimiento = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, movimiento.getTipoMovimiento());
            ps.setString(2, movimiento.getDescripcion());
            ps.setDouble(3, movimiento.getMonto());
            ps.setDate(4, Date.valueOf(movimiento.getFecha()));
            ps.setInt(5, movimiento.getIdCategoria());
            ps.setInt(6, movimiento.getIdMovimiento());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al modificar movimiento: " + e.getMessage());
        }
    }

    /**
     * Elimina un movimiento de la base de datos por su ID.
     *
     * @param idMovimiento ID del movimiento a eliminar
     */
    public void eliminar(int idMovimiento) {
        String sql = "DELETE FROM Movimientos WHERE idMovimiento = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idMovimiento);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al eliminar movimiento: " + e.getMessage());
        }
    }

    // ==================== Métodos de Búsqueda ====================

    /**
     * Busca movimientos por descripción (búsqueda parcial).
     *
     * @param descripcion Texto a buscar en la descripción
     * @param idUsuario   ID del usuario logueado
     * @return Lista de movimientos que coinciden
     */
    public List<Movimiento> buscarPorDescripcion(String descripcion, int idUsuario) {
        List<Movimiento> movimientos = new ArrayList<>();
        String sql = "SELECT m.idMovimiento, m.tipoMovimiento, m.descripcion, m.monto, "
                + "m.fecha, m.idCategoria, m.idUsuario, c.nombre AS nombreCategoria "
                + "FROM Movimientos m "
                + "INNER JOIN Categorias c ON m.idCategoria = c.idCategoria "
                + "WHERE m.idUsuario = ? AND m.descripcion LIKE ? "
                + "ORDER BY m.fecha DESC";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);
            ps.setString(2, "%" + descripcion + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    movimientos.add(mapearMovimiento(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar por descripción: " + e.getMessage());
        }

        return movimientos;
    }

    /**
     * Busca movimientos por categoría.
     *
     * @param idCategoria ID de la categoría a filtrar
     * @param idUsuario   ID del usuario logueado
     * @return Lista de movimientos de esa categoría
     */
    public List<Movimiento> buscarPorCategoria(int idCategoria, int idUsuario) {
        List<Movimiento> movimientos = new ArrayList<>();
        String sql = "SELECT m.idMovimiento, m.tipoMovimiento, m.descripcion, m.monto, "
                + "m.fecha, m.idCategoria, m.idUsuario, c.nombre AS nombreCategoria "
                + "FROM Movimientos m "
                + "INNER JOIN Categorias c ON m.idCategoria = c.idCategoria "
                + "WHERE m.idUsuario = ? AND m.idCategoria = ? "
                + "ORDER BY m.fecha DESC";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);
            ps.setInt(2, idCategoria);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    movimientos.add(mapearMovimiento(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar por categoría: " + e.getMessage());
        }

        return movimientos;
    }

    /**
     * Busca movimientos por una fecha específica.
     *
     * @param fecha     Fecha a buscar
     * @param idUsuario ID del usuario logueado
     * @return Lista de movimientos en esa fecha
     */
    public List<Movimiento> buscarPorFecha(LocalDate fecha, int idUsuario) {
        List<Movimiento> movimientos = new ArrayList<>();
        String sql = "SELECT m.idMovimiento, m.tipoMovimiento, m.descripcion, m.monto, "
                + "m.fecha, m.idCategoria, m.idUsuario, c.nombre AS nombreCategoria "
                + "FROM Movimientos m "
                + "INNER JOIN Categorias c ON m.idCategoria = c.idCategoria "
                + "WHERE m.idUsuario = ? AND m.fecha = ? "
                + "ORDER BY m.fecha DESC";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);
            ps.setDate(2, Date.valueOf(fecha));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    movimientos.add(mapearMovimiento(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar por fecha: " + e.getMessage());
        }

        return movimientos;
    }

    /**
     * Busca movimientos dentro de un rango de fechas.
     *
     * @param fechaDesde Fecha inicial del rango
     * @param fechaHasta Fecha final del rango
     * @param idUsuario  ID del usuario logueado
     * @return Lista de movimientos en el rango
     */
    public List<Movimiento> buscarPorRangoFechas(LocalDate fechaDesde, LocalDate fechaHasta, int idUsuario) {
        List<Movimiento> movimientos = new ArrayList<>();
        String sql = "SELECT m.idMovimiento, m.tipoMovimiento, m.descripcion, m.monto, "
                + "m.fecha, m.idCategoria, m.idUsuario, c.nombre AS nombreCategoria "
                + "FROM Movimientos m "
                + "INNER JOIN Categorias c ON m.idCategoria = c.idCategoria "
                + "WHERE m.idUsuario = ? AND m.fecha BETWEEN ? AND ? "
                + "ORDER BY m.fecha DESC";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);
            ps.setDate(2, Date.valueOf(fechaDesde));
            ps.setDate(3, Date.valueOf(fechaHasta));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    movimientos.add(mapearMovimiento(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar por rango de fechas: " + e.getMessage());
        }

        return movimientos;
    }

    /**
     * Busca movimientos por monto exacto.
     *
     * @param monto     Monto a buscar
     * @param idUsuario ID del usuario logueado
     * @return Lista de movimientos con ese monto
     */
    public List<Movimiento> buscarPorMonto(double monto, int idUsuario) {
        List<Movimiento> movimientos = new ArrayList<>();
        String sql = "SELECT m.idMovimiento, m.tipoMovimiento, m.descripcion, m.monto, "
                + "m.fecha, m.idCategoria, m.idUsuario, c.nombre AS nombreCategoria "
                + "FROM Movimientos m "
                + "INNER JOIN Categorias c ON m.idCategoria = c.idCategoria "
                + "WHERE m.idUsuario = ? AND m.monto = ? "
                + "ORDER BY m.fecha DESC";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);
            ps.setDouble(2, monto);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    movimientos.add(mapearMovimiento(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar por monto: " + e.getMessage());
        }

        return movimientos;
    }

    // ==================== Métodos de Reportes ====================

    /**
     * Obtiene el total acumulado de movimientos filtrados por tipo (Ingreso/Gasto).
     *
     * @param idUsuario      ID del usuario logueado
     * @param tipoMovimiento 'Ingreso' o 'Gasto'
     * @return Suma total de los movimientos de ese tipo
     */
    public double obtenerTotalPorTipo(int idUsuario, String tipoMovimiento) {
        String sql = "SELECT ISNULL(SUM(monto), 0) AS total "
                + "FROM Movimientos "
                + "WHERE idUsuario = ? AND tipoMovimiento = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);
            ps.setString(2, tipoMovimiento);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("total");
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener total por tipo: " + e.getMessage());
        }

        return 0;
    }

    /**
     * Obtiene el total de todos los gastos del usuario.
     *
     * @param idUsuario ID del usuario logueado
     * @return Suma total de los gastos
     */
    public double obtenerTotalGastos(int idUsuario) {
        return obtenerTotalPorTipo(idUsuario, "Gasto");
    }

    /**
     * Obtiene el total gastado agrupado por categoría.
     *
     * @param idUsuario ID del usuario logueado
     * @return Lista de arreglos [nombreCategoria, totalMonto]
     */
    public List<Object[]> obtenerTotalPorCategoria(int idUsuario) {
        return obtenerTotalPorCategoria(idUsuario, "Gasto");
    }

    /**
     * Obtiene el total acumulado agrupado por categoría, filtrado por tipo de movimiento.
     *
     * @param idUsuario      ID del usuario logueado
     * @param tipoMovimiento 'Ingreso' o 'Gasto'
     * @return Lista de arreglos [nombreCategoria, totalMonto]
     */
    public List<Object[]> obtenerTotalPorCategoria(int idUsuario, String tipoMovimiento) {
        List<Object[]> resultados = new ArrayList<>();
        String sql = "SELECT c.nombre, SUM(m.monto) AS total "
                + "FROM Movimientos m "
                + "INNER JOIN Categorias c ON m.idCategoria = c.idCategoria "
                + "WHERE m.idUsuario = ? AND m.tipoMovimiento = ? "
                + "GROUP BY c.nombre "
                + "ORDER BY total DESC";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);
            ps.setString(2, tipoMovimiento);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Object[] fila = new Object[2];
                    fila[0] = rs.getString("nombre");
                    fila[1] = rs.getDouble("total");
                    resultados.add(fila);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener total por categoría y tipo: " + e.getMessage());
        }

        return resultados;
    }

    /**
     * Obtiene los gastos del mes actual del usuario.
     *
     * @param idUsuario ID del usuario logueado
     * @return Lista de movimientos del mes actual
     */
    public List<Movimiento> obtenerGastosMesActual(int idUsuario) {
        List<Movimiento> movimientos = new ArrayList<>();
        String sql = "SELECT m.idMovimiento, m.tipoMovimiento, m.descripcion, m.monto, "
                + "m.fecha, m.idCategoria, m.idUsuario, c.nombre AS nombreCategoria "
                + "FROM Movimientos m "
                + "INNER JOIN Categorias c ON m.idCategoria = c.idCategoria "
                + "WHERE m.idUsuario = ? AND m.tipoMovimiento = 'Gasto' "
                + "AND MONTH(m.fecha) = MONTH(GETDATE()) "
                + "AND YEAR(m.fecha) = YEAR(GETDATE()) "
                + "ORDER BY m.fecha DESC";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    movimientos.add(mapearMovimiento(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener gastos del mes actual: " + e.getMessage());
        }

        return movimientos;
    }

    // ==================== Método auxiliar ====================

    /**
     * Mapea un ResultSet a un objeto Movimiento.
     * Método reutilizable para evitar duplicación de código.
     *
     * @param rs ResultSet posicionado en la fila actual
     * @return Objeto Movimiento con los datos del ResultSet
     * @throws SQLException Si ocurre un error al leer los datos
     */
    private Movimiento mapearMovimiento(ResultSet rs) throws SQLException {
        Movimiento m = new Movimiento();
        m.setIdMovimiento(rs.getInt("idMovimiento"));
        m.setTipoMovimiento(rs.getString("tipoMovimiento"));
        m.setDescripcion(rs.getString("descripcion"));
        m.setMonto(rs.getDouble("monto"));
        m.setFecha(rs.getDate("fecha").toLocalDate());
        m.setIdCategoria(rs.getInt("idCategoria"));
        m.setIdUsuario(rs.getInt("idUsuario"));
        m.setNombreCategoria(rs.getString("nombreCategoria"));
        return m;
    }
}
