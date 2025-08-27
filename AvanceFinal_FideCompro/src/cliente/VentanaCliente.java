package cliente;

import javax.swing.*;
import java.awt.*;

public class VentanaCliente extends JFrame {
    private JTextField txtNombre, txtCedula, txtTelefono;
    private JButton btnGuardar;

    public VentanaCliente() {
        setTitle("Registrar Cliente");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 5, 5));

        add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        add(txtNombre);

        add(new JLabel("Cédula:"));
        txtCedula = new JTextField();
        add(txtCedula);

        add(new JLabel("Teléfono:"));
        txtTelefono = new JTextField();
        add(txtTelefono);

        btnGuardar = new JButton("Guardar");
        add(new JLabel());
        add(btnGuardar);

        btnGuardar.addActionListener(e -> {
            new Thread(() -> guardarCliente()).start();
        });
    }

    private void guardarCliente() {
        try {
            String nombre = txtNombre.getText();
            String cedula = txtCedula.getText();
            String telefono = txtTelefono.getText();

            ClienteConexion conexion = new ClienteConexion();
            conexion.enviar("guardarCliente");
            conexion.enviar(nombre);
            conexion.enviar(cedula);
            conexion.enviar(telefono);

            boolean ok = (Boolean) conexion.recibir();
            conexion.cerrar();

            SwingUtilities.invokeLater(() -> {
                if (ok) {
                    JOptionPane.showMessageDialog(this, "Cliente guardado correctamente");
                    txtNombre.setText(""); txtCedula.setText(""); txtTelefono.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "Error al guardar cliente");
                }
            });

        } catch (Exception ex) {
            SwingUtilities.invokeLater(() ->
                JOptionPane.showMessageDialog(this, "Error al conectar con el servidor")
            );
            ex.printStackTrace();
        }
    }
}
