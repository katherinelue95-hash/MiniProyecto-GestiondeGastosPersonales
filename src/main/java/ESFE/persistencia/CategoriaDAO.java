package ESFE.persistencia;

import ESFE.entidades.Categoria;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase DAO para la entidad Categoria.
 * Implementa las operaciones CRUD para categorías.
 */
public class CategoriaDAO {

    /**
     * Obtiene todas las categorías de la base de datos.
     *
     * @return Lista de todas las categorías
     */
    public List<Categoria> listar() {
        List<Categoria> categorias = new ArrayList<>();
        String sql = "SELECT idCategoria, nombre FROM Categorias ORDER BY nombre";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Categoria c = new Categoria();
                c.setIdCategoria(rs.getInt("idCategoria"));
                c.setNombre(rs.getString("nombre"));
                categorias.add(c);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar categorías: " + e.getMessage());
        }

        return categorias;
    }

    /**
     * Agrega una nueva categoría a la base de datos.
     *
     * @param categoria Objeto Categoria con el nombre a insertar
     */
    public void agregar(Categoria categoria) {
        String sql = "INSERT INTO Categorias (nombre) VALUES (?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, categoria.getNombre());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al agregar categoría: " + e.getMessage());
        }
    }

    /**
     * Modifica una categoría existente en la base de datos.
     *
     * @param categoria Objeto Categoria con el ID y el nuevo nombre
     */
    public void modificar(Categoria categoria) {
        String sql = "UPDATE Categorias SET nombre = ? WHERE idCategoria = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, categoria.getNombre());
            ps.setInt(2, categoria.getIdCategoria());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al modificar categoría: " + e.getMessage());
        }
    }

    /**
     * Elimina una categoría de la base de datos por su ID.
     *
     * @param idCategoria ID de la categoría a eliminar
     */
    public void eliminar(int idCategoria) {
        String sql = "DELETE FROM Categorias WHERE idCategoria = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idCategoria);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al eliminar categoría: " + e.getMessage());
        }
    }

    /**
     * Verifica si una categoría tiene movimientos asociados.
     * Se usa antes de eliminar para proteger la integridad referencial.
     *
     * @param idCategoria ID de la categoría a verificar
     * @return true si tiene movimientos asociados, false si no
     */
    public boolean tieneMovimientos(int idCategoria) {
        String sql = "SELECT COUNT(*) AS total FROM Movimientos WHERE idCategoria = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idCategoria);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total") > 0;
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al verificar movimientos de categoría: " + e.getMessage());
        }

        return false;
    }
}
