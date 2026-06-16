package ESFE.presentacion;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Componente gráfico personalizado para renderizar un gráfico circular/dona
 * representativo de los gastos agrupados por categoría.
 */
public class PanelGraficoCircular extends JPanel {

    private final List<Object[]> datos;
    private double totalGeneral;
    private final String tipoMovimiento;

    // Paleta de colores modernos (Flat UI)
    private static final Color[] COLORES = {
            new Color(41, 128, 185),  // Azul Belmont
            new Color(39, 174, 96),   // Verde Esmeralda
            new Color(142, 68, 173),  // Púrpura Amatista
            new Color(211, 84, 0),    // Naranja Profundo
            new Color(192, 57, 43),   // Rojo Alizarin
            new Color(22, 160, 133),  // Verde Turquesa
            new Color(243, 156, 18),  // Amarillo Sol
            new Color(44, 62, 80),    // Asfalto Mojado
            new Color(127, 140, 141), // Gris Asbesto
            new Color(253, 121, 168)  // Rosa Pastel
    };

    /**
     * Constructor por defecto que asume tipo 'Gasto'.
     */
    public PanelGraficoCircular(List<Object[]> datos) {
        this(datos, "Gasto");
    }

    /**
     * Constructor completo que recibe datos y tipo de movimiento.
     */
    public PanelGraficoCircular(List<Object[]> datos, String tipoMovimiento) {
        this.datos = datos != null ? datos : new ArrayList<>();
        this.tipoMovimiento = tipoMovimiento != null ? tipoMovimiento : "Gasto";
        this.setBackground(Color.WHITE);
        calcularTotalGeneral();
    }

    /**
     * Calcula la suma acumulada de los gastos.
     */
    private void calcularTotalGeneral() {
        this.totalGeneral = 0;
        for (Object[] fila : datos) {
            double total = (double) fila[1];
            this.totalGeneral += total;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // Activar suavizado para bordes perfectos
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int ancho = getWidth();
        int alto = getHeight();

        // Si no hay datos, mostrar un aviso visual limpio
        if (datos.isEmpty() || totalGeneral <= 0) {
            dibujarGraficoVacio(g2d, ancho, alto);
            return;
        }

        // Definir dimensiones y ubicación del gráfico circular
        int tamañoGrafico = Math.min(ancho / 2, alto - 80);
        int xGrafico = 30;
        int yGrafico = (alto - tamañoGrafico) / 2;

        // 1. Dibujar los arcos del gráfico circular
        double anguloInicio = 90; // Empezar en la parte superior (12 en punto)
        for (int i = 0; i < datos.size(); i++) {
            double total = (double) datos.get(i)[1];
            double porcentaje = total / totalGeneral;
            double anguloArco = porcentaje * 360.0;

            g2d.setColor(COLORES[i % COLORES.length]);
            g2d.fillArc(xGrafico, yGrafico, tamañoGrafico, tamañoGrafico, (int) Math.round(anguloInicio), (int) Math.round(anguloArco));

            anguloInicio += anguloArco;
        }

        // 2. Dibujar círculo central blanco para convertirlo en gráfico de dona (diseño premium)
        int tamañoCentro = (int) (tamañoGrafico * 0.55);
        int xCentro = xGrafico + (tamañoGrafico - tamañoCentro) / 2;
        int yCentro = yGrafico + (tamañoGrafico - tamañoCentro) / 2;
        g2d.setColor(Color.WHITE);
        g2d.fillOval(xCentro, yCentro, tamañoCentro, tamañoCentro);

        // Texto central (Total)
        g2d.setColor(new Color(44, 62, 80));
        g2d.setFont(new Font("Segoe UI", Font.BOLD, 12));
        String txtTotal = tipoMovimiento.equalsIgnoreCase("Ingreso") ? "TOTAL INGRESOS" : "TOTAL GASTOS";
        FontMetrics fm = g2d.getFontMetrics();
        g2d.drawString(txtTotal, xCentro + (tamañoCentro - fm.stringWidth(txtTotal)) / 2, yCentro + (tamañoCentro / 2) - 5);

        g2d.setFont(new Font("Segoe UI", Font.BOLD, 14));
        String txtMonto = String.format("$%,.2f", totalGeneral);
        fm = g2d.getFontMetrics();
        g2d.drawString(txtMonto, xCentro + (tamañoCentro - fm.stringWidth(txtMonto)) / 2, yCentro + (tamañoCentro / 2) + 15);

        // 3. Dibujar Leyenda lateral derecha
        int xLeyenda = xGrafico + tamañoGrafico + 40;
        int yLeyenda = yGrafico + 10;
        int altoElemento = 25;

        g2d.setFont(new Font("Segoe UI", Font.BOLD, 14));
        g2d.setColor(new Color(44, 62, 80));
        g2d.drawString("Categoría / Distribución", xLeyenda, yLeyenda - 15);

        g2d.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        for (int i = 0; i < datos.size(); i++) {
            String categoria = (String) datos.get(i)[0];
            double total = (double) datos.get(i)[1];
            double porcentaje = (total / totalGeneral) * 100;

            int yActual = yLeyenda + (i * altoElemento);

            // Evitar dibujar fuera del panel si hay demasiadas categorías
            if (yActual > alto - 20) {
                g2d.drawString("...", xLeyenda, yActual);
                break;
            }

            // Cuadrado de color de la leyenda
            g2d.setColor(COLORES[i % COLORES.length]);
            g2d.fillRect(xLeyenda, yActual - 10, 12, 12);

            // Texto de leyenda (Categoría: $Monto (Porcentaje%))
            g2d.setColor(new Color(52, 73, 94));
            String textoLeyenda = String.format("%s: $%,.2f (%.1f%%)", categoria, total, porcentaje);
            g2d.drawString(textoLeyenda, xLeyenda + 20, yActual);
        }
    }

    /**
     * Dibuja un gráfico vacío en caso de que no existan datos.
     */
    private void dibujarGraficoVacio(Graphics2D g2d, int ancho, int alto) {
        int tamañoGrafico = Math.min(ancho / 2, alto - 80);
        int xGrafico = 30;
        int yGrafico = (alto - tamañoGrafico) / 2;

        g2d.setColor(new Color(220, 224, 230));
        g2d.fillOval(xGrafico, yGrafico, tamañoGrafico, tamañoGrafico);

        g2d.setColor(Color.WHITE);
        int tamañoCentro = (int) (tamañoGrafico * 0.55);
        int xCentro = xGrafico + (tamañoGrafico - tamañoCentro) / 2;
        int yCentro = yGrafico + (tamañoGrafico - tamañoCentro) / 2;
        g2d.fillOval(xCentro, yCentro, tamañoCentro, tamañoCentro);

        // Mensaje de advertencia
        g2d.setColor(new Color(127, 140, 141));
        g2d.setFont(new Font("Segoe UI", Font.BOLD, 13));
        String msg = tipoMovimiento.equalsIgnoreCase("Ingreso") ? "Sin ingresos registrados" : "Sin gastos registrados";
        FontMetrics fm = g2d.getFontMetrics();
        g2d.drawString(msg, xCentro + (tamañoCentro - fm.stringWidth(msg)) / 2, yCentro + (tamañoCentro / 2) + 5);

        // Leyenda indicativa
        int xLeyenda = xGrafico + tamañoGrafico + 40;
        int yLeyenda = yGrafico + 20;
        g2d.setColor(new Color(44, 62, 80));
        g2d.setFont(new Font("Segoe UI", Font.BOLD, 14));
        g2d.drawString("Categoría / Distribución", xLeyenda, yLeyenda);

        g2d.setColor(new Color(149, 165, 166));
        g2d.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        g2d.drawString("No hay datos disponibles para graficar.", xLeyenda, yLeyenda + 25);
    }
}
