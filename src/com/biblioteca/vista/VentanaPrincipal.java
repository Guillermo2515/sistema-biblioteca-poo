package com.biblioteca.vista;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal() {
        setTitle("Sistema de Gestión de Biblioteca");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(950, 620);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();

        PanelMateriales panelMateriales = new PanelMateriales();
        PanelUsuarios panelUsuarios = new PanelUsuarios();
        PanelPrestamos panelPrestamos = new PanelPrestamos();
        PanelReportes panelReportes = new PanelReportes();

        tabs.addTab("Materiales", panelMateriales);
        tabs.addTab("Usuarios", panelUsuarios);
        tabs.addTab("Préstamos", panelPrestamos);
        tabs.addTab("Reportes", panelReportes);

        // Al cambiar de pestaña refrescamos datos, así los combos de
        // "Préstamos" siempre muestran materiales/usuarios actualizados.
        tabs.addChangeListener(e -> {
            int idx = tabs.getSelectedIndex();
            String titulo = tabs.getTitleAt(idx);
            switch (titulo) {
                case "Materiales" -> panelMateriales.refrescarTabla();
                case "Usuarios" -> panelUsuarios.refrescarTabla();
                case "Préstamos" -> { panelPrestamos.refrescarCombos(); panelPrestamos.refrescarTabla(); }
                default -> { }
            }
        });

        add(tabs, BorderLayout.CENTER);
    }
}
