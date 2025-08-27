package cliente;

import javax.swing.*;
import java.awt.*;

public class VentanaProducto extends JFrame {
    private JTextField txtNombre, txtPrecio;
    private JButton btnGuardar;

    public VentanaProducto() {
        setTitle("Registrar Producto");
        setSize(300, 150);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 5, 5));

        add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        add(txtNombre);

        add(new JLabel("Precio:"));
        txtPrecio = new JTextField();
        add(txtPrecio);

        btnGuardar = new JButton("Guardar");
        add(new JLabel());
        add(btnGuardar);

        btnGuardar.addActionListener(e -> {
            new Thread(() -> guardarProducto()).start();
        });
    }

    private void guardarProducto() {
        try {
            String nombre = txtNombre.getText();
            double precio = Double.parseDouble(txtPrecio.getText());

            ClienteConexion conexion = new ClienteConexion();
            conexion.enviar("guardarProducto");
            conexion.enviar(nombre);
            conexion.enviar(precio);

            boolean ok = (Boolean) conexion.recibir();
            conexion.cerrar();

            SwingUtilities.invokeLater(() -> {
                if (ok) {
                    JOptionPane.showMessageDialog(this, "Producto guardado correctamente");
                    txtNombre.setText(""); txtPrecio.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "Error al guardar producto");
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
