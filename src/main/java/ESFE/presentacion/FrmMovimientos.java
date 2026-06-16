package ESFE.presentacion;

import ESFE.entidades.Categoria;
import ESFE.entidades.Movimiento;
import ESFE.entidades.Usuario;
import ESFE.negocio.CategoriaBL;
import ESFE.negocio.MovimientoBL;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * Formulario de gestión de movimientos financieros.
 * Permite registrar, modificar, eliminar, buscar ingresos y gastos.
 */
public class FrmMovimientos extends JDialog {

    // Componentes del formulario
    private JComboBox<String> cboTipoMovimiento;
    private JTextField txtDescripcion;
    private JComboBox<Categoria> cboCategoria;
    private JTextField txtMonto;
    private JSpinner spnFecha;
    private JTable tblMovimientos;
    private DefaultTableModel modeloTabla;

    // Botones CRUD
    private JButton btnGuardar;
    private JButton btnModificar;
    private JButton btnEliminar;
    private JButton btnLimpiar;

    // Componentes de búsqueda
    private JComboBox<String> cboCriterioBusqueda;
    private JTextField txtBusqueda;
    private JTextField txtBusquedaFechaHasta;
    private JButton btnBuscar;
    private JButton btnMostrarTodos;
    private JLabel lblBusquedaHasta;

    // Lógica de negocio
    private final MovimientoBL movimientoBL;
    private final CategoriaBL categoriaBL;

    // Datos del usuario logueado
    private final Usuario usuarioLogueado;

    // ID del movimiento seleccionado
    private int idMovimientoSeleccionado = -1;

    // Formato de fecha
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    /**
     * Constructor que crea el formulario como diálogo modal.
     *
     * @param parent  Ventana padre (FrmPrincipal)
     * @param usuario Usuario logueado
     */
    public FrmMovimientos(JFrame parent, Usuario usuario) {
        super(parent, "Gestión de Movimientos", true);
        this.usuarioLogueado = usuario;
        this.movimientoBL = new MovimientoBL();
        this.categoriaBL = new CategoriaBL();
        inicializarComponentes();
        configurarEventos();
        cargarCategorias();
        cargarMovimientos();
    }

    /**
     * Configura e inicializa todos los componentes visuales.
     */
    private void inicializarComponentes() {
        setSize(900, 680);
        setLocationRelativeTo(getParent());
        setMinimumSize(new Dimension(850, 650));

        // Panel principal
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(new EmptyBorder(12, 12, 12, 12));
        panelPrincipal.setBackground(new Color(236, 240, 241));

        // ==================== Panel Superior (Formulario) ====================
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(new Color(189, 195, 199)),
                        " Datos del Movimiento ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Segoe UI", Font.BOLD, 12),
                        new Color(44, 62, 80)
                ),
                new EmptyBorder(10, 15, 10, 15)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Fila 1: Tipo de Movimiento y Categoría
        gbc.gridx = 0; gbc.gridy = 0;
        panelFormulario.add(crearEtiqueta("Tipo:"), gbc);

        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1;
        cboTipoMovimiento = new JComboBox<>(new String[]{"Ingreso", "Gasto"});
        cboTipoMovimiento.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cboTipoMovimiento.setPreferredSize(new Dimension(200, 30));
        panelFormulario.add(cboTipoMovimiento, gbc);

        gbc.gridx = 2; gbc.gridy = 0; gbc.weightx = 0;
        panelFormulario.add(crearEtiqueta("Categoría:"), gbc);

        gbc.gridx = 3; gbc.gridy = 0; gbc.weightx = 1;
        cboCategoria = new JComboBox<>();
        cboCategoria.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cboCategoria.setPreferredSize(new Dimension(200, 30));
        panelFormulario.add(cboCategoria, gbc);

        // Fila 2: Descripción
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panelFormulario.add(crearEtiqueta("Descripción:"), gbc);

        gbc.gridx = 1; gbc.gridy = 1; gbc.gridwidth = 3; gbc.weightx = 1;
        txtDescripcion = crearCampoTexto();
        panelFormulario.add(txtDescripcion, gbc);

        // Fila 3: Monto y Fecha
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 1; gbc.weightx = 0;
        panelFormulario.add(crearEtiqueta("Monto:"), gbc);

        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 1;
        txtMonto = crearCampoTexto();
        panelFormulario.add(txtMonto, gbc);

        gbc.gridx = 2; gbc.gridy = 2; gbc.weightx = 0;
        panelFormulario.add(crearEtiqueta("Fecha:"), gbc);

        gbc.gridx = 3; gbc.gridy = 2; gbc.weightx = 1;
        // Spinner de fecha con modelo de fecha
        SpinnerDateModel modeloFecha = new SpinnerDateModel(
                new Date(), null, new Date(), Calendar.DAY_OF_MONTH);
        spnFecha = new JSpinner(modeloFecha);
        JSpinner.DateEditor editorFecha = new JSpinner.DateEditor(spnFecha, "dd/MM/yyyy");
        spnFecha.setEditor(editorFecha);
        spnFecha.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        spnFecha.setPreferredSize(new Dimension(200, 30));
        panelFormulario.add(spnFecha, gbc);

        // Fila 4: Botones
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 4; gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 5));
        panelBotones.setBackground(Color.WHITE);

        btnGuardar = crearBoton("Guardar", new Color(46, 204, 113));
        btnModificar = crearBoton("Modificar", new Color(52, 152, 219));
        btnEliminar = crearBoton("Eliminar", new Color(231, 76, 60));
        btnLimpiar = crearBoton("Limpiar", new Color(149, 165, 166));

        panelBotones.add(btnGuardar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);

        panelFormulario.add(panelBotones, gbc);

        // ==================== Panel de Búsqueda ====================
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        panelBusqueda.setBackground(Color.WHITE);
        panelBusqueda.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(new Color(189, 195, 199)),
                        " Búsqueda ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Segoe UI", Font.BOLD, 12),
                        new Color(44, 62, 80)
                ),
                new EmptyBorder(5, 10, 5, 10)
        ));

        JLabel lblCriterio = new JLabel("Buscar por:");
        lblCriterio.setFont(new Font("Segoe UI", Font.BOLD, 12));

        cboCriterioBusqueda = new JComboBox<>(new String[]{
                "Descripción", "Categoría", "Fecha", "Rango de Fechas", "Monto"
        });
        cboCriterioBusqueda.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        cboCriterioBusqueda.setPreferredSize(new Dimension(150, 28));

        txtBusqueda = new JTextField(15);
        txtBusqueda.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtBusqueda.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
                BorderFactory.createEmptyBorder(3, 8, 3, 8)
        ));

        lblBusquedaHasta = new JLabel("hasta:");
        lblBusquedaHasta.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblBusquedaHasta.setVisible(false);

        txtBusquedaFechaHasta = new JTextField(10);
        txtBusquedaFechaHasta.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtBusquedaFechaHasta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
                BorderFactory.createEmptyBorder(3, 8, 3, 8)
        ));
        txtBusquedaFechaHasta.setVisible(false);

        btnBuscar = crearBoton("Buscar", new Color(243, 156, 18));
        btnBuscar.setPreferredSize(new Dimension(90, 28));

        btnMostrarTodos = crearBoton("Mostrar Todos", new Color(127, 140, 141));
        btnMostrarTodos.setPreferredSize(new Dimension(120, 28));

        panelBusqueda.add(lblCriterio);
        panelBusqueda.add(cboCriterioBusqueda);
        panelBusqueda.add(txtBusqueda);
        panelBusqueda.add(lblBusquedaHasta);
        panelBusqueda.add(txtBusquedaFechaHasta);
        panelBusqueda.add(btnBuscar);
        panelBusqueda.add(btnMostrarTodos);

        // ==================== Panel de Tabla ====================
        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBackground(Color.WHITE);
        panelTabla.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(new Color(189, 195, 199)),
                        " Lista de Movimientos ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Segoe UI", Font.BOLD, 12),
                        new Color(44, 62, 80)
                ),
                new EmptyBorder(10, 10, 10, 10)
        ));

        // Crear tabla
        String[] columnas = {"ID", "Tipo", "Descripción", "Categoría", "Monto", "Fecha"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // No permitir edición directa en la tabla
            }
        };

        tblMovimientos = new JTable(modeloTabla);
        tblMovimientos.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblMovimientos.setRowHeight(26);
        tblMovimientos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblMovimientos.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblMovimientos.getTableHeader().setBackground(new Color(41, 128, 185));
        tblMovimientos.getTableHeader().setForeground(Color.WHITE);
        tblMovimientos.setSelectionBackground(new Color(174, 214, 241));
        tblMovimientos.setGridColor(new Color(220, 220, 220));

        // Configurar ancho de columnas
        tblMovimientos.getColumnModel().getColumn(0).setPreferredWidth(40);
        tblMovimientos.getColumnModel().getColumn(0).setMaxWidth(60);
        tblMovimientos.getColumnModel().getColumn(1).setPreferredWidth(70);
        tblMovimientos.getColumnModel().getColumn(1).setMaxWidth(90);
        tblMovimientos.getColumnModel().getColumn(2).setPreferredWidth(200);
        tblMovimientos.getColumnModel().getColumn(3).setPreferredWidth(120);
        tblMovimientos.getColumnModel().getColumn(4).setPreferredWidth(100);
        tblMovimientos.getColumnModel().getColumn(5).setPreferredWidth(100);

        JScrollPane scrollPane = new JScrollPane(tblMovimientos);
        panelTabla.add(scrollPane, BorderLayout.CENTER);

        // ==================== Ensamblar Paneles ====================
        JPanel panelSuperior = new JPanel(new BorderLayout(0, 8));
        panelSuperior.setBackground(new Color(236, 240, 241));
        panelSuperior.add(panelFormulario, BorderLayout.NORTH);
        panelSuperior.add(panelBusqueda, BorderLayout.SOUTH);

        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(panelTabla, BorderLayout.CENTER);

        setContentPane(panelPrincipal);
    }

    /**
     * Crea una etiqueta estilizada.
     */
    private JLabel crearEtiqueta(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("Segoe UI", Font.BOLD, 13));
        etiqueta.setForeground(new Color(44, 62, 80));
        return etiqueta;
    }

    /**
     * Crea un campo de texto estilizado.
     */
    private JTextField crearCampoTexto() {
        JTextField campo = new JTextField();
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campo.setPreferredSize(new Dimension(200, 30));
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        return campo;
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
        boton.setPreferredSize(new Dimension(110, 33));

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
     * Configura todos los eventos del formulario.
     */
    private void configurarEventos() {
        // Eventos CRUD
        btnGuardar.addActionListener(e -> guardarMovimiento());
        btnModificar.addActionListener(e -> modificarMovimiento());
        btnEliminar.addActionListener(e -> eliminarMovimiento());
        btnLimpiar.addActionListener(e -> limpiarCampos());

        // Eventos de búsqueda
        btnBuscar.addActionListener(e -> ejecutarBusqueda());
        btnMostrarTodos.addActionListener(e -> cargarMovimientos());

        // Mostrar/ocultar campo "hasta" según criterio de búsqueda
        cboCriterioBusqueda.addActionListener(e -> {
            String criterio = (String) cboCriterioBusqueda.getSelectedItem();
            boolean esRango = "Rango de Fechas".equals(criterio);
            lblBusquedaHasta.setVisible(esRango);
            txtBusquedaFechaHasta.setVisible(esRango);

            // Cambiar placeholder según criterio
            if ("Fecha".equals(criterio) || esRango) {
                txtBusqueda.setToolTipText("Formato: dd/MM/yyyy");
            } else if ("Monto".equals(criterio)) {
                txtBusqueda.setToolTipText("Ingrese un monto numérico");
            } else if ("Categoría".equals(criterio)) {
                txtBusqueda.setToolTipText("Nombre de la categoría");
            } else {
                txtBusqueda.setToolTipText("Texto a buscar");
            }
        });

        // Evento de selección en la tabla
        tblMovimientos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int filaSeleccionada = tblMovimientos.getSelectedRow();
                if (filaSeleccionada >= 0) {
                    cargarDatosDeTabla(filaSeleccionada);
                }
            }
        });
    }

    /**
     * Carga las categorías en el ComboBox.
     */
    private void cargarCategorias() {
        cboCategoria.removeAllItems();
        List<Categoria> categorias = categoriaBL.listar();
        for (Categoria c : categorias) {
            cboCategoria.addItem(c);
        }
    }

    /**
     * Carga todos los movimientos del usuario en la tabla.
     */
    private void cargarMovimientos() {
        modeloTabla.setRowCount(0);
        List<Movimiento> movimientos = movimientoBL.listar(usuarioLogueado.getIdUsuario());
        llenarTabla(movimientos);
    }

    /**
     * Llena la tabla con una lista de movimientos.
     */
    private void llenarTabla(List<Movimiento> movimientos) {
        modeloTabla.setRowCount(0);
        for (Movimiento m : movimientos) {
            modeloTabla.addRow(new Object[]{
                    m.getIdMovimiento(),
                    m.getTipoMovimiento(),
                    m.getDescripcion(),
                    m.getNombreCategoria(),
                    String.format("$%,.2f", m.getMonto()),
                    m.getFecha().format(FORMATO_FECHA)
            });
        }
    }

    /**
     * Carga los datos de la fila seleccionada en los campos del formulario.
     */
    private void cargarDatosDeTabla(int fila) {
        idMovimientoSeleccionado = (int) modeloTabla.getValueAt(fila, 0);
        String tipo = (String) modeloTabla.getValueAt(fila, 1);
        String descripcion = (String) modeloTabla.getValueAt(fila, 2);
        String nombreCategoria = (String) modeloTabla.getValueAt(fila, 3);
        String montoStr = ((String) modeloTabla.getValueAt(fila, 4))
                .replace("$", "").replace(",", "");
        String fechaStr = (String) modeloTabla.getValueAt(fila, 5);

        // Establecer tipo
        cboTipoMovimiento.setSelectedItem(tipo);

        // Establecer descripción
        txtDescripcion.setText(descripcion);

        // Establecer categoría
        for (int i = 0; i < cboCategoria.getItemCount(); i++) {
            if (cboCategoria.getItemAt(i).getNombre().equals(nombreCategoria)) {
                cboCategoria.setSelectedIndex(i);
                break;
            }
        }

        // Establecer monto
        txtMonto.setText(montoStr);

        // Establecer fecha
        try {
            LocalDate fecha = LocalDate.parse(fechaStr, FORMATO_FECHA);
            Calendar cal = Calendar.getInstance();
            cal.set(fecha.getYear(), fecha.getMonthValue() - 1, fecha.getDayOfMonth());
            spnFecha.setValue(cal.getTime());
        } catch (DateTimeParseException ex) {
            System.err.println("Error al parsear fecha: " + ex.getMessage());
        }
    }

    /**
     * Guarda un nuevo movimiento.
     */
    private void guardarMovimiento() {
        Movimiento movimiento = obtenerMovimientoDesdeFormulario();
        if (movimiento == null) return;

        String resultado = movimientoBL.agregar(movimiento);

        if (resultado.contains("exitosamente")) {
            JOptionPane.showMessageDialog(this, resultado,
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
            cargarMovimientos();
        } else {
            JOptionPane.showMessageDialog(this, resultado,
                    "Error de Validación", JOptionPane.WARNING_MESSAGE);
        }
    }

    /**
     * Modifica el movimiento seleccionado.
     */
    private void modificarMovimiento() {
        if (idMovimientoSeleccionado <= 0) {
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un movimiento de la tabla para modificar.",
                    "Selección Requerida", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Movimiento movimiento = obtenerMovimientoDesdeFormulario();
        if (movimiento == null) return;

        movimiento.setIdMovimiento(idMovimientoSeleccionado);

        String resultado = movimientoBL.modificar(movimiento);

        if (resultado.contains("exitosamente")) {
            JOptionPane.showMessageDialog(this, resultado,
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
            cargarMovimientos();
        } else {
            JOptionPane.showMessageDialog(this, resultado,
                    "Error de Validación", JOptionPane.WARNING_MESSAGE);
        }
    }

    /**
     * Elimina el movimiento seleccionado.
     */
    private void eliminarMovimiento() {
        if (idMovimientoSeleccionado <= 0) {
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un movimiento de la tabla para eliminar.",
                    "Selección Requerida", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int opcion = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de que desea eliminar este movimiento?",
                "Confirmar Eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (opcion == JOptionPane.YES_OPTION) {
            String resultado = movimientoBL.eliminar(idMovimientoSeleccionado);

            if (resultado.contains("exitosamente")) {
                JOptionPane.showMessageDialog(this, resultado,
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                cargarMovimientos();
            } else {
                JOptionPane.showMessageDialog(this, resultado,
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Ejecuta la búsqueda según el criterio seleccionado.
     */
    private void ejecutarBusqueda() {
        String criterio = (String) cboCriterioBusqueda.getSelectedItem();
        String valorBusqueda = txtBusqueda.getText().trim();
        int idUsuario = usuarioLogueado.getIdUsuario();

        if (valorBusqueda.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Debe ingresar un valor de búsqueda.",
                    "Campo Requerido", JOptionPane.WARNING_MESSAGE);
            return;
        }

        List<Movimiento> resultados = null;

        try {
            switch (criterio) {
                case "Descripción":
                    resultados = movimientoBL.buscarPorDescripcion(valorBusqueda, idUsuario);
                    break;

                case "Categoría":
                    // Buscar categoría por nombre
                    List<Categoria> categorias = categoriaBL.listar();
                    int idCat = -1;
                    for (Categoria c : categorias) {
                        if (c.getNombre().toLowerCase().contains(valorBusqueda.toLowerCase())) {
                            idCat = c.getIdCategoria();
                            break;
                        }
                    }
                    if (idCat > 0) {
                        resultados = movimientoBL.buscarPorCategoria(idCat, idUsuario);
                    } else {
                        JOptionPane.showMessageDialog(this,
                                "No se encontró la categoría: " + valorBusqueda,
                                "Categoría no encontrada", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    break;

                case "Fecha":
                    LocalDate fecha = LocalDate.parse(valorBusqueda, FORMATO_FECHA);
                    resultados = movimientoBL.buscarPorFecha(fecha, idUsuario);
                    break;

                case "Rango de Fechas":
                    String valorHasta = txtBusquedaFechaHasta.getText().trim();
                    if (valorHasta.isEmpty()) {
                        JOptionPane.showMessageDialog(this,
                                "Debe ingresar la fecha 'hasta' para el rango.",
                                "Campo Requerido", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    LocalDate fechaDesde = LocalDate.parse(valorBusqueda, FORMATO_FECHA);
                    LocalDate fechaHasta = LocalDate.parse(valorHasta, FORMATO_FECHA);
                    resultados = movimientoBL.buscarPorRangoFechas(fechaDesde, fechaHasta, idUsuario);
                    break;

                case "Monto":
                    double monto = Double.parseDouble(valorBusqueda);
                    resultados = movimientoBL.buscarPorMonto(monto, idUsuario);
                    break;
            }
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this,
                    "Formato de fecha inválido. Use: dd/MM/yyyy",
                    "Error de Formato", JOptionPane.ERROR_MESSAGE);
            return;
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "El monto debe ser un valor numérico válido.",
                    "Error de Formato", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (resultados != null) {
            llenarTabla(resultados);

            if (resultados.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "No se encontraron resultados para la búsqueda.",
                        "Sin Resultados", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    /**
     * Obtiene un objeto Movimiento con los datos del formulario.
     *
     * @return Movimiento con los datos, o null si hay error de formato
     */
    private Movimiento obtenerMovimientoDesdeFormulario() {
        Movimiento movimiento = new Movimiento();

        // Tipo de movimiento
        movimiento.setTipoMovimiento((String) cboTipoMovimiento.getSelectedItem());

        // Descripción
        movimiento.setDescripcion(txtDescripcion.getText().trim());

        // Categoría
        Categoria categoriaSeleccionada = (Categoria) cboCategoria.getSelectedItem();
        if (categoriaSeleccionada != null) {
            movimiento.setIdCategoria(categoriaSeleccionada.getIdCategoria());
        }

        // Monto
        try {
            String montoTexto = txtMonto.getText().trim().replace(",", "");
            movimiento.setMonto(Double.parseDouble(montoTexto));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "El monto debe ser un valor numérico válido.",
                    "Error de Formato", JOptionPane.WARNING_MESSAGE);
            txtMonto.requestFocus();
            return null;
        }

        // Fecha (desde el JSpinner)
        Date fechaDate = (Date) spnFecha.getValue();
        Calendar cal = Calendar.getInstance();
        cal.setTime(fechaDate);
        LocalDate fecha = LocalDate.of(
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH) + 1,
                cal.get(Calendar.DAY_OF_MONTH)
        );
        movimiento.setFecha(fecha);

        // Usuario
        movimiento.setIdUsuario(usuarioLogueado.getIdUsuario());

        return movimiento;
    }

    /**
     * Limpia todos los campos del formulario.
     */
    private void limpiarCampos() {
        cboTipoMovimiento.setSelectedIndex(0);
        txtDescripcion.setText("");
        if (cboCategoria.getItemCount() > 0) {
            cboCategoria.setSelectedIndex(0);
        }
        txtMonto.setText("");
        spnFecha.setValue(new Date());
        idMovimientoSeleccionado = -1;
        tblMovimientos.clearSelection();
        txtDescripcion.requestFocus();

        // Limpiar campos de búsqueda
        txtBusqueda.setText("");
        txtBusquedaFechaHasta.setText("");
    }
}
