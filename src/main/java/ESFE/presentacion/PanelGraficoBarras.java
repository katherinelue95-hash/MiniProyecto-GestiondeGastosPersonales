package ESFE.presentacion;

import javax.swing.*;
import java.awt.*;

/**
 * Componente gráfico personalizado para renderizar un gráfico de barras comparativo
 * entre Ingresos y Gastos, junto con el Balance Financiero.
 */
public class PanelGraficoBarras extends JPanel {

    private final double totalIngresos;
    private final double totalGastos;

    // Colores para el gráfico
    private static final Color COLOR_INGRESOS = new Color(46, 204, 113); // Verde Esmeralda
    private static final Color COLOR_GASTOS = new Color(231, 76, 60);    // Rojo Alizarin
    private static final Color COLOR_GRID = new Color(236, 240, 241);      // Gris claro para cuadrícula
    private static final Color COLOR_TEXTO = new Color(44, 62, 80);        // Asfalto oscuro para texto

    /**
     * Constructor del panel de gráfico de barras.
     *
     * @param totalIngresos Suma de todos los ingresos del usuario
     * @param totalGastos   Suma de todos los gastos del usuario
     */
    public PanelGraficoBarras(double totalIngresos, double totalGastos) {
        this.totalIngresos = totalIngresos;
        this.totalGastos = totalGastos;
        this.setBackground(Color.WHITE);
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

        // 1. Dibujar el panel lateral del Balance Neto (lado derecho)
        int anchoBalance = 240;
        int xBalance = ancho - anchoBalance - 20;
        int yBalance = 30;
        int altoBalance = alto - 60;
        dibujarPanelBalance(g2d, xBalance, yBalance, anchoBalance, altoBalance);

        // 2. Dibujar el Gráfico de Barras (lado izquierdo)
        int xGrafico = 40;
        int yGrafico = 30;
        int anchoGrafico = xBalance - xGrafico - 40;
        int altoGrafico = alto - 65;
        dibujarGrafico(g2d, xGrafico, yGrafico, anchoGrafico, altoGrafico);
    }

    /**
     * Dibuja las barras comparativas de ingresos y gastos.
     */
    private void dibujarGrafico(Graphics2D g2d, int x, int y, int ancho, int alto) {
        // Línea base del gráfico (Eje X)
        int yBase = y + alto - 30;
        g2d.setColor(new Color(189, 195, 199));
        g2d.setStroke(new BasicStroke(2));
        g2d.drawLine(x, yBase, x + ancho, yBase);

        // Si ambos valores son cero, mostrar texto indicativo
        if (totalIngresos <= 0 && totalGastos <= 0) {
            g2d.setColor(new Color(127, 140, 141));
            g2d.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 14));
            String msg = "Sin movimientos registrados para el gráfico";
            FontMetrics fm = g2d.getFontMetrics();
            g2d.drawString(msg, x + (ancho - fm.stringWidth(msg)) / 2, y + alto / 2);
            return;
        }

        // Encontrar el valor máximo para calcular la escala
        double maxValor = Math.max(totalIngresos, totalGastos);
        int alturaMaximaBarra = yBase - y - 40;

        // Dibujar líneas de cuadrícula y referencias (Grid lines)
        g2d.setStroke(new BasicStroke(1));
        g2d.setColor(COLOR_GRID);
        g2d.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        for (int i = 1; i <= 4; i++) {
            int yGrid = yBase - (alturaMaximaBarra * i / 4);
            g2d.drawLine(x, yGrid, x + ancho, yGrid);

            double valorReferencia = maxValor * i / 4;
            g2d.setColor(new Color(149, 165, 166));
            g2d.drawString(String.format("$%,.0f", valorReferencia), x - 5, yGrid + 4);
            g2d.setColor(COLOR_GRID);
        }

        // Ancho y separación de las barras
        int anchoBarra = Math.min(80, (ancho - 60) / 2);
        int espacio = (ancho - (anchoBarra * 2)) / 3;

        // 1. Barra de Ingresos
        int hIngresos = (int) ((totalIngresos / maxValor) * alturaMaximaBarra);
        int xIngresos = x + espacio;
        int yIngresos = yBase - hIngresos;

        if (totalIngresos > 0) {
            g2d.setColor(COLOR_INGRESOS);
            g2d.fillRect(xIngresos, yIngresos, anchoBarra, hIngresos);

            // Borde sutil
            g2d.setColor(COLOR_INGRESOS.darker());
            g2d.drawRect(xIngresos, yIngresos, anchoBarra, hIngresos);

            // Monto encima de la barra
            g2d.setColor(COLOR_TEXTO);
            g2d.setFont(new Font("Segoe UI", Font.BOLD, 12));
            String txtIng = String.format("$%,.2f", totalIngresos);
            FontMetrics fm = g2d.getFontMetrics();
            g2d.drawString(txtIng, xIngresos + (anchoBarra - fm.stringWidth(txtIng)) / 2, yIngresos - 8);
        }

        // Etiqueta debajo (Ingresos)
        g2d.setColor(COLOR_TEXTO);
        g2d.setFont(new Font("Segoe UI", Font.BOLD, 13));
        String labelIng = "Ingresos";
        FontMetrics fmLabel = g2d.getFontMetrics();
        g2d.drawString(labelIng, xIngresos + (anchoBarra - fmLabel.stringWidth(labelIng)) / 2, yBase + 22);


        // 2. Barra de Gastos
        int hGastos = (int) ((totalGastos / maxValor) * alturaMaximaBarra);
        int xGastos = x + (espacio * 2) + anchoBarra;
        int yGastos = yBase - hGastos;

        if (totalGastos > 0) {
            g2d.setColor(COLOR_GASTOS);
            g2d.fillRect(xGastos, yGastos, anchoBarra, hGastos);

            // Borde sutil
            g2d.setColor(COLOR_GASTOS.darker());
            g2d.drawRect(xGastos, yGastos, anchoBarra, hGastos);

            // Monto encima de la barra
            g2d.setColor(COLOR_TEXTO);
            g2d.setFont(new Font("Segoe UI", Font.BOLD, 12));
            String txtGas = String.format("$%,.2f", totalGastos);
            FontMetrics fm = g2d.getFontMetrics();
            g2d.drawString(txtGas, xGastos + (anchoBarra - fm.stringWidth(txtGas)) / 2, yGastos - 8);
        }

        // Etiqueta debajo (Gastos)
        g2d.setColor(COLOR_TEXTO);
        g2d.setFont(new Font("Segoe UI", Font.BOLD, 13));
        String labelGas = "Gastos";
        fmLabel = g2d.getFontMetrics();
        g2d.drawString(labelGas, xGastos + (anchoBarra - fmLabel.stringWidth(labelGas)) / 2, yBase + 22);
    }

    /**
     * Dibuja un recuadro lateral estilizado con el balance neto.
     */
    private void dibujarPanelBalance(Graphics2D g2d, int x, int y, int ancho, int alto) {
        // Fondo del panel de balance (gris muy claro redondeado)
        g2d.setColor(new Color(248, 249, 250));
        g2d.fillRoundRect(x, y, ancho, alto, 15, 15);

        // Borde
        g2d.setColor(new Color(220, 224, 230));
        g2d.setStroke(new BasicStroke(1));
        g2d.drawRoundRect(x, y, ancho, alto, 15, 15);

        // Título del panel
        g2d.setColor(COLOR_TEXTO);
        g2d.setFont(new Font("Segoe UI", Font.BOLD, 14));
        g2d.drawString("BALANCE GENERAL", x + 15, y + 25);

        // Línea divisoria
        g2d.setColor(new Color(220, 224, 230));
        g2d.drawLine(x + 15, y + 35, x + ancho - 15, y + 35);

        // 1. Mostrar Ingresos
        g2d.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        g2d.setColor(new Color(127, 140, 141));
        g2d.drawString("Total Ingresos:", x + 15, y + 65);

        g2d.setFont(new Font("Segoe UI", Font.BOLD, 14));
        g2d.setColor(COLOR_INGRESOS.darker());
        g2d.drawString(String.format("$%,.2f", totalIngresos), x + 15, y + 85);

        // 2. Mostrar Gastos
        g2d.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        g2d.setColor(new Color(127, 140, 141));
        g2d.drawString("Total Gastos:", x + 15, y + 125);

        g2d.setFont(new Font("Segoe UI", Font.BOLD, 14));
        g2d.setColor(COLOR_GASTOS.darker());
        g2d.drawString(String.format("$%,.2f", totalGastos), x + 15, y + 145);

        // Línea divisoria antes del Balance
        g2d.setColor(new Color(220, 224, 230));
        g2d.drawLine(x + 15, y + 175, x + ancho - 15, y + 175);

        // 3. Mostrar Balance Neto
        double balanceNeto = totalIngresos - totalGastos;
        g2d.setFont(new Font("Segoe UI", Font.BOLD, 13));
        g2d.setColor(COLOR_TEXTO);
        g2d.drawString("Balance Neto:", x + 15, y + 205);

        g2d.setFont(new Font("Segoe UI", Font.BOLD, 18));
        if (balanceNeto >= 0) {
            g2d.setColor(COLOR_INGRESOS.darker());
            g2d.drawString(String.format("+$%,.2f", balanceNeto), x + 15, y + 230);
        } else {
            g2d.setColor(COLOR_GASTOS.darker());
            g2d.drawString(String.format("-$%,.2f", Math.abs(balanceNeto)), x + 15, y + 230);
        }

        // Mensaje del estado financiero
        g2d.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        g2d.setColor(new Color(127, 140, 141));
        String consejo;
        if (balanceNeto > 0) {
            consejo = "¡Excelente! Tienes saldo positivo.";
        } else if (balanceNeto < 0) {
            consejo = "Atención: Tus gastos superan tus ingresos.";
        } else {
            consejo = "Estás en punto de equilibrio.";
        }
        g2d.drawString(consejo, x + 15, y + alto - 20);
    }
}
