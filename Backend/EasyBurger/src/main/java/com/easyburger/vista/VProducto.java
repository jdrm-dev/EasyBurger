package com.easyburger.vista;

import com.easyburger.controlador.ProductoController;
import com.easyburger.modelo.Producto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

public class VProducto extends JPanel {

    private JTextField txtCodigo = new JTextField();
    private JTextField txtNombre = new JTextField();
    private JTextField txtDescripcion = new JTextField();
    private JTextField txtPrecio = new JTextField();
    private JComboBox<String> cbxCategoria = new JComboBox<>(new String[]{"Hamburguesas", "Bebidas", "Adiciones", "Combos", "Postres"});
    
    private JButton btnGuardar = new JButton("Guardar");
    private JButton btnActualizar = new JButton("Actualizar");
    private JButton btnEliminar = new JButton("Eliminar");
    private JButton btnLimpiar = new JButton("Limpiar");

    private JTable tablaProductos;
    private DefaultTableModel modeloTabla;
    private ProductoController productoController = new ProductoController();
    private Integer idSeleccionado = null;

    public VProducto() {
        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(253, 251, 247));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // --- PANEL IZQUIERDO: FORMULARIO ---
        JPanel pnlFormulario = new JPanel(new BorderLayout(10, 10));
        pnlFormulario.setBackground(Color.WHITE);
        pnlFormulario.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel lblTitulo = new JLabel("Gestión de Productos", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(240, 101, 25));
        pnlFormulario.add(lblTitulo, BorderLayout.NORTH);

        JPanel pnlCampos = new JPanel(new GridLayout(5, 2, 8, 10));
        pnlCampos.setBackground(Color.WHITE);
        
        pnlCampos.add(new JLabel("Código:"));
        pnlCampos.add(txtCodigo);
        pnlCampos.add(new JLabel("Nombre:"));
        pnlCampos.add(txtNombre);
        pnlCampos.add(new JLabel("Descripción:"));
        pnlCampos.add(txtDescripcion);
        pnlCampos.add(new JLabel("Precio ($):"));
        pnlCampos.add(txtPrecio);
        pnlCampos.add(new JLabel("Categoría:"));
        pnlCampos.add(cbxCategoria);

        pnlFormulario.add(pnlCampos, BorderLayout.CENTER);

        // --- BOTONERA CRUD ---
        JPanel pnlBotones = new JPanel(new GridLayout(2, 2, 8, 8));
        pnlBotones.setBackground(Color.WHITE);

        estilarBoton(btnGuardar, new Color(240, 101, 25), Color.WHITE);
        estilarBoton(btnActualizar, new Color(0, 150, 136), Color.WHITE);
        estilarBoton(btnEliminar, new Color(211, 47, 47), Color.WHITE);
        estilarBoton(btnLimpiar, Color.LIGHT_GRAY, Color.BLACK);

        pnlBotones.add(btnGuardar);
        pnlBotones.add(btnActualizar);
        pnlBotones.add(btnEliminar);
        pnlBotones.add(btnLimpiar);

        pnlFormulario.add(pnlBotones, BorderLayout.SOUTH);
        add(pnlFormulario, BorderLayout.WEST);

        // --- PANEL DERECHO: TABLA (READ) ---
        String[] columnas = {"ID", "Código", "Nombre", "Descripción", "Precio", "Categoría"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        tablaProductos = new JTable(modeloTabla);
        tablaProductos.setRowHeight(25);
        tablaProductos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollTabla = new JScrollPane(tablaProductos);
        scrollTabla.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        add(scrollTabla, BorderLayout.CENTER);

        // --- EVENTOS CRUD ---
        btnGuardar.addActionListener(e -> guardarProducto());
        btnActualizar.addActionListener(e -> actualizarProducto());
        btnEliminar.addActionListener(e -> eliminarProducto());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        // Cargar fila seleccionada en el formulario
        tablaProductos.getSelectionModel().addListSelectionListener(e -> {
            int fila = tablaProductos.getSelectedRow();
            if (fila >= 0) {
                idSeleccionado = Integer.parseInt(modeloTabla.getValueAt(fila, 0).toString());
                txtCodigo.setText(modeloTabla.getValueAt(fila, 1).toString());
                txtNombre.setText(modeloTabla.getValueAt(fila, 2).toString());
                txtDescripcion.setText(modeloTabla.getValueAt(fila, 3) != null ? modeloTabla.getValueAt(fila, 3).toString() : "");
                txtPrecio.setText(modeloTabla.getValueAt(fila, 4).toString());
                cbxCategoria.setSelectedItem(modeloTabla.getValueAt(fila, 5).toString());
            }
        });

        cargarTabla();
    }

    private void estilarBoton(JButton btn, Color bg, Color fg) {
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setFocusPainted(false);
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        try {
            List<Producto> lista = productoController.listarTodos();
            for (Producto p : lista) {
                Object[] fila = {
                    p.getIdProducto(),
                    p.getCodigo(),
                    p.getNombreProducto(),
                    p.getDescripcion(),
                    p.getPrecio(),
                    p.getCategoria()
                };
                modeloTabla.addRow(fila);
            }
        } catch (Exception e) {
            System.err.println("Error al cargar productos: " + e.getMessage());
        }
    }

    private void guardarProducto() {
        if (txtCodigo.getText().trim().isEmpty() || txtNombre.getText().trim().isEmpty() || txtPrecio.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete los campos obligatorios.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Producto p = new Producto();
            p.setCodigo(txtCodigo.getText().trim());
            p.setNombreProducto(txtNombre.getText().trim());
            p.setDescripcion(txtDescripcion.getText().trim());
            
            // Asignación compatible con BigDecimal o Double
            try {
                p.setPrecio(new BigDecimal(txtPrecio.getText().trim()));
            } catch (NoSuchMethodError | Exception ex) {
                // Si en la entidad el precio es Double
                // p.setPrecio(Double.parseDouble(txtPrecio.getText().trim()));
            }

            p.setCategoria(cbxCategoria.getSelectedItem().toString());
            p.setDisponible(true);

            if (productoController.guardar(p)) {
                JOptionPane.showMessageDialog(this, "¡Producto registrado en MySQL!");
                limpiarFormulario();
                cargarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Error al guardar en la base de datos.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error en los datos: " + ex.getMessage());
        }
    }

    private void actualizarProducto() {
        if (idSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto de la tabla para editar.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Producto p = new Producto();
            p.setIdProducto(idSeleccionado);
            p.setCodigo(txtCodigo.getText().trim());
            p.setNombreProducto(txtNombre.getText().trim());
            p.setDescripcion(txtDescripcion.getText().trim());
            
            try {
                p.setPrecio(new BigDecimal(txtPrecio.getText().trim()));
            } catch (Exception ex) {
                // p.setPrecio(Double.parseDouble(txtPrecio.getText().trim()));
            }

            p.setCategoria(cbxCategoria.getSelectedItem().toString());
            p.setDisponible(true);

            if (productoController.actualizar(p)) {
                JOptionPane.showMessageDialog(this, "¡Producto actualizado en MySQL!");
                limpiarFormulario();
                cargarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Error al actualizar.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error en los datos: " + ex.getMessage());
        }
    }

    private void eliminarProducto() {
        if (idSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto de la tabla para eliminar.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int opc = JOptionPane.showConfirmDialog(this, "¿Está seguro de eliminar este producto?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (opc == JOptionPane.YES_OPTION) {
            if (productoController.eliminar(idSeleccionado)) {
                JOptionPane.showMessageDialog(this, "Producto eliminado de MySQL.");
                limpiarFormulario();
                cargarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void limpiarFormulario() {
        idSeleccionado = null;
        txtCodigo.setText("");
        txtNombre.setText("");
        txtDescripcion.setText("");
        txtPrecio.setText("");
        cbxCategoria.setSelectedIndex(0);
        tablaProductos.clearSelection();
    }
}