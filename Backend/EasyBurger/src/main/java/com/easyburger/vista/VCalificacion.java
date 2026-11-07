package com.easyburger.vista;

import javax.swing.*;
import java.awt.*;

public class VCalificacion extends JPanel {

    public VCalificacion() {
        setLayout(new GridBagLayout());
        setBackground(new Color(253, 251, 247));

        JPanel pnlTarjeta = new JPanel();
        pnlTarjeta.setLayout(new BoxLayout(pnlTarjeta, BoxLayout.Y_AXIS));
        pnlTarjeta.setBackground(Color.WHITE);
        pnlTarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));

        JLabel lblTitulo = new JLabel("¿Cómo fue tu experiencia?");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(new Color(240, 101, 25));
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblSub = new JLabel("Califica tu pedido reciente para ayudarnos a mejorar.");
        lblSub.setForeground(Color.GRAY);
        lblSub.setAlignmentX(Component.CENTER_ALIGNMENT);

        pnlTarjeta.add(lblTitulo);
        pnlTarjeta.add(Box.createVerticalStrut(5));
        pnlTarjeta.add(lblSub);
        pnlTarjeta.add(Box.createVerticalStrut(25));

        pnlTarjeta.add(crearFila("¿Recomendarías MaxiBurger?"));
        pnlTarjeta.add(Box.createVerticalStrut(10));
        pnlTarjeta.add(crearFila("Calidad de la comida"));
        pnlTarjeta.add(Box.createVerticalStrut(10));
        pnlTarjeta.add(crearFila("Tiempo de entrega"));

        pnlTarjeta.add(Box.createVerticalStrut(20));
        
        JLabel lblComentario = new JLabel("Comentarios Adicionales (Opcional)");
        lblComentario.setFont(new Font("Segoe UI", Font.BOLD, 12));
        pnlTarjeta.add(lblComentario);
        
        JTextArea txtComentarios = new JTextArea(4, 30);
        txtComentarios.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        pnlTarjeta.add(Box.createVerticalStrut(5));
        pnlTarjeta.add(txtComentarios);
        
        pnlTarjeta.add(Box.createVerticalStrut(20));
        
        JButton btnEnviar = new JButton("Enviar Calificación");
        btnEnviar.setBackground(new Color(240, 101, 25));
        btnEnviar.setForeground(Color.WHITE);
        btnEnviar.setFocusPainted(false);
        btnEnviar.setAlignmentX(Component.RIGHT_ALIGNMENT);
        pnlTarjeta.add(btnEnviar);
        
        add(pnlTarjeta);
    }
    
    private JPanel crearFila(String texto) {
        JPanel pnl = new JPanel(new BorderLayout());
        pnl.setBackground(new Color(253, 246, 238));
        pnl.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        pnl.setMaximumSize(new Dimension(450, 45));
        
        JLabel lbl = new JLabel(texto);
        JComboBox<String> cbxEstrellas = new JComboBox<>(new String[]{"5 Estrellas", "4 Estrellas", "3 Estrellas", "2 Estrellas", "1 Estrella"});
        
        pnl.add(lbl, BorderLayout.WEST);
        pnl.add(cbxEstrellas, BorderLayout.EAST);
        return pnl;
    }
}