package modulos;

import javax.swing.*;
import java.awt.*;
import database.Alumnos;
import views.ventanaAlumnos;

public class moduloCarreras {

    private JPanel panelCarreras;

    public moduloCarreras(Alumnos db, ventanaAlumnos ventana) {
        panelCarreras = new JPanel();
        panelCarreras.setBackground(Color.WHITE);
        panelCarreras.setLayout(new GridLayout(2, 2, 20, 20));
        panelCarreras.setBorder(BorderFactory.createEmptyBorder(40, 80, 40, 80));

        JButton btnComputacion = crearBoton("IV Computación", Color.WHITE);
        JButton btnDiseño = crearBoton("IV Diseño", Color.WHITE);
        JButton btnPerito = crearBoton("IV Perito", Color.WHITE);
        JButton btnBiologicas = crearBoton("IV Biológicas", Color.WHITE);

        agregarHover(btnComputacion, new Color(220, 220, 220), Color.WHITE);
        agregarHover(btnDiseño, new Color(220, 220, 220), Color.WHITE);
        agregarHover(btnPerito, new Color(220, 220, 220), Color.WHITE);
        agregarHover(btnBiologicas, new Color(220, 220, 220), Color.WHITE);

        panelCarreras.add(btnComputacion);
        panelCarreras.add(btnDiseño);
        panelCarreras.add(btnPerito);
        panelCarreras.add(btnBiologicas);

        btnComputacion.addActionListener(e -> ventana.mostrarAlumnosPorCarrera(db, "Computación"));
        btnDiseño.addActionListener(e -> ventana.mostrarAlumnosPorCarrera(db, "Diseño"));
        btnPerito.addActionListener(e -> ventana.mostrarAlumnosPorCarrera(db, "Perito"));
        btnBiologicas.addActionListener(e -> ventana.mostrarAlumnosPorCarrera(db, "Biológicas"));
    }

    public JPanel getPanel() {
        return panelCarreras;
    }

    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Arial", Font.BOLD, 20));
        boton.setForeground(Color.BLACK);
        boton.setBackground(color);
        boton.setFocusPainted(false);
        boton.setOpaque(true);
        return boton;
    }

    private void agregarHover(JButton boton, Color hoverColor, Color normalColor) {
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                boton.setBackground(hoverColor);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                boton.setBackground(normalColor);
            }
        });
    }
}
