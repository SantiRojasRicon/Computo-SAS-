
package app.view;

import javax.swing.*;
import java.awt.*;
import app.data.BaseDatos;
import app.model.*;
import app.ctrl.VentaController;

@SuppressWarnings("serial")
public class VentanaGerencia extends JInternalFrame {
    
    public VentanaGerencia() {
        setTitle("Panel de Gerencia: Inventario, Ventas y Registro");
        setBounds(100, 100, 650, 450);
        setClosable(true); setMaximizable(true); setResizable(true);
        
        JTabbedPane tabs = new JTabbedPane();

        // --- PESTAÑA 1: INVENTARIO ---
        JTextArea areaInv = new JTextArea();
        areaInv.setEditable(false);
        for (Producto p : BaseDatos.getInstancia().getListaProductos()) {
            areaInv.append("Producto: " + p.getNombre() + " | Stock: " + p.getCantidadActual() + "\n");
        }
        tabs.addTab("Inventario", new JScrollPane(areaInv));

        // --- PESTAÑA 2: HISTORIAL VENTAS ---
        JTextArea areaHist = new JTextArea();
        areaHist.setEditable(false);
        VentaController ctrl = new VentaController();
        for (Venta v : ctrl.getHistorialVentas()) {
            areaHist.append(v.toString() + "\n");
        }
        tabs.addTab("Historial Ventas", new JScrollPane(areaHist));

        // --- PESTAÑA 3: REGISTRO DE PRODUCTOS ---
        JPanel panelRegistro = new JPanel(new GridLayout(6, 2, 10, 10));
        JTextField txtId = new JTextField();
        JTextField txtNombre = new JTextField();
        JTextField txtPrecio = new JTextField();
        JTextField txtStock = new JTextField();
        JTextField txtTipo = new JTextField();
        JButton btnGuardar = new JButton("Guardar Producto en BD");

        panelRegistro.add(new JLabel("ID Producto:")); panelRegistro.add(txtId);
        panelRegistro.add(new JLabel("Nombre:")); panelRegistro.add(txtNombre);
        panelRegistro.add(new JLabel("Precio:")); panelRegistro.add(txtPrecio);
        panelRegistro.add(new JLabel("Stock Inicial:")); panelRegistro.add(txtStock);
        panelRegistro.add(new JLabel("Tipo (Monitor/Teclado/Otro):")); panelRegistro.add(txtTipo);
        panelRegistro.add(btnGuardar);

        btnGuardar.addActionListener(e -> {
            try {
                Producto nuevo = new Producto(
                    txtId.getText(), txtNombre.getText(), "SN-000", "Desc",
                    Double.parseDouble(txtPrecio.getText()), Integer.parseInt(txtStock.getText()),
                    0, false, "", "", "", 0, "", "", txtTipo.getText()
                );
                BaseDatos.getInstancia().agregarProducto(nuevo);
                JOptionPane.showMessageDialog(this, "Producto registrado correctamente en la base de datos.");
                // Limpiar
                txtId.setText(""); txtNombre.setText(""); txtPrecio.setText(""); txtStock.setText(""); txtTipo.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: Verifica los datos ingresados.");
            }
        });
        tabs.addTab("Registrar Producto", panelRegistro);

        getContentPane().add(tabs);
    }
}
