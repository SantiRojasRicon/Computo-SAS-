
package app.model;

import java.util.ArrayList;

public class Venta {
    private String idVenta;
    private Cliente cliente;
    private ArrayList<LineaVenta> lineas;

    public Venta() {
        this.lineas = new ArrayList<>();
    }

    public double getTotalConIVA() {
        double subtotal = 0;
        for (LineaVenta l : lineas) {
            if (l.getProducto() != null) {
                subtotal += l.getSubtotalLinea();
            }
        }
        return subtotal * 1.19;
    }

    // --- MÉTODOS GETTER Y SETTER ---
    public String getIdVenta() { return idVenta; }
    public void setIdVenta(String idVenta) { this.idVenta = idVenta; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public ArrayList<LineaVenta> getLineas() { return lineas; }
    public void setLineas(ArrayList<LineaVenta> lineas) { this.lineas = lineas; }

    // --- ESTO ES LO QUE NECESITABAS PARA EL HISTORIAL ---
    @Override
    public String toString() {
        String nombreCliente = (cliente != null) ? cliente.getNombre() : "Sin Cliente";
        return String.format("Venta ID: %-10s | Cliente: %-15s | Total: $%,.2f", 
                             idVenta, nombreCliente, getTotalConIVA());
    }
}