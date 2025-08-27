package cliente;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class VentanaFactura extends JFrame {
    private JComboBox<String> cbClientes;
    private JTextArea taProductos;
    private JButton btnCrearFactura;

    public VentanaFactura(ArrayList<String> clientes) {
        setTitle("Crear Factura");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        cbClientes = new JComboBox<>();
        clientes.forEach(cbClientes::addItem);
        add(cbClientes, BorderLayout.NORTH);

        taProductos = new JTextArea();
        taProductos.setText("Formato: idProducto,cantidad\nEj: 1,2\n2,1");
        add(new JScrollPane(taProductos), BorderLayout.CENTER);

        btnCrearFactura = new JButton("Crear Factura");
        add(btnCrearFactura, BorderLayout.SOUTH);

        btnCrearFactura.addActionListener(e -> new Thread(this::crearFactura).start());
    }

    private void crearFactura() {
        try {
            int clienteId = cbClientes.getSelectedIndex() + 1; // suponiendo que ids comienzan en 1

            String[] lineas = taProductos.getText().split("\n");
            ArrayList<Integer> productos = new ArrayList<>();
            ArrayList<Integer> cantidades = new ArrayList<>();
            double total = 0;

            for (String linea : lineas) {
                linea = linea.trim();
                // Ignorar líneas vacías, encabezado y ejemplo
                if (linea.isEmpty() || linea.startsWith("Formato") || linea.startsWith("Ej")) continue;

                String[] parts = linea.split(",");
                int prodId = Integer.parseInt(parts[0].trim());
                int cant = Integer.parseInt(parts[1].trim());
                double precio = 10; // precio fijo o desde BD

                productos.add(prodId);
                cantidades.add(cant);
                total += precio * cant;
            }

            ClienteConexion conexion = new ClienteConexion();
            conexion.enviar("crearFactura");
            conexion.enviar(clienteId);
            conexion.enviar(total);
            conexion.enviar(productos.size());

            for (int i = 0; i < productos.size(); i++) {
                conexion.enviar(productos.get(i));
                conexion.enviar(cantidades.get(i));
                conexion.enviar(10.0 * cantidades.get(i)); // subtotal
            }

            boolean ok = (Boolean) conexion.recibir();
            conexion.cerrar();

            SwingUtilities.invokeLater(() -> {
                if (ok) {
                    JOptionPane.showMessageDialog(this, "Factura creada correctamente");
                    taProductos.setText(""); // limpiar área de texto
                } else {
                    JOptionPane.showMessageDialog(this, "Error al crear factura");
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
