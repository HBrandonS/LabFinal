package cliente;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton loginButton;

    public Login() {
        setTitle("Login");
        setSize(300, 180);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 5, 5));

        add(new JLabel("Usuario:"));
        txtUsuario = new JTextField();
        add(txtUsuario);

        add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        add(txtPassword);

        loginButton = new JButton("Iniciar sesión");
        add(new JLabel()); // vacío para ajustar diseño
        add(loginButton);

        // Acción de login
        loginButton.addActionListener(e -> {
            new Thread(() -> {
                try {
                    String usuario = txtUsuario.getText();
                    String pass = new String(txtPassword.getPassword());

                    ClienteConexion conexion = new ClienteConexion();
                    conexion.enviar("login");
                    conexion.enviar(usuario);
                    conexion.enviar(pass);

                    boolean ok = (Boolean) conexion.recibir();
                    conexion.cerrar();

                    if (ok) {
                        SwingUtilities.invokeLater(() -> {
                            new MenuPrincipal().setVisible(true);
                            this.setVisible(false);
                        });
                    } else {
                        SwingUtilities.invokeLater(() ->
                            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos")
                        );
                    }
                } catch (Exception ex) {
                    SwingUtilities.invokeLater(() ->
                        JOptionPane.showMessageDialog(this, "Error al conectar con el servidor")
                    );
                    ex.printStackTrace();
                }
            }).start();
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Login().setVisible(true));
    }
}

