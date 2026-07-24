package com.biblioteca.vista;

import com.biblioteca.dao.UsuarioDAO;
import com.biblioteca.modelo.Docente;
import com.biblioteca.modelo.Estudiante;
import com.biblioteca.modelo.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class PanelUsuarios extends JPanel {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    private final JComboBox<String> comboTipo = new JComboBox<>(new String[]{"ESTUDIANTE", "DOCENTE"});
    private final JTextField txtCodigo = new JTextField();
    private final JTextField txtNombre = new JTextField();
    private final JTextField txtEmail = new JTextField();
    private final JLabel lblExtra = new JLabel("Carrera:");
    private final JTextField txtExtra = new JTextField();

    private final DefaultTableModel modeloTabla = new DefaultTableModel(
            new Object[]{"ID", "Rol", "Código", "Nombre", "Email", "Detalle"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tabla = new JTable(modeloTabla);

    public PanelUsuarios() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(construirFormulario(), BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(construirBotones(), BorderLayout.SOUTH);

        comboTipo.addActionListener(e ->
                lblExtra.setText("ESTUDIANTE".equals(comboTipo.getSelectedItem()) ? "Carrera:" : "Departamento:"));

        refrescarTabla();
    }

    private JPanel construirFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Datos del usuario"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.fill = GridBagConstraints.HORIZONTAL;

        int fila = 0;
        c.gridx = 0; c.gridy = fila; panel.add(new JLabel("Tipo:"), c);
        c.gridx = 1; panel.add(comboTipo, c);
        fila++;
        c.gridx = 0; c.gridy = fila; panel.add(new JLabel("Código:"), c);
        c.gridx = 1; panel.add(txtCodigo, c);
        fila++;
        c.gridx = 0; c.gridy = fila; panel.add(new JLabel("Nombre:"), c);
        c.gridx = 1; panel.add(txtNombre, c);
        fila++;
        c.gridx = 0; c.gridy = fila; panel.add(new JLabel("Email:"), c);
        c.gridx = 1; panel.add(txtEmail, c);
        fila++;
        c.gridx = 0; c.gridy = fila; panel.add(lblExtra, c);
        c.gridx = 1; panel.add(txtExtra, c);

        return panel;
    }

    private JPanel construirBotones() {
        JPanel panel = new JPanel();
        JButton btnAgregar = new JButton("Agregar");
        JButton btnEliminar = new JButton("Eliminar seleccionado");
        JButton btnRefrescar = new JButton("Refrescar");
        JButton btnLimpiar = new JButton("Limpiar formulario");

        btnAgregar.addActionListener(this::agregarUsuario);
        btnEliminar.addActionListener(this::eliminarUsuario);
        btnRefrescar.addActionListener(e -> refrescarTabla());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        panel.add(btnAgregar);
        panel.add(btnEliminar);
        panel.add(btnRefrescar);
        panel.add(btnLimpiar);
        return panel;
    }

    private void agregarUsuario(ActionEvent e) {
        String tipo = (String) comboTipo.getSelectedItem();
        String codigo = txtCodigo.getText().trim();
        String nombre = txtNombre.getText().trim();
        String email = txtEmail.getText().trim();
        String extra = txtExtra.getText().trim();

        if (codigo.isEmpty() || nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Código y nombre son obligatorios.");
            return;
        }

        Usuario usuario = "ESTUDIANTE".equals(tipo)
                ? new Estudiante(0, codigo, nombre, email, extra)
                : new Docente(0, codigo, nombre, email, extra);

        boolean ok = usuarioDAO.insertar(usuario);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Usuario registrado correctamente.");
            limpiarFormulario();
            refrescarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo registrar el usuario. Revisa la conexión a la BD.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarUsuario(ActionEvent e) {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un usuario de la tabla.");
            return;
        }
        int id = (int) modeloTabla.getValueAt(fila, 0);
        int confirmar = JOptionPane.showConfirmDialog(this, "¿Eliminar el usuario seleccionado?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirmar == JOptionPane.YES_OPTION) {
            boolean ok = usuarioDAO.eliminar(id);
            if (ok) refrescarTabla();
            else JOptionPane.showMessageDialog(this, "No se pudo eliminar (puede tener préstamos asociados).",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarFormulario() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtEmail.setText("");
        txtExtra.setText("");
        tabla.clearSelection();
    }

    public void refrescarTabla() {
        modeloTabla.setRowCount(0);
        List<Usuario> usuarios = usuarioDAO.listarTodos();
        for (Usuario u : usuarios) {
            String detalle = u instanceof Estudiante ? ((Estudiante) u).getCarrera() : ((Docente) u).getDepartamento();
            modeloTabla.addRow(new Object[]{u.getId(), u.obtenerRol(), u.getCodigo(), u.getNombre(), u.getEmail(), detalle});
        }
    }
}
