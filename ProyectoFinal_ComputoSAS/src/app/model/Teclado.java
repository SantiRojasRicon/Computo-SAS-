package app.model;

public final class Teclado extends Producto { // 'final' evita que se creen más subclases, optimizando la máquina virtual
    
    public Teclado(String idProducto, String nombre, String numeroSerie, String descripcion, double precioVenta,
                   int cantidadActual, int cantidadMinimaPermitida, boolean esBajoPedido, String rutaImagen,
                   String paisProcedencia, String fabricante, double pesoGramos, String medidas, String idProveedor) {
        super(idProducto, nombre, numeroSerie, descripcion, precioVenta, cantidadActual, cantidadMinimaPermitida, 
              esBajoPedido, rutaImagen, paisProcedencia, fabricante, pesoGramos, medidas, idProveedor, "Teclado");
        calcularGarantiaDinamica();
    }

    @Override
    public void calcularGarantiaDinamica() {
        this.duracionGarantiaDias = 180; // Asignación directa en memoria [cite: 26]
    }
}