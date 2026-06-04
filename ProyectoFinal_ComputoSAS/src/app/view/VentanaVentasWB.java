
package app.view;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import app.ctrl.VentaController;
import app.model.*;
import app.data.BaseDatos; // Import necesario para actualizar la BD

@SuppressWarnings("serial")
public class VentanaVentasWB extends JInternalFrame {
    private JTextField txtIdCliente, txtCantidad;
    private JComboBox<Producto> cbProducto;
    private JTextArea areaDocumentos;
    private VentaController ctrlVenta = new VentaController();
    
    private ArrayList<Producto> carritoProductos = new ArrayList<>();
    private ArrayList<Integer> carritoCantidades = new ArrayList<>();
    private double totalAcumulado = 0;

    public VentanaVentasWB() {
        setTitle("Módulo de Transacciones - CÓMPUTO S.A.S.");
        setBounds(50, 50, 650, 500);
        setClosable(true); setMaximizable(true); setIconifiable(true); setResizable(true);
        getContentPane().setLayout(null);

        // --- UI components ---
        getContentPane().add(new JLabel("ID Cliente:")).setBounds(20, 20, 80, 20);
        txtIdCliente = new JTextField();
        txtIdCliente.setBounds(100, 20, 120, 20);
        getContentPane().add(txtIdCliente);

        getContentPane().add(new JLabel("Componente:")).setBounds(20, 50, 80, 20);
        cbProducto = new JComboBox<>();
        cbProducto.setBounds(100, 50, 200, 20);
        cbProducto.setRenderer(new DefaultListCellRenderer() {
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Producto) setText(((Producto) value).getNombre());
                return this;
            }
        });
        for (Producto p : ctrlVenta.obtenerProductosDisponibles()) cbProducto.addItem(p);
        getContentPane().add(cbProducto);

        getContentPane().add(new JLabel("Cantidad:")).setBounds(310, 50, 60, 20);
        txtCantidad = new JTextField("1");
        txtCantidad.setBounds(370, 50, 50, 20);
        getContentPane().add(txtCantidad);

        areaDocumentos = new JTextArea();
        areaDocumentos.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(areaDocumentos);
        scroll.setBounds(20, 90, 600, 230);
        scroll.setBorder(BorderFactory.createTitledBorder("Visor de Documentos"));
        getContentPane().add(scroll);

        // --- BOTONES ---
        JButton btnAnadir = new JButton("Añadir al Carrito");
        btnAnadir.setBounds(50, 340, 160, 30);
        btnAnadir.addActionListener(e -> {
            Producto p = (Producto) cbProducto.getSelectedItem();
            int cant = Integer.parseInt(txtCantidad.getText());
            carritoProductos.add(p);
            carritoCantidades.add(cant);
            totalAcumulado += (p.getPrecioVenta() * cant);
            areaDocumentos.append(String.format("Añadido: %-20s | Cant: %d | Sub: $%,.2f\n", p.getNombre(), cant, (p.getPrecioVenta() * cant)));
        });
        getContentPane().add(btnAnadir);

        JButton btnProcesar = new JButton("Procesar Venta y Pago");
        btnProcesar.setBounds(220, 340, 180, 30);
        btnProcesar.addActionListener(e -> {
            if (carritoProductos.isEmpty()) return;
            
            String metodo = (String) JOptionPane.showInputDialog(this, "Seleccione pago:", "Pasarela", JOptionPane.QUESTION_MESSAGE, null, 
                            new String[]{"Efectivo", "Tarjeta Débito", "Tarjeta Crédito"}, "Efectivo");
            
            if (metodo != null) {
                // 1. Procesar venta (guarda historial y descuenta en memoria)
                Venta v = ctrlVenta.procesarNuevaVenta(txtIdCliente.getText(), carritoProductos, carritoCantidades);
                
                // 2. Persistir descuento en BaseDatos (Neon)
                for (int i = 0; i < carritoProductos.size(); i++) {
                    Producto p = carritoProductos.get(i);
                    BaseDatos.getInstancia().actualizarStock(p.getIdProducto(), p.getCantidadActual());
                }
                
                double iva = totalAcumulado * 0.19;
                areaDocumentos.append("\nID VENTA: " + v.getIdVenta() + "\nMETODO: " + metodo + 
                                    String.format("\nTOTAL: $%,.2f | IVA: $%,.2f | GRAN TOTAL: $%,.2f\n", totalAcumulado, iva, (totalAcumulado+iva)));
                
                carritoProductos.clear(); carritoCantidades.clear(); totalAcumulado = 0;
            }
        });
        getContentPane().add(btnProcesar);

        JButton btnLimpiar = new JButton("Nueva Transacción");
        btnLimpiar.setBounds(410, 340, 160, 30);
        btnLimpiar.addActionListener(e -> { areaDocumentos.setText(""); txtIdCliente.setText(""); totalAcumulado = 0; carritoProductos.clear(); });
        getContentPane().add(btnLimpiar);
    }
}
