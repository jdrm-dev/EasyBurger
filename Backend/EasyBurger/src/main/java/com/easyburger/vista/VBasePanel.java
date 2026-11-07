/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.easyburger.vista;

import javax.swing.*;
import java.awt.*;

public class VBasePanel extends JPanel {

    public VBasePanel(String titulo, String[] etiquetas, JComponent[] campos, JButton btnGuardar) {
        setLayout(new GridBagLayout()); // Centra la tarjeta en la pantalla
        setBackground(new Color(253, 251, 247)); // Fondo crema

        JPanel pnlTarjeta = new JPanel(new BorderLayout(15, 20));
        pnlTarjeta.setBackground(Color.WHITE);
        pnlTarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
                BorderFactory.createEmptyBorder(40, 50, 40, 50)
        ));

        JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(40, 40, 40));
        pnlTarjeta.add(lblTitulo, BorderLayout.NORTH);

        JPanel pnlForm = new JPanel(new GridLayout(etiquetas.length, 2, 15, 15));
        pnlForm.setBackground(Color.WHITE);

        for (int i = 0; i < etiquetas.length; i++) {
            JLabel lbl = new JLabel(etiquetas[i]);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
            
            if(campos[i] instanceof JTextField) {
                campos[i].setPreferredSize(new Dimension(220, 35));
            }
            pnlForm.add(lbl);
            pnlForm.add(campos[i]);
        }

        pnlTarjeta.add(pnlForm, BorderLayout.CENTER);

        btnGuardar.setBackground(new Color(240, 101, 25));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnGuardar.setFocusPainted(false);
        btnGuardar.setPreferredSize(new Dimension(0, 45));
        pnlTarjeta.add(btnGuardar, BorderLayout.SOUTH);

        add(pnlTarjeta);
    }
}