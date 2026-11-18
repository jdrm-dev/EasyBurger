/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.easyburger.vista;

import javax.swing.*;
import java.awt.*;

public class VMain extends JFrame {

    private JPanel panelContenedorPrincipal = new JPanel(new CardLayout());
    private JPanel panelDashboard = new JPanel(new BorderLayout()); // Panel que contendrá el menú lateral y las vistas
    private JPanel panelVistas = new JPanel(new CardLayout()); // Donde cambian las vistas interiores
    
    // Declaramos las vistas como variables de clase para actualizar su diseño después
    private VPedido vistaPedido;
    private VMesa vistaMesa;

    public VMain() {
        setTitle("EasyBurger - Sistema de Gestión");
        setSize(1000, 700); // Un poco más grande para que quepan las tarjetas
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(253, 251, 247));

        // 1. Instanciar la vista de Login
        VLogin loginPanel = new VLogin(this);

        // 2. Construir el Dashboard (Menú Lateral + Vistas)
        construirDashboard();

        // 3. Agregar Login y Dashboard al CardLayout principal
        panelContenedorPrincipal.add(loginPanel, "Login");
        panelContenedorPrincipal.add(panelDashboard, "Dashboard");

        add(panelContenedorPrincipal);
        
        // Iniciar mostrando el login
        ((CardLayout) panelContenedorPrincipal.getLayout()).show(panelContenedorPrincipal, "Login");
    }

    private void construirDashboard() {
        // --- MENÚ SUPERIOR BÁSICO (Para imitar el header oscuro) ---
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.BLACK);
        header.setPreferredSize(new Dimension(1000, 60));
        
        // Logo (Ruta ajustada según tu mensaje)
        ImageIcon logoIcon = new ImageIcon("C:\\Users\\user\\Documents\\EasyBurger\\Frontend\\Easyburger\\home\\imghomne\\logo.png");
        Image scaledImage = logoIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        JLabel lblLogo = new JLabel(new ImageIcon(scaledImage));
        
        JLabel lblTitulo = new JLabel(" MAXIBURGER");
        lblTitulo.setForeground(new Color(255, 184, 0)); // Amarillo de los mockups
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        
        JPanel pnlLogoTitulo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlLogoTitulo.setOpaque(false);
        pnlLogoTitulo.add(lblLogo);
        pnlLogoTitulo.add(lblTitulo);
        header.add(pnlLogoTitulo, BorderLayout.WEST);

        // --- MENÚ LATERAL ---
        JPanel pnlMenu = new JPanel(new GridLayout(6, 1, 5, 10));
        pnlMenu.setBackground(new Color(40, 40, 40));
        pnlMenu.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        pnlMenu.setPreferredSize(new Dimension(200, 0));

        JButton btnUsuarios = crearBotonMenu("Usuarios");
        JButton btnProductos = crearBotonMenu("Productos");
        JButton btnPedidos = crearBotonMenu("Pedidos");
        JButton btnMesas = crearBotonMenu("Mesas");
        JButton btnCalificacion = crearBotonMenu("Calificaciones");
        JButton btnCerrarSesion = crearBotonMenu("Cerrar Sesión");
        btnCerrarSesion.setBackground(new Color(200, 50, 50)); // Rojo para salir

        pnlMenu.add(btnUsuarios);
        pnlMenu.add(btnProductos);
        pnlMenu.add(btnPedidos);
        pnlMenu.add(btnMesas);
        pnlMenu.add(btnCalificacion);
        pnlMenu.add(btnCerrarSesion);

        // --- INICIALIZAR VISTAS INTERIORES ---
        // Mantienes VUsuario, VProducto y VCalificacion como estaban (funcionales)
        panelVistas.add(new VUsuario(), "Usuarios");
        panelVistas.add(new VProducto(), "Productos");
        panelVistas.add(new VCalificacion(), "Calificaciones");
        
        // Instanciamos VPedido y VMesa (las modificaremos después para aplicar la UI)
        vistaPedido = new VPedido();
        vistaMesa = new VMesa();
        panelVistas.add(vistaPedido, "Pedidos");
        panelVistas.add(vistaMesa, "Mesas");

        // --- EVENTOS DEL MENÚ ---
        CardLayout cl = (CardLayout) panelVistas.getLayout();
        btnUsuarios.addActionListener(e -> cl.show(panelVistas, "Usuarios"));
        btnProductos.addActionListener(e -> cl.show(panelVistas, "Productos"));
        btnPedidos.addActionListener(e -> cl.show(panelVistas, "Pedidos"));
        btnMesas.addActionListener(e -> cl.show(panelVistas, "Mesas"));
        btnCalificacion.addActionListener(e -> cl.show(panelVistas, "Calificaciones"));
        
        btnCerrarSesion.addActionListener(e -> {
            // Volver al Login
             ((CardLayout) panelContenedorPrincipal.getLayout()).show(panelContenedorPrincipal, "Login");
        });

        // Ensamblar Dashboard
        panelDashboard.add(header, BorderLayout.NORTH);
        panelDashboard.add(pnlMenu, BorderLayout.WEST);
        panelDashboard.add(panelVistas, BorderLayout.CENTER);
    }

    private JButton crearBotonMenu(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(new Color(255, 184, 0)); // Botones Amarillos del mockup
        btn.setForeground(Color.BLACK);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return btn;
    }

    // Método llamado desde VLogin para pasar al Dashboard
    public void mostrarMenuPrincipal() {
        ((CardLayout) panelContenedorPrincipal.getLayout()).show(panelContenedorPrincipal, "Dashboard");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VMain().setVisible(true));
    }
}