package com.biblioteca.vista;

import com.biblioteca.modelo.Material;
import com.biblioteca.modelo.Prestamo;
import com.biblioteca.servicio.BibliotecaService;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

/**
 * Panel que muestra reportes generados con Streams y Lambdas
 * (ver com.biblioteca.servicio.BibliotecaService).
 */
public class PanelReportes extends JPanel {

    private final BibliotecaService servicio = new BibliotecaService();
    private final JTextArea areaTexto = new JTextArea();

    public PanelReportes() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        areaTexto.setEditable(false);
        areaTexto.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        add(new JScrollPane(areaTexto), BorderLayout.CENTER);
        add(construirBotones(), BorderLayout.NORTH);
    }

    private JPanel construirBotones() {
        JPanel panel = new JPanel();
        JButton btnVencidos = new JButton("Préstamos vencidos");
        JButton btnAgrupados = new JButton("Materiales por tipo");
        JButton btnDisponibles = new JButton("Disponibles por tipo");
        JButton btnAntiguos = new JButton("Top 5 más antiguos");

        btnVencidos.addActionListener(e -> mostrarVencidos());
        btnAgrupados.addActionListener(e -> mostrarAgrupados());
        btnDisponibles.addActionListener(e -> mostrarDisponibles());
        btnAntiguos.addActionListener(e -> mostrarAntiguos());

        panel.add(btnVencidos);
        panel.add(btnAgrupados);
        panel.add(btnDisponibles);
        panel.add(btnAntiguos);
        return panel;
    }

    private void mostrarVencidos() {
        StringBuilder sb = new StringBuilder("=== PRÉSTAMOS VENCIDOS ===\n\n");
        List<Prestamo> vencidos = servicio.obtenerPrestamosVencidos();
        if (vencidos.isEmpty()) sb.append("No hay préstamos vencidos.\n");
        vencidos.forEach(p -> sb.append(p).append("\n"));
        areaTexto.setText(sb.toString());
    }

    private void mostrarAgrupados() {
        StringBuilder sb = new StringBuilder("=== MATERIALES AGRUPADOS POR TIPO ===\n\n");
        Map<String, List<Material>> agrupado = servicio.agruparMaterialesPorTipo();
        agrupado.forEach((tipo, lista) -> {
            sb.append(tipo).append(" (").append(lista.size()).append(")\n");
            lista.forEach(m -> sb.append("   - ").append(m.getTitulo()).append("\n"));
        });
        areaTexto.setText(sb.toString());
    }

    private void mostrarDisponibles() {
        StringBuilder sb = new StringBuilder("=== DISPONIBLES POR TIPO ===\n\n");
        Map<String, Long> disponibles = servicio.contarDisponiblesPorTipo();
        disponibles.forEach((tipo, cant) -> sb.append(tipo).append(": ").append(cant).append(" disponibles\n"));
        areaTexto.setText(sb.toString());
    }

    private void mostrarAntiguos() {
        StringBuilder sb = new StringBuilder("=== TOP 5 MATERIALES MÁS ANTIGUOS ===\n\n");
        List<Material> antiguos = servicio.materialesMasAntiguos(5);
        antiguos.forEach(m -> sb.append(m).append("\n"));
        areaTexto.setText(sb.toString());
    }
}
