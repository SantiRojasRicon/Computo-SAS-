package app.model;

public final class Monitor extends Producto {
    
    public Monitor(String idProducto, String nombre, String numeroSerie, String descripcion, double precioVenta,
                   int cantidadActual, int cantidadMinimaPermitida, boolean esBajoPedido, String rutaImagen,
                   String paisProcedencia, String fabricante, double pesoGramos, String medidas, String idProveedor) {
        super(idProducto, nombre, numeroSerie, descripcion, precioVenta, cantidadActual, cantidadMinimaPermitida, 
              esBajoPedido, rutaImagen, paisProcedencia, fabricante, pesoGramos, medidas, idProveedor, "Monitor");
        calcularGarantiaDinamica();
    }

    @Override
    public void calcularGarantiaDinamica() {
        this.duracionGarantiaDias = 365; // Asignación directa en memoria [cite: 26]
    }
}
