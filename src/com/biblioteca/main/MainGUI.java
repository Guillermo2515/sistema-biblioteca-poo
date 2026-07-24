package com.biblioteca.main;

import com.biblioteca.vista.VentanaPrincipal;

import javax.swing.*;

/**
 * Punto de entrada de la interfaz gráfica (Swing).
 * El menú de consola (Main.java) se mantiene disponible por si
 * quieres mostrar ambas versiones en la sustentación.
 */
public class MainGUI {

    public static void main(String[] args) {
        // Look and feel del sistema operativo (más agradable que el por defecto)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
