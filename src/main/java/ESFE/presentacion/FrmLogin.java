package ESFE.presentacion;

import ESFE.entidades.Usuario;
import ESFE.negocio.UsuarioBL;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

/**
 * Formulario de inicio de sesión.
 * Permite autenticar al usuario mediante credenciales almacenadas en SQL Server.
 */
public class FrmLogin extends JFrame {

    // Componentes del formulario
    private JTextField txtUsuario;
    private JPasswordField txtClave;
    private JButton btnIniciarSesion;
    private JButton btnSalir;

    // Lógica de negocio
    private final UsuarioBL usuarioBL;

    /**
     * Constructor que inicializa el formulario de login.
     */
    public FrmLogin() {
        this.usuarioBL = new UsuarioBL();
        inicializarComponentes();
        configurarEventos();
    }

    /**
     * Configura e inicializa todos los componentes visuales del formulario.
     */
    private void inicializarComponentes() {
        // Configuración del JFrame
        setTitle("Sistema de Gestión de Finanzas Personales");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // Panel principal con borde y color de fondo
        JPanel panelPrincipal = new JPanel(new BorderLayout(0, 0));
        panelPrincipal.setBackground(new Color(41, 128, 185));

        // ==================== Panel Superior (Título) ====================
        JPanel panelTitulo = new JPanel();
        panelTitulo.setBackground(new Color(41, 128, 185));
        panelTitulo.setBorder(new EmptyBorder(30, 20, 10, 20));
        panelTitulo.setLayout(new BoxLayout(panelTitulo, BoxLayout.Y_AXIS));

        JLabel lblIcono = new JLabel("\uD83D\uDCB0"); // 💰 emoji
        lblIcono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
        lblIcono.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblTitulo = new JLabel("Finanzas Personales");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblSubtitulo = new JLabel("Inicia sesión para continuar");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSubtitulo.setForeground(new Color(214, 234, 248));
        lblSubtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelTitulo.add(lblIcono);
        panelTitulo.add(Box.createRigidArea(new Dimension(0, 5)));
        panelTitulo.add(lblTitulo);
        panelTitulo.add(Box.createRigidArea(new Dimension(0, 5)));
        panelTitulo.add(lblSubtitulo);

        // ==================== Panel Central (Formulario) ====================
        JPanel panelFormulario = new JPanel();
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setBorder(new EmptyBorder(25, 35, 25, 35));
        panelFormulario.setLayout(new BoxLayout(panelFormulario, BoxLayout.Y_AXIS));

        // Campo Usuario
        JLabel lblUsuario = new JLabel("Usuario");
        lblUsuario.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblUsuario.setForeground(new Color(52, 73, 94));
        lblUsuario.setAlignmentX(Component.LEFT_ALIGNMENT);

        txtUsuario = new JTextField(20);
        txtUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtUsuario.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        txtUsuario.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtUsuario.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        // Campo Contraseña
        JLabel lblClave = new JLabel("Contraseña");
        lblClave.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblClave.setForeground(new Color(52, 73, 94));
        lblClave.setAlignmentX(Component.LEFT_ALIGNMENT);

        txtClave = new JPasswordField(20);
        txtClave.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtClave.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        txtClave.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtClave.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        // Botón Iniciar Sesión
        btnIniciarSesion = new JButton("Iniciar Sesión");
        btnIniciarSesion.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnIniciarSesion.setForeground(Color.WHITE);
        btnIniciarSesion.setBackground(new Color(41, 128, 185));
        btnIniciarSesion.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        btnIniciarSesion.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnIniciarSesion.setFocusPainted(false);
        btnIniciarSesion.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnIniciarSesion.setBorderPainted(false);

        // Botón Salir
        btnSalir = new JButton("Salir");
        btnSalir.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnSalir.setForeground(new Color(127, 140, 141));
        btnSalir.setBackground(Color.WHITE);
        btnSalir.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        btnSalir.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnSalir.setFocusPainted(false);
        btnSalir.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSalir.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199), 1));

        // Agregar componentes al panel del formulario
        panelFormulario.add(lblUsuario);
        panelFormulario.add(Box.createRigidArea(new Dimension(0, 5)));
        panelFormulario.add(txtUsuario);
        panelFormulario.add(Box.createRigidArea(new Dimension(0, 15)));
        panelFormulario.add(lblClave);
        panelFormulario.add(Box.createRigidArea(new Dimension(0, 5)));
        panelFormulario.add(txtClave);
        panelFormulario.add(Box.createRigidArea(new Dimension(0, 20)));
        panelFormulario.add(btnIniciarSesion);
        panelFormulario.add(Box.createRigidArea(new Dimension(0, 8)));
        panelFormulario.add(btnSalir);

        // Agregar paneles al frame
        panelPrincipal.add(panelTitulo, BorderLayout.NORTH);
        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);

        setContentPane(panelPrincipal);
        setSize(380, 450);
        setLocationRelativeTo(null); // Centrar en pantalla
    }

    /**
     * Configura los eventos de los botones y teclas.
     */
    private void configurarEventos() {
        // Evento del botón Iniciar Sesión
        btnIniciarSesion.addActionListener(e -> iniciarSesion());

        // Evento del botón Salir
        btnSalir.addActionListener(e -> System.exit(0));

        // Permitir iniciar sesión con Enter desde el campo de contraseña
        txtClave.addActionListener(e -> iniciarSesion());

        // Efecto hover en el botón de login
        btnIniciarSesion.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btnIniciarSesion.setBackground(new Color(52, 152, 219));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                btnIniciarSesion.setBackground(new Color(41, 128, 185));
            }
        });
    }

    /**
     * Método que ejecuta la lógica de autenticación.
     * Valida credenciales y abre el formulario principal si son correctas.
     */
    private void iniciarSesion() {
        String usuario = txtUsuario.getText().trim();
        String clave = new String(txtClave.getPassword());

        // Validar campos vacíos
        if (usuario.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Debe ingresar el nombre de usuario.",
                    "Campo Requerido",
                    JOptionPane.WARNING_MESSAGE);
            txtUsuario.requestFocus();
            return;
        }

        if (clave.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Debe ingresar la contraseña.",
                    "Campo Requerido",
                    JOptionPane.WARNING_MESSAGE);
            txtClave.requestFocus();
            return;
        }

        // Intentar autenticar
        Usuario usuarioAutenticado = usuarioBL.autenticar(usuario, clave);

        if (usuarioAutenticado != null) {
            // Autenticación exitosa: abrir formulario principal
            JOptionPane.showMessageDialog(this,
                    "¡Bienvenido, " + usuarioAutenticado.getUsuario() + "!",
                    "Acceso Concedido",
                    JOptionPane.INFORMATION_MESSAGE);

            // Abrir el formulario principal
            FrmPrincipal frmPrincipal = new FrmPrincipal(usuarioAutenticado);
            frmPrincipal.setVisible(true);

            // Cerrar el formulario de login
            this.dispose();
        } else {
            // Credenciales incorrectas
            JOptionPane.showMessageDialog(this,
                    "Usuario o contraseña incorrectos.\nPor favor, verifique sus credenciales.",
                    "Error de Autenticación",
                    JOptionPane.ERROR_MESSAGE);
            txtClave.setText("");
            txtClave.requestFocus();
        }
    }
}
