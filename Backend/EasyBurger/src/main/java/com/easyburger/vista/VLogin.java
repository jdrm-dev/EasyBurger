package com.easyburger.vista;

import javax.swing.*;
import java.awt.*;

public class VLogin extends JPanel {

    private JTextField txtIdEmpleado = new JTextField(15);
    private JButton btnIngresar = new JButton("Ingresar");
    private VMain ventanaPrincipal; // Para poder cambiar de panel

    public VLogin(VMain ventanaPrincipal) {
        this.ventanaPrincipal = ventanaPrincipal;
        setLayout(new GridBagLayout()); // Para centrar el contenido
        setBackground(new Color(253, 251, 247)); // Fondo crema

        // Panel de tarjeta central
        JPanel pnlTarjeta = new JPanel();
        pnlTarjeta.setLayout(new BoxLayout(pnlTarjeta, BoxLayout.Y_AXIS));
        pnlTarjeta.setBackground(Color.WHITE);
        pnlTarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
                BorderFactory.createEmptyBorder(40, 60, 40, 60)
        ));

        // Título Superior (Naranja claro)
        JPanel pnlTop = new JPanel();
        pnlTop.setBackground(new Color(255, 230, 204)); // Naranja muy claro
        pnlTop.setMaximumSize(new Dimension(400, 100));
        JLabel lblTitulo = new JLabel("Acceso al sistema");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(40, 40, 40));
        JLabel lblSub = new JLabel("Ingresa con tu numero de empleado para continuar");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSub.setForeground(Color.GRAY);
        pnlTop.add(lblTitulo);
        pnlTop.add(lblSub);

        // Formulario
        JPanel pnlForm = new JPanel(new GridLayout(2, 1, 0, 10));
        pnlForm.setBackground(Color.WHITE);
        JLabel lblId = new JLabel("ID de Empleado");
        lblId.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblId.setIcon(new ImageIcon("C:\\Users\\user\\Documents\\EasyBurger\\Frontend\\Easyburger\\home\\imghomne\\user_icon.png")); // Ajusta la ruta si es necesario
        
        txtIdEmpleado.setPreferredSize(new Dimension(300, 40));
        txtIdEmpleado.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        btnIngresar.setBackground(new Color(240, 101, 25)); // Naranja oscuro
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnIngresar.setFocusPainted(false);
        btnIngresar.setPreferredSize(new Dimension(300, 45));
        
        // Acción del botón Login
        btnIngresar.addActionListener(e -> validarLogin());

        pnlForm.add(lblId);
        pnlForm.add(txtIdEmpleado);

        // Armar la tarjeta
        pnlTarjeta.add(pnlTop);
        pnlTarjeta.add(Box.createVerticalStrut(20));
        pnlTarjeta.add(pnlForm);
        pnlTarjeta.add(Box.createVerticalStrut(20));
        pnlTarjeta.add(btnIngresar);

        add(pnlTarjeta);
    }

    private void validarLogin() {
        String id = txtIdEmpleado.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, ingresa tu ID de empleado.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Aquí podrías agregar la lógica real de base de datos para verificar el empleado
        // Por ahora, simulamos un login exitoso
        if(id.equals("001") || id.equals("admin")) {
            JOptionPane.showMessageDialog(this, "¡Bienvenido!");
            ventanaPrincipal.mostrarMenuPrincipal(); // Método que crearemos en VMain
        } else {
             JOptionPane.showMessageDialog(this, "ID incorrecto.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}