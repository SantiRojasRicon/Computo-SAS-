
package app.view;

import javax.swing.*;
import java.awt.*;

@SuppressWarnings("serial")
public class VentanaPrincipal extends JFrame {
    private JDesktopPane escritorio;

    public VentanaPrincipal() {
        setTitle("Sistema de Información y Gestión Corporativa - CÓMPUTO S.A.S.");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 900, 600);
        
        escritorio = new JDesktopPane();
        setContentPane(escritorio);
        
        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);
        
        JMenu menuTrans = new JMenu("Transacciones");
        menuBar.add(menuTrans);
        JMenuItem itemVenta = new JMenuItem("Módulo de Transacciones");
        itemVenta.addActionListener(e -> {
            VentanaVentasWB v = new VentanaVentasWB();
            escritorio.add(v);
            v.setVisible(true);
        });
        menuTrans.add(itemVenta);
        
        JMenu menuAdmin = new JMenu("Administración y Gerencia");
        menuBar.add(menuAdmin);
        JMenuItem itemAdmin = new JMenuItem("Acceder al Panel Admin");
        itemAdmin.addActionListener(e -> validarAccesoAdmin());
        menuAdmin.add(itemAdmin);
    }

    private void validarAccesoAdmin() {
        JPasswordField pwd = new JPasswordField(10);
        int action = JOptionPane.showConfirmDialog(this, pwd, "Ingrese clave de administrador:", JOptionPane.OK_CANCEL_OPTION);
        if (action == JOptionPane.OK_OPTION) {
            String clave = new String(pwd.getPassword());
            if (clave.equals("admin123")) {
                VentanaGerencia vGerencia = new VentanaGerencia();
                escritorio.add(vGerencia);
                vGerencia.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Clave incorrecta.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
     