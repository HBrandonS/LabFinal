package servidor;

import dao.*;
import modelo.*;
import util.FacturaExporter;

import java.io.*;
import java.net.*;
import java.util.Date;
import java.util.List;

public class Servidor {
    private ServerSocket serverSocket;

    public Servidor(int puerto) throws IOException {
        serverSocket = new ServerSocket(puerto);
        System.out.println("Servidor escuchando en puerto " + puerto);
    }

    public void iniciar() throws IOException {
        while (true) {
            Socket socket = serverSocket.accept();
            new Thread(new ManejadorCliente(socket)).start();
        }
    }

    private static class ManejadorCliente implements Runnable {
        private Socket socket;

        public ManejadorCliente(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try {
                ObjectOutputStream salida = new ObjectOutputStream(socket.getOutputStream());
                ObjectInputStream entrada = new ObjectInputStream(socket.getInputStream());

                String accion = (String) entrada.readObject();

                switch (accion) {

                    case "login":
                        String user = (String) entrada.readObject();
                        String pass = (String) entrada.readObject();
                        UsuarioDAO usuarioDAO = new UsuarioDAO();
                        Usuario u = usuarioDAO.validarLogin(user, pass);
                        salida.writeObject(u != null);
                        salida.flush();
                        break;

                    case "guardarCliente":
                        String nombre = (String) entrada.readObject();
                        String cedula = (String) entrada.readObject();
                        String telefono = (String) entrada.readObject();

                        ClienteDAO clienteDAO = new ClienteDAO();
                        Cliente cliente = new Cliente(nombre, cedula, telefono);
                        clienteDAO.crearCliente(cliente);

                        salida.writeObject(true);
                        salida.flush();
                        break;

                    case "guardarProducto":
                        String nombreProd = (String) entrada.readObject();
                        double precio = (Double) entrada.readObject();

                        ProductoDAO productoDAO = new ProductoDAO();
                        Producto producto = new Producto(nombreProd, precio);
                        productoDAO.crearProducto(producto);

                        salida.writeObject(true);
                        salida.flush();
                        break;

                    case "crearFactura":
                        int clienteId = (Integer) entrada.readObject();
                        double total = (Double) entrada.readObject();
                        int detallesSize = (Integer) entrada.readObject();

                        ClienteDAO daoCliente = new ClienteDAO();
                        Cliente clienteFactura = daoCliente.buscarPorId(clienteId);

                        Factura factura = new Factura();
                        factura.setCliente(clienteFactura);
                        factura.setFecha(new Date());
                        factura.setTotal(total);

                        FacturaDAO facturaDAO = new FacturaDAO();
                        facturaDAO.crearFactura(factura);

                        for (int i = 0; i < detallesSize; i++) {
                            int productoId = (Integer) entrada.readObject();
                            int cantidad = (Integer) entrada.readObject();
                            double subtotal = (Double) entrada.readObject();

                            ProductoDAO daoProd = new ProductoDAO();
                            Producto prod = daoProd.buscarPorId(productoId);

                            FacturaDetalle detalle = new FacturaDetalle();
                            detalle.setFactura(factura);
                            detalle.setProducto(prod);
                            detalle.setCantidad(cantidad);
                            detalle.setSubtotal(subtotal);

                            facturaDAO.crearDetalle(detalle);
                        }

                        // Generar factura física (.txt)
                        FacturaExporter.exportarFactura(factura);

                        salida.writeObject(true);
                        salida.flush();
                        break;

                    default:
                        salida.writeObject(false);
                        salida.flush();
                        break;
                }

                entrada.close();
                salida.close();
                socket.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
