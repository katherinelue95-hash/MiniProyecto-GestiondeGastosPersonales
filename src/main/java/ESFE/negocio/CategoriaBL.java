package ESFE.negocio;

import ESFE.entidades.Categoria;
import ESFE.persistencia.CategoriaDAO;

import java.util.List;

/**
 * Clase de lógica de negocio para la entidad Categoria.
 * Aplica validaciones y reglas de negocio antes de operar con el DAO.
 */
public class CategoriaBL {

    // Instancia del DAO para acceso a datos
    private final CategoriaDAO categoriaDAO;

    /**
     * Constructor que inicializa el DAO.
     */
    public CategoriaBL() {
        this.categoriaDAO = new CategoriaDAO();
    }

    /**
     * Obtiene todas las categorías.
     *
     * @return Lista de categorías
     */
    public List<Categoria> listar() {
        return categoriaDAO.listar();
    }

    /**
     * Agrega una nueva categoría validando que el nombre no esté vacío.
     *
     * @param categoria Objeto Categoria a agregar
     * @return Mensaje de resultado de la operación
     */
    public String agregar(Categoria categoria) {
        // Validar que el nombre no sea nulo o vacío
        if (categoria.getNombre() == null || categoria.getNombre().trim().isEmpty()) {
            return "El nombre de la categoría es obligatorio.";
        }

        categoriaDAO.agregar(categoria);
        return "Categoría agregada exitosamente.";
    }

    /**
     * Modifica una categoría existente validando que el nombre no esté vacío.
     *
     * @param categoria Objeto Categoria con los datos actualizados
     * @return Mensaje de resultado de la operación
     */
    public String modificar(Categoria categoria) {
        // Validar que el nombre no sea nulo o vacío
        if (categoria.getNombre() == null || categoria.getNombre().trim().isEmpty()) {
            return "El nombre de la categoría es obligatorio.";
        }

        // Validar que se haya seleccionado una categoría
        if (categoria.getIdCategoria() <= 0) {
            return "Debe seleccionar una categoría para modificar.";
        }

        categoriaDAO.modificar(categoria);
        return "Categoría modificada exitosamente.";
    }

    /**
     * Elimina una categoría verificando que no tenga movimientos asociados.
     *
     * @param idCategoria ID de la categoría a eliminar
     * @return Mensaje de resultado de la operación
     */
    public String eliminar(int idCategoria) {
        // Validar que se haya seleccionado una categoría
        if (idCategoria <= 0) {
            return "Debe seleccionar una categoría para eliminar.";
        }

        // Verificar que no tenga movimientos asociados (regla de negocio)
        if (categoriaDAO.tieneMovimientos(idCategoria)) {
            return "No se puede eliminar la categoría porque tiene movimientos asociados.";
        }

        categoriaDAO.eliminar(idCategoria);
        return "Categoría eliminada exitosamente.";
    }
}
