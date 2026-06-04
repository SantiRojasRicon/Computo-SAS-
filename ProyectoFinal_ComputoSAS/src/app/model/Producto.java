package app.model;

public class Producto {

    protected String idProducto;
    protected String nombre;
    protected String numeroSerie;
    protected String descripcion;
    protected double precioVenta;
    protected int cantidadActual;
    protected int cantidadMinimaPermitida;
    protected boolean esBajoPedido;
    protected String rutaImagen;
    protected String paisProcedencia;
    protected String fabricante;
    protected double pesoGramos;
    protected String medidas;
    protected String idProveedor;
    protected String tipoProducto;
    
    protected int duracionGarantiaDias;

    public Producto() {}

    public Producto(String idProducto, String nombre, String numeroSerie, String descripcion, 
                    double precioVenta, int cantidadActual, int cantidadMinimaPermitida, 
                    boolean esBajoPedido, String rutaImagen, String paisProcedencia, 
                    String fabricante, double pesoGramos, String medidas, 
                    String idProveedor, String tipoProducto) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.numeroSerie = numeroSerie;
        this.descripcion = descripcion;
        this.precioVenta = precioVenta;
        this.cantidadActual = cantidadActual;
        this.cantidadMinimaPermitida = cantidadMinimaPermitida;
        this.esBajoPedido = esBajoPedido;
        this.rutaImagen = rutaImagen;
        this.paisProcedencia = paisProcedencia;
        this.fabricante = fabricante;
        this.pesoGramos = pesoGramos;
        this.medidas = medidas;
        this.idProveedor = idProveedor;
        this.tipoProducto = tipoProducto;
    }

    public int getDuracionGarantiaDias() { return this.duracionGarantiaDias; }
    public void setDuracionGarantiaDias(int d) { this.duracionGarantiaDias = d; }
    public void calcularGarantiaDinamica() {} 
    public boolean verificarStock(int cantidadPedida) { return this.cantidadActual >= cantidadPedida; }
    public void descontarExistencias(int cantidadVendida) { this.cantidadActual -= cantidadVendida; }

    public String getIdProducto() { return idProducto; }
    public void setIdProducto(String idProducto) { this.idProducto = idProducto; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getNumeroSerie() { return numeroSerie; }
    public void setNumeroSerie(String numeroSerie) { this.numeroSerie = numeroSerie; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public double getPrecioVenta() { return precioVenta; }
    public void setPrecioVenta(double precioVenta) { this.precioVenta = precioVenta; }
    public int getCantidadActual() { return cantidadActual; }
    public void setCantidadActual(int cantidadActual) { this.cantidadActual = cantidadActual; }
    public int getCantidadMinimaPermitida() { return cantidadMinimaPermitida; }
    public void setCantidadMinimaPermitida(int c) { this.cantidadMinimaPermitida = c; }
    public boolean isEsBajoPedido() { return esBajoPedido; }
    public void setEsBajoPedido(boolean b) { this.esBajoPedido = b; }
    public String getRutaImagen() { return rutaImagen; }
    public void setRutaImagen(String r) { this.rutaImagen = r; }
    public String getPaisProcedencia() { return paisProcedencia; }
    public void setPaisProcedencia(String p) { this.paisProcedencia = p; }
    public String getFabricante() { return fabricante; }
    public void setFabricante(String f) { this.fabricante = f; }
    public double getPesoGramos() { return pesoGramos; }
    public void setPesoGramos(double p) { this.pesoGramos = p; }
    public String getMedidas() { return medidas; }
    public void setMedidas(String m) { this.medidas = m; }
    public String getIdProveedor() { return idProveedor; }
    public void setIdProveedor(String id) { this.idProveedor = id; }
    public String getTipoProducto() { return tipoProducto; }
    public void setTipoProducto(String t) { this.tipoProducto = t; }
}