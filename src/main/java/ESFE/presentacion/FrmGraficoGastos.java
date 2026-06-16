package ESFE.presentacion;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

/**
 * Diálogo modal para mostrar el gráfico circular de los gastos por categoría.
 */
public class FrmGraficoGastos extends JDialog {

    /**
     * Constructor del diálogo del gráfico de gastos.
     *
     * @param parent Ventana principal
     * @param datos  Lista de datos agrupados por categoría [Nombre, Monto]
     */
    public FrmGraficoGastos(Frame parent, List<Object[]> datos) {
        this(parent, datos, "Gasto");
    }

    public FrmGraficoGastos(Frame parent, List<Object[]> datos, String tipoMovimiento) {
        super(parent, "Gráfico de " + (tipoMovimiento.equalsIgnoreCase("Ingreso") ? "Ingresos" : "Gastos") + " por Categoría", true);
        inicializarComponentes(datos, tipoMovimiento);
    }

    /**
     * Inicializa la interfaz de usuario del diálogo.
     */
    private void inicializarComponentes(List<Object[]> datos, String tipoMovimiento) {
        setSize(680, 480);
        setLocationRelativeTo(getParent());
        setResizable(false);
        setLayout(new BorderLayout());

        // ==================== Panel Superior (Encabezado) ====================
        JPanel panelEncabezado = new JPanel(new BorderLayout(15, 0));
        panelEncabezado.setBackground(new Color(41, 128, 185));
        panelEncabezado.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel lblIcono = new JLabel("\uD83D\uDCCA"); // 📊 emoji
        lblIcono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 36));
        lblIcono.setForeground(Color.WHITE);

        JPanel panelTexto = new JPanel();
        panelTexto.setLayout(new BoxLayout(panelTexto, BoxLayout.Y_AXIS));
        panelTexto.setBackground(new Color(41, 128, 185));

        boolean esIngreso = tipoMovimiento.equalsIgnoreCase("Ingreso");
        JLabel lblTitulo = new JLabel(esIngreso ? "Distribución de Ingresos" : "Distribución de Gastos");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblSubtitulo = new JLabel(esIngreso ? "Visualización porcentual de ingresos por categoría." : "Visualización porcentual de gastos por categoría.");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubtitulo.setForeground(new Color(214, 234, 248));

        panelTexto.add(lblTitulo);
        panelTexto.add(Box.createRigidArea(new Dimension(0, 3)));
        panelTexto.add(lblSubtitulo);

        panelEncabezado.add(lblIcono, BorderLayout.WEST);
        panelEncabezado.add(panelTexto, BorderLayout.CENTER);

        // ==================== Panel Central (Gráfico) ====================
        PanelGraficoCircular panelGrafico = new PanelGraficoCircular(datos, tipoMovimiento);
        panelGrafico.setBorder(new EmptyBorder(20, 20, 20, 20));

        // ==================== Panel Inferior (Acciones) ====================
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelInferior.setBackground(Color.WHITE);
        panelInferior.setBorder(new EmptyBorder(10, 20, 15, 20));

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnCerrar.setForeground(Color.WHITE);
        btnCerrar.setBackground(new Color(41, 128, 185));
        btnCerrar.setFocusPainted(false);
        btnCerrar.setBorderPainted(false);
        btnCerrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCerrar.setPreferredSize(new Dimension(100, 35));

        // Efecto hover para el botón Cerrar
        btnCerrar.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btnCerrar.setBackground(new Color(52, 152, 219));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                btnCerrar.setBackground(new Color(41, 128, 185));
            }
        });

        btnCerrar.addActionListener(e -> dispose());
        panelInferior.add(btnCerrar);

        // Ensamblar la interfaz
        add(panelEncabezado, BorderLayout.NORTH);
        add(panelGrafico, BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);
    }
}
