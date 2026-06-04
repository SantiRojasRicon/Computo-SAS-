
package app.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import app.model.Producto;
import app.model.Monitor;
import app.model.Teclado;

public class BaseDatos {

    private static BaseDatos instancia;

    private BaseDatos() {}

    public static BaseDatos getInstancia() {
        if (instancia == null) {
            instancia = new BaseDatos();
        }
        return instancia;
    }

    public ArrayList<Producto> getListaProductos() {
        ArrayList<Producto> lista = new ArrayList<>();
        String sql = "SELECT idProducto, nombre, numeroSerie, descripcion, precioVenta, cantidadActual, cantidadMinimaPermitida, esBajoPedido, rutaImagen, paisProcedencia, fabricante, pesoGramos, medidas, idProveedor, tipoProducto FROM productos";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con != null ? con.prepareStatement(sql) : null;
             ResultSet rs = ps != null ? ps.executeQuery() : null) {
            
            if (rs != null) {
                while (rs.next()) {
                    String tipo = rs.getString("tipoProducto");
                    Producto prod;

                    if ("Monitor".equalsIgnoreCase(tipo)) {
                        prod = new Monitor(rs.getString("idProducto"), rs.getString("nombre"), rs.getString("numeroSerie"), rs.getString("descripcion"), rs.getDouble("precioVenta"), rs.getInt("cantidadActual"), rs.getInt("cantidadMinimaPermitida"), rs.getBoolean("esBajoPedido"), rs.getString("rutaImagen"), rs.getString("paisProcedencia"), rs.getString("fabricante"), rs.getDouble("pesoGramos"), rs.getString("medidas"), rs.getString("idProveedor"));
                    } else if ("Teclado".equalsIgnoreCase(tipo)) {
                        prod = new Teclado(rs.getString("idProducto"), rs.getString("nombre"), rs.getString("numeroSerie"), rs.getString("descripcion"), rs.getDouble("precioVenta"), rs.getInt("cantidadActual"), rs.getInt("cantidadMinimaPermitida"), rs.getBoolean("esBajoPedido"), rs.getString("rutaImagen"), rs.getString("paisProcedencia"), rs.getString("fabricante"), rs.getDouble("pesoGramos"), rs.getString("medidas"), rs.getString("idProveedor"));
                    } else {
                        prod = new Producto(rs.getString("idProducto"), rs.getString("nombre"), rs.getString("numeroSerie"), rs.getString("descripcion"), rs.getDouble("precioVenta"), rs.getInt("cantidadActual"), rs.getInt("cantidadMinimaPermitida"), rs.getBoolean("esBajoPedido"), rs.getString("rutaImagen"), rs.getString("paisProcedencia"), rs.getString("fabricante"), rs.getDouble("pesoGramos"), rs.getString("medidas"), rs.getString("idProveedor"), tipo);
                    }
                    lista.add(prod);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // --- NUEVO: MÉTODO PARA INSERTAR NUEVOS PRODUCTOS ---
    public void agregarProducto(Producto p) {
        String sql = "INSERT INTO productos (idProducto, nombre, precioVenta, cantidadActual, tipoProducto) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getIdProducto());
            ps.setString(2, p.getNombre());
            ps.setDouble(3, p.getPrecioVenta());
            ps.setInt(4, p.getCantidadActual());
            ps.setString(5, p.getTipoProducto());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // --- NUEVO: MÉTODO PARA ACTUALIZAR STOCK TRAS VENTA ---
    public void actualizarStock(String idProducto, int nuevaCantidad) {
        String sql = "UPDATE productos SET cantidadActual = ? WHERE idProducto = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, nuevaCantidad);
            ps.setString(2, idProducto);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}