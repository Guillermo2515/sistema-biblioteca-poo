package com.biblioteca.vista;

import com.biblioteca.modelo.Material;
import com.biblioteca.modelo.Prestamo;
import com.biblioteca.modelo.Usuario;
import com.biblioteca.servicio.BibliotecaService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class PanelPrestamos extends JPanel {

    private final BibliotecaService servicio = new BibliotecaService();

    private final JComboBox<Material> comboMaterial = new JComboBox<>();
    private final JComboBox<Usuario> comboUsuario = new JComboBox<>();

    private final DefaultTableModel modeloTabla = new DefaultTableModel(
            new Object[]{"ID", "Usuario", "Material", "F. Préstamo", "F. Vencimiento", "Estado"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tabla = new JTable(modeloTabla);

    public PanelPrestamos() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(construirFormulario(), BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(construirBotones(), BorderLayout.SOUTH);

        refrescarCombos();
        refrescarTabla();
    }

    private JPanel construirFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Nuevo préstamo"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.fill = GridBagConstraints.HORIZONTAL;

        c.gridx = 0; c.gridy = 0; panel.add(new JLabel("Material:"), c);
        c.gridx = 1; c.weightx = 1; panel.add(comboMaterial, c);
        c.gridx = 0; c.gridy = 1; c.weightx = 0; panel.add(new JLabel("Usuario:"), c);
        c.gridx = 1; c.weightx = 1; panel.add(comboUsuario, c);

        return panel;
    }

    private JPanel construirBotones() {
        JPanel panel = new JPanel();
        JButton btnPrestar = new JButton("Registrar préstamo");
        JButton btnDevolver = new JButton("Registrar devolución (seleccionado)");
        JButton btnRefrescar = new JButton("Refrescar todo");

        btnPrestar.addActionListener(this::registrarPrestamo);
        btnDevolver.addActionListener(this::registrarDevolucion);
        btnRefrescar.addActionListener(e -> { refrescarCombos(); refrescarTabla(); });

        panel.add(btnPrestar);
        panel.add(btnDevolver);
        panel.add(btnRefrescar);
        return panel;
    }

    private void registrarPrestamo(ActionEvent e) {
        Material material = (Material) comboMaterial.getSelectedItem();
        Usuario usuario = (Usuario) comboUsuario.getSelectedItem();
        if (material == null || usuario == null) {
            JOptionPane.showMessageDialog(this, "Registra primero materiales y usuarios.");
            return;
        }
        String resultado = servicio.registrarPrestamo(material.getId(), usuario.getId());
        JOptionPane.showMessageDialog(this, resultado);
        refrescarCombos();
        refrescarTabla();
    }

    private void registrarDevolucion(ActionEvent e) {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un préstamo de la tabla.");
            return;
        }
        int idPrestamo = (int) modeloTabla.getValueAt(fila, 0);
        String resultado = servicio.registrarDevolucion(idPrestamo);
        JOptionPane.showMessageDialog(this, resultado);
        refrescarCombos();
        refrescarTabla();
    }

    public void refrescarCombos() {
        comboMaterial.removeAllItems();
        for (Material m : servicio.getMaterialDAO().listarTodos()) {
            if (m.estaDisponible()) comboMaterial.addItem(m);
        }
        comboUsuario.removeAllItems();
        for (Usuario u : servicio.getUsuarioDAO().listarTodos()) {
            comboUsuario.addItem(u);
        }
    }

    public void refrescarTabla() {
        modeloTabla.setRowCount(0);
        List<Prestamo> prestamos = servicio.getPrestamoDAO().listarTodos();
        for (Prestamo p : prestamos) {
            modeloTabla.addRow(new Object[]{
                    p.getId(), p.getNombreUsuario(), p.getTituloMaterial(),
                    p.getFechaPrestamo(), p.getFechaDevolucionEsperada(), p.getEstado()
            });
        }
    }
}
