package com.easyburger.vista;

import com.easyburger.controlador.UsuarioController;
import com.easyburger.modelo.Usuario;
import javax.swing.*;

public class VUsuario extends JPanel {

    private JComboBox<String> cbxTipoDoc = new JComboBox<>(new String[]{"CC", "CE", "TI", "PP", "NIT"});
    private JTextField txtDocumento = new JTextField();
    private JTextField txtNombres = new JTextField();
    private JTextField txtApellidos = new JTextField();
    private JTextField txtCorreo = new JTextField();
    private JTextField txtCelular = new JTextField();
    private JPasswordField txtContrasena = new JPasswordField();
    private JTextField txtDireccion = new JTextField();
    private JButton btnGuardar = new JButton("Registrar Usuario");

    private UsuarioController usuarioController = new UsuarioController();

    public VUsuario() {
        String[] labels = {
            "Tipo Documento:", "No. Documento:", "Nombres:", 
            "Apellidos:", "Correo Electrónico:", "Celular:", 
            "Contraseña:", "Dirección:"
        };

        JComponent[] fields = {
            cbxTipoDoc, txtDocumento, txtNombres, 
            txtApellidos, txtCorreo, txtCelular, 
            txtContrasena, txtDireccion
        };

        setLayout(new java.awt.BorderLayout());
        add(new VBasePanel("Registro de Usuarios", labels, fields, btnGuardar));

        btnGuardar.addActionListener(e -> guardarUsuario());
    }

    private void guardarUsuario() {
        if (txtDocumento.getText().trim().isEmpty() || txtNombres.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor complete los campos obligatorios.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Usuario u = new Usuario();
            u.setTipoDocumento(cbxTipoDoc.getSelectedItem().toString());
            u.setNumeroDocumento(txtDocumento.getText().trim());
            u.setNombres(txtNombres.getText().trim());
            u.setApellidos(txtApellidos.getText().trim());
            u.setCorreo(txtCorreo.getText().trim());
            u.setCelular(txtCelular.getText().trim());
            u.setContrasena(new String(txtContrasena.getPassword()));
            u.setRol("Cliente");
            u.setDireccion(txtDireccion.getText().trim());

            if (usuarioController.guardar(u)) {
                JOptionPane.showMessageDialog(this, "¡Usuario guardado con éxito!");
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al guardar en MySQL.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error de datos: " + ex.getMessage());
        }
    }

    private void limpiarCampos() {
        txtDocumento.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtCorreo.setText("");
        txtCelular.setText("");
        txtContrasena.setText("");
        txtDireccion.setText("");
    }
}