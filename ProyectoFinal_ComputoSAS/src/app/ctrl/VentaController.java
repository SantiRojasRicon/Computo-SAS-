package app.ctrl;

import java.util.ArrayList;
import app.model.Cliente;
import app.model.Venta;
import app.model.Producto;
import app.model.LineaVenta;
import app.data.BaseDatos;

public class VentaController {

    private ArrayList<Cliente> clientesSimulados;
    private BaseDatos bd; // Enlace directo al Singleton de datos
    
    // --- ESTA ES LA LISTA QUE MANTIENE EL HISTORIAL PARA GERENCIA ---
    private static ArrayList<Venta> historialVentas = new ArrayList<>();

    public VentaController() {
        this.bd = BaseDatos.getInstancia();
        clientesSimulados = new ArrayList<>();
        clientesSimulados.add(new Cliente("123", "Consumidor Final"));
    }

    // --- MÉTODOS PARA EL HISTORIAL ---
    
    public ArrayList<Venta> getHistorialVentas() {
        return historialVentas;
    }

    // --- MÉTODOS ORIGINALES (MANTENIDOS) ---

    public ArrayList<Producto> obtenerProductosDisponibles() {
        return bd.getListaProductos();
    }

    public Cliente buscarCliente(String idCliente) {
        for (Cliente c : clientesSimulados) {
            if (c.getIdCliente() != null && c.getIdCliente().equals(idCliente)) {
                return c;
            }
        }
        return new Cliente(idCliente, "Cliente Transaccional");
    }

    public Venta procesarNuevaVenta(String idCliente, ArrayList<Producto> productos, ArrayList<Integer> cantidades) {
        if (productos == null || productos.isEmpty()) return null;
        
        Venta nuevaVenta = new Venta();
        nuevaVenta.setCliente(buscarCliente(idCliente));
        nuevaVenta.setIdVenta("V-" + System.currentTimeMillis() % 10000);
        
        for (int i = 0; i < productos.size(); i++) {
            LineaVenta linea = new LineaVenta(productos.get(i), cantidades.get(i));
            nuevaVenta.getLineas().add(linea);
            
            // --- DESCUENTO DE STOCK EN BASE DE DATOS ---
            Producto p = productos.get(i);
            p.setCantidadActual(p.getCantidadActual() - cantidades.get(i));
        }
        
        // --- GUARDAMOS EN EL HISTORIAL AL PROCESAR ---
        historialVentas.add(nuevaVenta);
        
        return nuevaVenta;
    }

    public void simularPasarelaPago(String metodo, double total) {
        System.out.println("[PASARELA] Pago procesado via " + metodo + " por: $" + total);
    }

    public String obtenerTextoFactura(Venta v) {
        if (v == null) return "";
        StringBuilder sb = new StringBuilder();
        sb.append("ID Venta: ").append(v.getIdVenta()).append("\n");
        sb.append("Cliente: ").append(v.getCliente().getNombre()).append("\n");
        sb.append("Total con IVA (19%): $").append(String.format("%.2f", v.getTotalConIVA()));
        return sb.toString();
    }

    public String obtenerTextoPolizaGarantia(Venta v) {
        if (v == null) return "";
        StringBuilder sb = new StringBuilder();
        for (LineaVenta lv : v.getLineas()) {
            sb.append("Producto: ").append(lv.getProducto().getNombre())
              .append(" - Garantía: ").append(lv.getProducto().getDuracionGarantiaDias()).append(" días\n");
        }
        return sb.toString();
    }

    public String obtenerTextoManifiestoImportacion(Venta v) {
        if (v == null) return "";
        StringBuilder sb = new StringBuilder();
        for (LineaVenta lv : v.getLineas()) {
            sb.append("Producto: ").append(lv.getProducto().getNombre())
              .append(" - Procedencia: ").append(lv.getProducto().getPaisProcedencia() != null ? lv.getProducto().getPaisProcedencia() : "N/A").append("\n");
        }
        return sb.toString();
    }

    public int getDuracionGarantiaDias(Producto producto) {
        return producto != null ? producto.getDuracionGarantiaDias() : 0;
    }
    
    public boolean registrarVenta(Venta venta) { return true; }
}