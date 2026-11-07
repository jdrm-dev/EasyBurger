package com.easyburger.vista;

import javax.swing.*;
import java.awt.*;

public class VPedido extends JPanel {

    private JLabel lblTotal;
    private double subtotal = 0.0;

    public VPedido() {
        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(253, 251, 247));
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel lblTitulo = new JLabel("Tomar Pedido");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel pnlListaProductos = new JPanel();
        pnlListaProductos.setLayout(new BoxLayout(pnlListaProductos, BoxLayout.Y_AXIS));
        pnlListaProductos.setBackground(new Color(253, 251, 247));

        pnlListaProductos.add(crearFilaProducto("Classic Burger", 15900));
        pnlListaProductos.add(Box.createVerticalStrut(10));
        pnlListaProductos.add(crearFilaProducto("Double Cheese", 18500));
        pnlListaProductos.add(Box.createVerticalStrut(10));
        pnlListaProductos.add(crearFilaProducto("Crispy Chicken", 16900));
        pnlListaProductos.add(Box.createVerticalStrut(10));
        pnlListaProductos.add(crearFilaProducto("Combo BBQ", 22500));

        JScrollPane scroll = new JScrollPane(pnlListaProductos);
        scroll.setBorder(null);
        add(scroll, BorderLayout.CENTER);

        JPanel pnlBottom = new JPanel(new BorderLayout());
        pnlBottom.setBackground(Color.WHITE);
        pnlBottom.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        lblTotal = new JLabel("Subtotal: $0");
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 18));
        
        JButton btnConfirmar = new JButton("Confirmar Pedido");
        btnConfirmar.setBackground(new Color(240, 101, 25));
        btnConfirmar.setForeground(Color.WHITE);
        btnConfirmar.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnConfirmar.setPreferredSize(new Dimension(250, 45));
        
        btnConfirmar.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Pedido enviado. Total: " + lblTotal.getText());
        });

        pnlBottom.add(lblTotal, BorderLayout.WEST);
        pnlBottom.add(btnConfirmar, BorderLayout.EAST);
        add(pnlBottom, BorderLayout.SOUTH);
    }

    private JPanel crearFilaProducto(String nombre, double precio) {
        JPanel pnlFila = new JPanel(new BorderLayout());
        pnlFila.setBackground(Color.WHITE);
        pnlFila.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230)),
                BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));
        pnlFila.setMaximumSize(new Dimension(800, 80));

        JPanel pnlTextos = new JPanel(new GridLayout(2, 1));
        pnlTextos.setOpaque(false);
        JLabel lblNombre = new JLabel(nombre);
        lblNombre.setFont(new Font("Segoe UI", Font.BOLD, 16));
        JLabel lblPrecio = new JLabel("$" + String.format("%,.0f", precio));
        lblPrecio.setForeground(new Color(240, 101, 25));
        pnlTextos.add(lblNombre);
        pnlTextos.add(lblPrecio);

        // Controles de Sumar y Restar
        JPanel pnlControles = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        pnlControles.setOpaque(false);
        
        int[] cantidad = {0};
        JLabel lblCantidad = new JLabel("0");
        lblCantidad.setFont(new Font("Segoe UI", Font.BOLD, 16));
        
        JButton btnMenos = new JButton("-");
        btnMenos.setBackground(Color.LIGHT_GRAY);
        btnMenos.setEnabled(false); // Deshabilitado en 0
        
        JButton btnMas = new JButton("+");
        btnMas.setBackground(new Color(240, 101, 25));
        btnMas.setForeground(Color.WHITE);

        btnMas.addActionListener(e -> {
            cantidad[0]++;
            lblCantidad.setText(String.valueOf(cantidad[0]));
            subtotal += precio;
            lblTotal.setText("Subtotal: $" + String.format("%,.0f", subtotal));
            btnMenos.setEnabled(true);
        });

        btnMenos.addActionListener(e -> {
            if (cantidad[0] > 0) {
                cantidad[0]--;
                lblCantidad.setText(String.valueOf(cantidad[0]));
                subtotal -= precio;
                lblTotal.setText("Subtotal: $" + String.format("%,.0f", subtotal));
                if (cantidad[0] == 0) btnMenos.setEnabled(false);
            }
        });

        pnlControles.add(btnMenos);
        pnlControles.add(lblCantidad);
        pnlControles.add(btnMas);

        pnlFila.add(pnlTextos, BorderLayout.CENTER);
        pnlFila.add(pnlControles, BorderLayout.EAST);

        return pnlFila;
    }
}