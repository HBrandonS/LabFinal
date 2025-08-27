package cliente;

import javax.swing.*;
import java.awt.*;

public class MenuPrincipal extends JFrame {

    private JButton btnRegistrarCliente;
    private JButton btnRegistrarProducto;
    private JButton btnCrearFactura;

    public MenuPrincipal() {
        setTitle("Menú Principal");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 1, 5, 5));

        btnRegistrarCliente = new JButton("Registrar Cliente");
        btnRegistrarProducto = new JButton("Registrar Producto");
        btnCrearFactura = new JButton("Crear Factura");

        add(btnRegistrarCliente);
        add(btnRegistrarProducto);
        add(btnCrearFactura);

        // Abrir VentanaCliente
        btnRegistrarCliente.addActionListener(e -> {
            new VentanaCliente().setVisible(true);
        });

        // Abrir VentanaProducto
        btnRegistrarProducto.addActionListener(e -> {
            new VentanaProducto().setVisible(true);
        });

        // Abrir VentanaFactura
        btnCrearFactura.addActionListener(e -> {
            // Aquí podrías traer la lista de clientes desde la BD
            // Para simplificar usamos clientes de ejemplo
            java.util.ArrayList<String> clientes = new java.util.ArrayList<>();
            clientes.add("Cliente 1");
            clientes.add("Cliente 2");
            new VentanaFactura(clientes).setVisible(true);
        });
    }
}
