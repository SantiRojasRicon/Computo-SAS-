package app.model;

/**
 * Representa un ítem dentro de la venta.
 * Optimización: Calcula subtotales bajo demanda para evitar el uso innecesario de variables primitivas.
 */
public final class LineaVenta {
    private final Producto producto;
    private final int cantidad;

    public LineaVenta(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    // Calcula el subtotal sin IVA de esta línea de forma atómica
    public double getSubtotalLinea() {
        return this.producto.getPrecioVenta() * this.cantidad;
    }

    // Getters eficientes por referencia
    public Producto getProducto() { return producto; }
    public int getCantidad() { return cantidad; }
}
