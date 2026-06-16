package ESFE;

import ESFE.presentacion.FrmLogin;

import javax.swing.*;

/**
 * Clase principal del Sistema de Gestión de Finanzas Personales.
 * Punto de entrada de la aplicación.
 */
public class Main {

    /**
     * Método principal que inicia la aplicación.
     * Configura el Look and Feel y muestra el formulario de login.
     *
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        // Configurar Look and Feel Nimbus para una apariencia moderna
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            // Si Nimbus no está disponible, usar el L&F del sistema
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ex) {
                System.err.println("Error al configurar Look and Feel: " + ex.getMessage());
            }
        }

        // Iniciar la aplicación en el Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {
            FrmLogin frmLogin = new FrmLogin();
            frmLogin.setVisible(true);
        });
    }
}

