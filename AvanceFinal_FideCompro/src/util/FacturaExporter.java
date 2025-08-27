package util;

import modelo.Factura;
import modelo.FacturaDetalle;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.List;

public class FacturaExporter {

    public static void exportarFactura(Factura f) {
        try (FileWriter writer = new FileWriter("Factura_" + f.getId() + ".txt")) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            writer.write("Factura ID: " + f.getId() + "\n");
            writer.write("Cliente: " + f.getCliente().getNombre() + "\n");
            writer.write("Fecha: " + sdf.format(f.getFecha()) + "\n");
            writer.write("Total: " + f.getTotal() + "\n\n");
            writer.write("Detalles:\n");
            Iterable<FacturaDetalle> detalles = null;
            for(FacturaDetalle fd : detalles) {
                writer.write(fd.getProducto().getNombre() + " x " + fd.getCantidad() + " = " + fd.getSubtotal() + "\n");
            }
        } catch(IOException e) {
            e.printStackTrace();
        }
    }
}
