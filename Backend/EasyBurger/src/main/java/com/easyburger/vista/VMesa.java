package com.easyburger.vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class VMesa extends JPanel {

    public VMesa() {
        setLayout(new BorderLayout(20, 20));
        setBackground(new Color(253, 251, 247));
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel lblTitulo = new JLabel("Selección de Mesa");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(new Color(40, 40, 40));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel pnlGrid = new JPanel(new GridLayout(0, 4, 15, 15));
        pnlGrid.setBackground(new Color(253, 251, 247));

        for (int i = 1; i <= 10; i++) {
            boolean disponibleInicial = (i != 6); // La 6 inicia ocupada como en el mockup
            pnlGrid.add(crearTarjetaMesa("Mesa " + i, disponibleInicial));
        }

        JScrollPane scroll = new JScrollPane(pnlGrid);
        scroll.setBorder(null);
        add(scroll, BorderLayout.CENTER);
    }

    private JPanel crearTarjetaMesa(String nombre, boolean disponibleInicial) {
        JPanel pnlTarjeta = new JPanel(new BorderLayout());
        boolean[] estaDisponible = {disponibleInicial}; // Array para poder modificarlo en el evento clic

        pnlTarjeta.setBackground(estaDisponible[0] ? Color.WHITE : new Color(225, 225, 230));
        pnlTarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        pnlTarjeta.setPreferredSize(new Dimension(180, 90));
        pnlTarjeta.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel lblNombre = new JLabel(nombre);
        lblNombre.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JLabel lblEstado = new JLabel(estaDisponible[0] ? "DISPONIBLE" : "OCUPADA");
        lblEstado.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblEstado.setForeground(estaDisponible[0] ? new Color(0, 180, 120) : Color.GRAY);
        lblEstado.setHorizontalAlignment(SwingConstants.RIGHT);

        pnlTarjeta.add(lblNombre, BorderLayout.NORTH);
        pnlTarjeta.add(lblEstado, BorderLayout.SOUTH);

        // Evento interactivo para cambiar de estado al hacer clic
        pnlTarjeta.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                estaDisponible[0] = !estaDisponible[0]; // Alternar estado
                lblEstado.setText(estaDisponible[0] ? "DISPONIBLE" : "OCUPADA");
                lblEstado.setForeground(estaDisponible[0] ? new Color(0, 180, 120) : Color.GRAY);
                pnlTarjeta.setBackground(estaDisponible[0] ? Color.WHITE : new Color(225, 225, 230));
            }
        });

        return pnlTarjeta;
    }
}