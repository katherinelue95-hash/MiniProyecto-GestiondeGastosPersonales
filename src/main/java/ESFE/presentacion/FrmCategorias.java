package ESFE.presentacion;

import ESFE.entidades.Categoria;
import ESFE.negocio.CategoriaBL;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Formulario de gestión de categorías.
 * Permite agregar, modificar, eliminar y consultar categorías.
 */
public class FrmCategorias extends JDialog {

    // Componentes del formulario
    private JTextField txtNombre;
    private JTable tblCategorias;
    private DefaultTableModel modeloTabla;
    private JButton btnGuardar;
    private JButton btnModificar;
    private JButton btnEliminar;
    private JButton btnLimpiar;

    // Lógica de negocio
    private final CategoriaBL categoriaBL;

    // ID de la categoría seleccionada
    private int idCategoriaSeleccionada = -1;

    /**
     * Constructor que crea el formulario como diálogo modal.
     *
     * @param parent Ventana padre (FrmPrincipal)
     */
    public FrmCategorias(JFrame parent) {
        super(parent, "Gestión de Categorías", true);
        this.categoriaBL = new CategoriaBL();
        inicializarComponentes();
        configurarEventos();
        cargarCategorias();
    }

    /**
     * Configura e inicializa todos los componentes visuales.
     */
    private void inicializarComponentes() {
        setSize(550, 500);
        setLocationRelativeTo(getParent());
        setResizable(false);

        // Panel principal
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(new EmptyBorder(15, 15, 15, 15));
        panelPrincipal.setBackground(new Color(236, 240, 241));

        // ==================== Panel Superior (Formulario) ====================
        JPanel panelFormulario = new JPanel(new BorderLayout(10, 0));
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(new Color(189, 195, 199)),
                        " Datos de la Categoría ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Segoe UI", Font.BOLD, 12),
                        new Color(44, 62, 80)
                ),
                new EmptyBorder(15, 15, 15, 15)
        ));

        // Panel de campo
        JPanel panelCampo = new JPanel(new BorderLayout(10, 0));
        panelCampo.setBackground(Color.WHITE);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblNombre.setForeground(new Color(44, 62, 80));
        lblNombre.setPreferredSize(new Dimension(70, 30));

        txtNombre = new JTextField();
        txtNombre.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtNombre.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        panelCampo.add(lblNombre, BorderLayout.WEST);
        panelCampo.add(txtNombre, BorderLayout.CENTER);

        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        panelBotones.setBackground(Color.WHITE);
        panelBotones.setBorder(new EmptyBorder(10, 0, 0, 0));

        btnGuardar = crearBoton("Guardar", new Color(46, 204, 113));
        btnModificar = crearBoton("Modificar", new Color(52, 152, 219));
        btnEliminar = crearBoton("Eliminar", new Color(231, 76, 60));
        btnLimpiar = crearBoton("Limpiar", new Color(149, 165, 166));

        panelBotones.add(btnGuardar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);

        panelFormulario.add(panelCampo, BorderLayout.CENTER);
        panelFormulario.add(panelBotones, BorderLayout.SOUTH);

        // ==================== Panel Inferior (Tabla) ====================
        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBackground(Color.WHITE);
        panelTabla.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(new Color(189, 195, 199)),
                        " Lista de Categorías ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Segoe UI", Font.BOLD, 12),
                        new Color(44, 62, 80)
                ),
                new EmptyBorder(10, 10, 10, 10)
        ));

        // Crear tabla
        String[] columnas = {"ID", "Nombre"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // No permitir edición directa en la tabla
            }
        };

        tblCategorias = new JTable(modeloTabla);
        tblCategorias.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tblCategorias.setRowHeight(28);
        tblCategorias.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblCategorias.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tblCategorias.getTableHeader().setBackground(new Color(41, 128, 185));
        tblCategorias.getTableHeader().setForeground(Color.WHITE);
        tblCategorias.setSelectionBackground(new Color(174, 214, 241));
        tblCategorias.setGridColor(new Color(220, 220, 220));

        // Configurar ancho de columnas
        tblCategorias.getColumnModel().getColumn(0).setPreferredWidth(60);
        tblCategorias.getColumnModel().getColumn(0).setMaxWidth(80);
        tblCategorias.getColumnModel().getColumn(1).setPreferredWidth(400);

        JScrollPane scrollPane = new JScrollPane(tblCategorias);
        panelTabla.add(scrollPane, BorderLayout.CENTER);

        // Agregar paneles al panel principal
        panelPrincipal.add(panelFormulario, BorderLayout.NORTH);
        panelPrincipal.add(panelTabla, BorderLayout.CENTER);

        setContentPane(panelPrincipal);
    }

    /**
     * Crea un botón estilizado con el color especificado.
     */
    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        boton.setForeground(Color.WHITE);
        boton.setBackground(color);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setPreferredSize(new Dimension(110, 35));

        // Efecto hover
        Color colorOriginal = color;
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                boton.setBackground(colorOriginal.brighter());
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                boton.setBackground(colorOriginal);
            }
        });

        return boton;
    }

    /**
     * Configura los eventos de los botones y la tabla.
     */
    private void configurarEventos() {
        // Evento Guardar
        btnGuardar.addActionListener(e -> guardarCategoria());

        // Evento Modificar
        btnModificar.addActionListener(e -> modificarCategoria());

        // Evento Eliminar
        btnEliminar.addActionListener(e -> eliminarCategoria());

        // Evento Limpiar
        btnLimpiar.addActionListener(e -> limpiarCampos());

        // Evento de selección en la tabla
        tblCategorias.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int filaSeleccionada = tblCategorias.getSelectedRow();
                if (filaSeleccionada >= 0) {
                    idCategoriaSeleccionada = (int) modeloTabla.getValueAt(filaSeleccionada, 0);
                    txtNombre.setText((String) modeloTabla.getValueAt(filaSeleccionada, 1));
                }
            }
        });
    }

    /**
     * Carga todas las categorías en la tabla.
     */
    private void cargarCategorias() {
        // Limpiar tabla
        modeloTabla.setRowCount(0);

        // Obtener categorías desde la base de datos
        List<Categoria> categorias = categoriaBL.listar();

        // Agregar cada categoría como fila en la tabla
        for (Categoria c : categorias) {
            modeloTabla.addRow(new Object[]{c.getIdCategoria(), c.getNombre()});
        }
    }

    /**
     * Guarda una nueva categoría.
     */
    private void guardarCategoria() {
        Categoria categoria = new Categoria();
        categoria.setNombre(txtNombre.getText().trim());

        String resultado = categoriaBL.agregar(categoria);

        if (resultado.contains("exitosamente")) {
            JOptionPane.showMessageDialog(this, resultado,
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
            cargarCategorias();
        } else {
            JOptionPane.showMessageDialog(this, resultado,
                    "Error de Validación", JOptionPane.WARNING_MESSAGE);
        }
    }

    /**
     * Modifica la categoría seleccionada.
     */
    private void modificarCategoria() {
        if (idCategoriaSeleccionada <= 0) {
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar una categoría de la tabla para modificar.",
                    "Selección Requerida", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Categoria categoria = new Categoria();
        categoria.setIdCategoria(idCategoriaSeleccionada);
        categoria.setNombre(txtNombre.getText().trim());

        String resultado = categoriaBL.modificar(categoria);

        if (resultado.contains("exitosamente")) {
            JOptionPane.showMessageDialog(this, resultado,
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
            cargarCategorias();
        } else {
            JOptionPane.showMessageDialog(this, resultado,
                    "Error de Validación", JOptionPane.WARNING_MESSAGE);
        }
    }

    /**
     * Elimina la categoría seleccionada.
     */
    private void eliminarCategoria() {
        if (idCategoriaSeleccionada <= 0) {
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar una categoría de la tabla para eliminar.",
                    "Selección Requerida", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Confirmar eliminación
        int opcion = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de que desea eliminar esta categoría?",
                "Confirmar Eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (opcion == JOptionPane.YES_OPTION) {
            String resultado = categoriaBL.eliminar(idCategoriaSeleccionada);

            if (resultado.contains("exitosamente")) {
                JOptionPane.showMessageDialog(this, resultado,
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                cargarCategorias();
            } else {
                JOptionPane.showMessageDialog(this, resultado,
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Limpia los campos del formulario y deselecciona la tabla.
     */
    private void limpiarCampos() {
        txtNombre.setText("");
        idCategoriaSeleccionada = -1;
        tblCategorias.clearSelection();
        txtNombre.requestFocus();
    }
}
