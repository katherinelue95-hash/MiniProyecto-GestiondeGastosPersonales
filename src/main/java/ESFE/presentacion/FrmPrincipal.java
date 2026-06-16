package ESFE.presentacion;

import ESFE.entidades.Movimiento;
import ESFE.entidades.Usuario;
import ESFE.negocio.MovimientoBL;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

/**
 * Formulario principal del sistema.
 * Contiene el menú de navegación y acceso a todas las funcionalidades.
 */
public class FrmPrincipal extends JFrame {

    // Usuario logueado
    private final Usuario usuarioLogueado;

    // Lógica de negocio para reportes
    private final MovimientoBL movimientoBL;

    /**
     * Constructor que recibe el usuario autenticado.
     *
     * @param usuario Objeto Usuario logueado
     */
    public FrmPrincipal(Usuario usuario) {
        this.usuarioLogueado = usuario;
        this.movimientoBL = new MovimientoBL();
        inicializarComponentes();
    }

    /**
     * Configura e inicializa todos los componentes visuales del formulario.
     */
    private void inicializarComponentes() {
        // Configuración del JFrame
        setTitle("Sistema de Gestión de Finanzas Personales - " + usuarioLogueado.getUsuario());
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(800, 500));

        // Confirmar cierre de ventana
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                cerrarSesion();
            }
        });

        // ==================== Barra de Menú ====================
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(new Color(41, 128, 185));
        menuBar.setBorderPainted(false);

        // Menú Gestión
        JMenu menuGestion = crearMenu("Gestión");

        JMenuItem menuCategorias = new JMenuItem("Categorías");
        menuCategorias.setIcon(UIManager.getIcon("FileView.directoryIcon"));
        menuCategorias.addActionListener(e -> abrirCategorias());

        JMenuItem menuMovimientos = new JMenuItem("Movimientos");
        menuMovimientos.setIcon(UIManager.getIcon("FileView.fileIcon"));
        menuMovimientos.addActionListener(e -> abrirMovimientos());

        menuGestion.add(menuCategorias);
        menuGestion.add(menuMovimientos);

        // Menú Reportes
        JMenu menuReportes = crearMenu("Reportes");

        JMenuItem menuTotalGastado = new JMenuItem("Total Gastado");
        menuTotalGastado.addActionListener(e -> mostrarTotalGastado());

        JMenuItem menuTotalCategoria = new JMenuItem("Total por Categoría");
        menuTotalCategoria.addActionListener(e -> mostrarTotalPorCategoria());

        JMenuItem menuGastosMes = new JMenuItem("Gastos del Mes Actual");
        menuGastosMes.addActionListener(e -> mostrarGastosMesActual());

        JMenuItem menuGraficoGastos = new JMenuItem("Gráfico de Gastos por Categoría");
        menuGraficoGastos.addActionListener(e -> mostrarGraficoGastos());

        JMenuItem menuGraficoIngresos = new JMenuItem("Gráfico de Ingresos por Categoría");
        menuGraficoIngresos.addActionListener(e -> mostrarGraficoIngresos());

        JMenuItem menuGraficoBalance = new JMenuItem("Gráfico de Balance (Ingresos vs. Gastos)");
        menuGraficoBalance.addActionListener(e -> mostrarGraficoBalance());

        menuReportes.add(menuTotalGastado);
        menuReportes.add(menuTotalCategoria);
        menuReportes.add(menuGastosMes);
        menuReportes.addSeparator();
        menuReportes.add(menuGraficoGastos);
        menuReportes.add(menuGraficoIngresos);
        menuReportes.addSeparator();
        menuReportes.add(menuGraficoBalance);

        // Menú Sesión
        JMenu menuSesion = crearMenu("Sesión");

        JMenuItem menuCerrarSesion = new JMenuItem("Cerrar Sesión");
        menuCerrarSesion.addActionListener(e -> cerrarSesion());

        JMenuItem menuSalir = new JMenuItem("Salir");
        menuSalir.addActionListener(e -> {
            int opcion = JOptionPane.showConfirmDialog(this,
                    "¿Está seguro de que desea salir del sistema?",
                    "Confirmar Salida",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);
            if (opcion == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        menuSesion.add(menuCerrarSesion);
        menuSesion.addSeparator();
        menuSesion.add(menuSalir);

        menuBar.add(menuGestion);
        menuBar.add(menuReportes);
        menuBar.add(menuSesion);
        setJMenuBar(menuBar);

        // ==================== Panel Central (Bienvenida) ====================
        JPanel panelCentral = new JPanel(new GridBagLayout());
        panelCentral.setBackground(new Color(236, 240, 241));

        JPanel panelBienvenida = new JPanel();
        panelBienvenida.setLayout(new BoxLayout(panelBienvenida, BoxLayout.Y_AXIS));
        panelBienvenida.setBackground(Color.WHITE);
        panelBienvenida.setBorder(new EmptyBorder(40, 60, 40, 60));

        JLabel lblIcono = new JLabel("\uD83D\uDCCA"); // 📊 emoji
        lblIcono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 64));
        lblIcono.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblBienvenida = new JLabel("¡Bienvenido, " + usuarioLogueado.getUsuario() + "!");
        lblBienvenida.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblBienvenida.setForeground(new Color(44, 62, 80));
        lblBienvenida.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblInstrucciones = new JLabel("Utilice el menú superior para navegar por el sistema.");
        lblInstrucciones.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblInstrucciones.setForeground(new Color(127, 140, 141));
        lblInstrucciones.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Panel con tarjetas de acceso rápido
        JPanel panelTarjetas = new JPanel(new GridLayout(1, 4, 15, 0));
        panelTarjetas.setBackground(Color.WHITE);
        panelTarjetas.setBorder(new EmptyBorder(20, 0, 0, 0));
        panelTarjetas.setMaximumSize(new Dimension(720, 120));
        panelTarjetas.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelTarjetas.add(crearTarjeta("Categorías", "Gestionar categorías", new Color(46, 204, 113), e -> abrirCategorias()));
        panelTarjetas.add(crearTarjeta("Movimientos", "Ingresos y Gastos", new Color(52, 152, 219), e -> abrirMovimientos()));
        panelTarjetas.add(crearTarjeta("Reportes", "Ver resúmenes", new Color(155, 89, 182), e -> mostrarTotalPorCategoria()));
        panelTarjetas.add(crearTarjeta("Gráficos", "Distribución visual", new Color(230, 126, 34), e -> {
            JComponent source = (JComponent) e.getSource();
            JPopupMenu popup = new JPopupMenu();
            
            JMenuItem itemGastos = new JMenuItem("Gastos por Categoría");
            itemGastos.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            itemGastos.addActionListener(evt -> mostrarGraficoGastos());
            
            JMenuItem itemIngresos = new JMenuItem("Ingresos por Categoría");
            itemIngresos.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            itemIngresos.addActionListener(evt -> mostrarGraficoIngresos());
            
            JMenuItem itemBalance = new JMenuItem("Balance General (Barras)");
            itemBalance.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            itemBalance.addActionListener(evt -> mostrarGraficoBalance());
            
            popup.add(itemGastos);
            popup.add(itemIngresos);
            popup.addSeparator();
            popup.add(itemBalance);
            
            popup.show(source, 0, source.getHeight());
        }));

        panelBienvenida.add(lblIcono);
        panelBienvenida.add(Box.createRigidArea(new Dimension(0, 10)));
        panelBienvenida.add(lblBienvenida);
        panelBienvenida.add(Box.createRigidArea(new Dimension(0, 8)));
        panelBienvenida.add(lblInstrucciones);
        panelBienvenida.add(Box.createRigidArea(new Dimension(0, 25)));
        panelBienvenida.add(panelTarjetas);

        panelCentral.add(panelBienvenida);

        // ==================== Barra de Estado ====================
        JPanel panelEstado = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelEstado.setBackground(new Color(44, 62, 80));
        panelEstado.setPreferredSize(new Dimension(0, 28));

        JLabel lblEstado = new JLabel("  Usuario: " + usuarioLogueado.getUsuario()
                + "  |  Sistema de Gestión de Finanzas Personales v1.0");
        lblEstado.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblEstado.setForeground(new Color(189, 195, 199));
        panelEstado.add(lblEstado);

        getContentPane().setLayout(new BorderLayout());
        ((JPanel) getContentPane()).add(panelCentral, BorderLayout.CENTER);
        ((JPanel) getContentPane()).add(panelEstado, BorderLayout.SOUTH);
    }

    /**
     * Crea un JMenu con estilo personalizado.
     */
    private JMenu crearMenu(String nombre) {
        JMenu menu = new JMenu(nombre);
        menu.setFont(new Font("Segoe UI", Font.BOLD, 13));
        menu.setForeground(Color.WHITE);
        return menu;
    }

    /**
     * Crea una tarjeta de acceso rápido con botón estilizado.
     */
    private JPanel crearTarjeta(String titulo, String subtitulo, Color color,
                                java.awt.event.ActionListener accion) {
        JPanel tarjeta = new JPanel();
        tarjeta.setLayout(new BoxLayout(tarjeta, BoxLayout.Y_AXIS));
        tarjeta.setBackground(color);
        tarjeta.setBorder(new EmptyBorder(15, 15, 15, 15));
        tarjeta.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblSub = new JLabel(subtitulo);
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblSub.setForeground(new Color(255, 255, 255, 180));
        lblSub.setAlignmentX(Component.CENTER_ALIGNMENT);

        tarjeta.add(lblTitulo);
        tarjeta.add(Box.createRigidArea(new Dimension(0, 5)));
        tarjeta.add(lblSub);

        // Hacer clic en la tarjeta
        tarjeta.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                accion.actionPerformed(new java.awt.event.ActionEvent(tarjeta, java.awt.event.ActionEvent.ACTION_PERFORMED, "click"));
            }

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                tarjeta.setBackground(color.brighter());
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                tarjeta.setBackground(color);
            }
        });

        return tarjeta;
    }

    /**
     * Abre el formulario de gestión de categorías.
     */
    private void abrirCategorias() {
        FrmCategorias frmCategorias = new FrmCategorias(this);
        frmCategorias.setVisible(true);
    }

    /**
     * Abre el formulario de gestión de movimientos.
     */
    private void abrirMovimientos() {
        FrmMovimientos frmMovimientos = new FrmMovimientos(this, usuarioLogueado);
        frmMovimientos.setVisible(true);
    }

    // ==================== Métodos de Reportes ====================

    /**
     * Muestra el total gastado en un diálogo.
     */
    private void mostrarTotalGastado() {
        double total = movimientoBL.obtenerTotalGastos(usuarioLogueado.getIdUsuario());
        JOptionPane.showMessageDialog(this,
                String.format("Total Gastado: $%,.2f", total),
                "Reporte - Total Gastado",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Muestra el total gastado agrupado por categoría en una tabla.
     */
    private void mostrarTotalPorCategoria() {
        List<Object[]> datos = movimientoBL.obtenerTotalPorCategoria(usuarioLogueado.getIdUsuario());

        if (datos.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No hay gastos registrados.",
                    "Reporte - Total por Categoría",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Crear tabla con los datos
        String[] columnas = {"Categoría", "Total Gastado"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        double totalGeneral = 0;
        for (Object[] fila : datos) {
            String categoria = (String) fila[0];
            double total = (double) fila[1];
            totalGeneral += total;
            modelo.addRow(new Object[]{categoria, String.format("$%,.2f", total)});
        }

        // Agregar fila de total general
        modelo.addRow(new Object[]{"TOTAL GENERAL", String.format("$%,.2f", totalGeneral)});

        JTable tabla = new JTable(modelo);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setRowHeight(25);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setPreferredSize(new Dimension(400, 250));

        JOptionPane.showMessageDialog(this, scrollPane,
                "Reporte - Total por Categoría",
                JOptionPane.PLAIN_MESSAGE);
    }

    /**
     * Muestra los gastos del mes actual en una tabla.
     */
    private void mostrarGastosMesActual() {
        List<Movimiento> gastos = movimientoBL.obtenerGastosMesActual(usuarioLogueado.getIdUsuario());

        if (gastos.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No hay gastos registrados en el mes actual.",
                    "Reporte - Gastos del Mes Actual",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Crear tabla con los datos
        String[] columnas = {"Fecha", "Descripción", "Categoría", "Monto"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        double totalMes = 0;
        for (Movimiento m : gastos) {
            totalMes += m.getMonto();
            modelo.addRow(new Object[]{
                    m.getFecha().toString(),
                    m.getDescripcion(),
                    m.getNombreCategoria(),
                    String.format("$%,.2f", m.getMonto())
            });
        }

        JTable tabla = new JTable(modelo);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setRowHeight(25);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        JPanel panelReporte = new JPanel(new BorderLayout(0, 10));

        JLabel lblTotal = new JLabel(String.format("Total del mes: $%,.2f", totalMes));
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblTotal.setForeground(new Color(231, 76, 60));
        lblTotal.setHorizontalAlignment(SwingConstants.RIGHT);

        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setPreferredSize(new Dimension(550, 300));

        panelReporte.add(scrollPane, BorderLayout.CENTER);
        panelReporte.add(lblTotal, BorderLayout.SOUTH);

        JOptionPane.showMessageDialog(this, panelReporte,
                "Reporte - Gastos del Mes Actual",
                JOptionPane.PLAIN_MESSAGE);
    }

    /**
     * Muestra el gráfico circular de gastos por categoría en un diálogo modal.
     */
    private void mostrarGraficoGastos() {
        List<Object[]> datos = movimientoBL.obtenerTotalPorCategoria(usuarioLogueado.getIdUsuario(), "Gasto");
        FrmGraficoGastos frm = new FrmGraficoGastos(this, datos, "Gasto");
        frm.setVisible(true);
    }

    /**
     * Muestra el gráfico circular de ingresos por categoría en un diálogo modal.
     */
    private void mostrarGraficoIngresos() {
        List<Object[]> datos = movimientoBL.obtenerTotalPorCategoria(usuarioLogueado.getIdUsuario(), "Ingreso");
        FrmGraficoGastos frm = new FrmGraficoGastos(this, datos, "Ingreso");
        frm.setVisible(true);
    }

    /**
     * Muestra el gráfico de barras comparando ingresos y gastos en un diálogo modal.
     */
    private void mostrarGraficoBalance() {
        double ingresos = movimientoBL.obtenerTotalPorTipo(usuarioLogueado.getIdUsuario(), "Ingreso");
        double gastos = movimientoBL.obtenerTotalPorTipo(usuarioLogueado.getIdUsuario(), "Gasto");
        FrmGraficoBalance frm = new FrmGraficoBalance(this, ingresos, gastos);
        frm.setVisible(true);
    }

    /**
     * Cierra la sesión actual y vuelve al formulario de login.
     */
    private void cerrarSesion() {
        int opcion = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de que desea cerrar sesión?",
                "Confirmar Cierre de Sesión",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (opcion == JOptionPane.YES_OPTION) {
            // Abrir formulario de login
            FrmLogin frmLogin = new FrmLogin();
            frmLogin.setVisible(true);

            // Cerrar formulario principal
            this.dispose();
        }
    }
}
