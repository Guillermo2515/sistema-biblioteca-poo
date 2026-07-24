package com.biblioteca.vista;

import com.biblioteca.dao.MaterialDAO;
import com.biblioteca.factory.MaterialFactory;
import com.biblioteca.modelo.Material;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

/**
 * Panel Swing para el CRUD de materiales.
 * Usa CardLayout para mostrar campos específicos según el tipo elegido
 * (Libro, Revista o DVD), demostrando de nuevo el uso de POLIMORFISMO
 * también en la capa de presentación.
 */
public class PanelMateriales extends JPanel {

    private final MaterialDAO materialDAO = new MaterialDAO();

    private final JComboBox<String> comboTipo = new JComboBox<>(new String[]{"LIBRO", "REVISTA", "DVD"});
    private final JTextField txtCodigo = new JTextField();
    private final JTextField txtTitulo = new JTextField();
    private final JTextField txtAnio = new JTextField();
    private final JTextField txtCantidad = new JTextField();

    // Campos específicos por tipo (CardLayout)
    private final JPanel panelEspecifico = new JPanel(new CardLayout());
    private final JTextField txtAutor = new JTextField();
    private final JTextField txtIsbn = new JTextField();
    private final JTextField txtGenero = new JTextField();
    private final JTextField txtEdicion = new JTextField();
    private final JTextField txtPeriodicidad = new JTextField();
    private final JTextField txtDuracion = new JTextField();
    private final JTextField txtDirector = new JTextField();

    private final DefaultTableModel modeloTabla = new DefaultTableModel(
            new Object[]{"ID", "Tipo", "Código", "Título", "Año", "Disp/Total", "Detalle"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tabla = new JTable(modeloTabla);

    public PanelMateriales() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(construirFormulario(), BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(construirBotones(), BorderLayout.SOUTH);

        comboTipo.addActionListener(this::alCambiarTipo);
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) cargarFilaSeleccionada();
        });

        cargarCamposEspecificos();
        refrescarTabla();
    }

    private JPanel construirFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Datos del material"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.fill = GridBagConstraints.HORIZONTAL;

        int fila = 0;
        agregarCampo(panel, c, fila++, "Tipo:", comboTipo);
        agregarCampo(panel, c, fila++, "Código:", txtCodigo);
        agregarCampo(panel, c, fila++, "Título:", txtTitulo);
        agregarCampo(panel, c, fila++, "Año publicación:", txtAnio);
        agregarCampo(panel, c, fila++, "Cantidad ejemplares:", txtCantidad);

        c.gridx = 0; c.gridy = fila; c.gridwidth = 2;
        panel.add(panelEspecifico, c);

        return panel;
    }

    private void agregarCampo(JPanel panel, GridBagConstraints c, int fila, String etiqueta, JComponent campo) {
        c.gridx = 0; c.gridy = fila; c.gridwidth = 1;
        panel.add(new JLabel(etiqueta), c);
        c.gridx = 1;
        panel.add(campo, c);
    }

    private void cargarCamposEspecificos() {
        JPanel panelLibro = new JPanel(new GridLayout(3, 2, 4, 4));
        panelLibro.add(new JLabel("Autor:")); panelLibro.add(txtAutor);
        panelLibro.add(new JLabel("ISBN:")); panelLibro.add(txtIsbn);
        panelLibro.add(new JLabel("Género:")); panelLibro.add(txtGenero);

        JPanel panelRevista = new JPanel(new GridLayout(2, 2, 4, 4));
        panelRevista.add(new JLabel("N° Edición:")); panelRevista.add(txtEdicion);
        panelRevista.add(new JLabel("Periodicidad:")); panelRevista.add(txtPeriodicidad);

        JPanel panelDVD = new JPanel(new GridLayout(2, 2, 4, 4));
        panelDVD.add(new JLabel("Duración (min):")); panelDVD.add(txtDuracion);
        panelDVD.add(new JLabel("Director:")); panelDVD.add(txtDirector);

        panelEspecifico.add(panelLibro, "LIBRO");
        panelEspecifico.add(panelRevista, "REVISTA");
        panelEspecifico.add(panelDVD, "DVD");
    }

    private void alCambiarTipo(ActionEvent e) {
        CardLayout cl = (CardLayout) panelEspecifico.getLayout();
        cl.show(panelEspecifico, (String) comboTipo.getSelectedItem());
    }

    private JPanel construirBotones() {
        JPanel panel = new JPanel();
        JButton btnAgregar = new JButton("Agregar");
        JButton btnEliminar = new JButton("Eliminar seleccionado");
        JButton btnRefrescar = new JButton("Refrescar");
        JButton btnLimpiar = new JButton("Limpiar formulario");

        btnAgregar.addActionListener(this::agregarMaterial);
        btnEliminar.addActionListener(this::eliminarMaterial);
        btnRefrescar.addActionListener(e -> refrescarTabla());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        panel.add(btnAgregar);
        panel.add(btnEliminar);
        panel.add(btnRefrescar);
        panel.add(btnLimpiar);
        return panel;
    }

    private void agregarMaterial(ActionEvent e) {
        try {
            String tipo = (String) comboTipo.getSelectedItem();
            String codigo = txtCodigo.getText().trim();
            String titulo = txtTitulo.getText().trim();
            int anio = Integer.parseInt(txtAnio.getText().trim());
            int cantidad = Integer.parseInt(txtCantidad.getText().trim());

            if (codigo.isEmpty() || titulo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Código y título son obligatorios.");
                return;
            }

            Material material;
            switch (tipo) {
                case "LIBRO" -> material = MaterialFactory.crearLibro(0, codigo, titulo, anio, cantidad,
                        txtAutor.getText().trim(), txtIsbn.getText().trim(), txtGenero.getText().trim());
                case "REVISTA" -> material = MaterialFactory.crearRevista(0, codigo, titulo, anio, cantidad,
                        Integer.parseInt(txtEdicion.getText().trim().isEmpty() ? "1" : txtEdicion.getText().trim()),
                        txtPeriodicidad.getText().trim());
                case "DVD" -> material = MaterialFactory.crearDVD(0, codigo, titulo, anio, cantidad,
                        Integer.parseInt(txtDuracion.getText().trim().isEmpty() ? "0" : txtDuracion.getText().trim()),
                        txtDirector.getText().trim());
                default -> {
                    return;
                }
            }

            boolean ok = materialDAO.insertar(material);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Material registrado correctamente.");
                limpiarFormulario();
                refrescarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo registrar el material. Revisa la conexión a la BD.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Año, cantidad, edición y duración deben ser números.",
                    "Error de formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarMaterial(ActionEvent e) {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un material de la tabla.");
            return;
        }
        int id = (int) modeloTabla.getValueAt(fila, 0);
        int confirmar = JOptionPane.showConfirmDialog(this, "¿Eliminar el material seleccionado?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirmar == JOptionPane.YES_OPTION) {
            boolean ok = materialDAO.eliminar(id);
            if (ok) refrescarTabla();
            else JOptionPane.showMessageDialog(this, "No se pudo eliminar (puede tener préstamos asociados).",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarFilaSeleccionada() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) return;
        comboTipo.setSelectedItem(modeloTabla.getValueAt(fila, 1));
        txtCodigo.setText(String.valueOf(modeloTabla.getValueAt(fila, 2)));
        txtTitulo.setText(String.valueOf(modeloTabla.getValueAt(fila, 3)));
        txtAnio.setText(String.valueOf(modeloTabla.getValueAt(fila, 4)));
    }

    private void limpiarFormulario() {
        txtCodigo.setText("");
        txtTitulo.setText("");
        txtAnio.setText("");
        txtCantidad.setText("");
        txtAutor.setText(""); txtIsbn.setText(""); txtGenero.setText("");
        txtEdicion.setText(""); txtPeriodicidad.setText("");
        txtDuracion.setText(""); txtDirector.setText("");
        tabla.clearSelection();
    }

    public void refrescarTabla() {
        modeloTabla.setRowCount(0);
        List<Material> materiales = materialDAO.listarTodos();
        for (Material m : materiales) {
            modeloTabla.addRow(new Object[]{
                    m.getId(), m.obtenerTipo(), m.getCodigo(), m.getTitulo(), m.getAnioPublicacion(),
                    m.getCantidadDisponible() + "/" + m.getCantidadTotal(), m.obtenerDetalleEspecifico()
            });
        }
    }
}
