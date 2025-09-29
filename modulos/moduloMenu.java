package modulos;

import javax.swing.*;

import views.ventanaAlumnos;
import views.ventanaAsistencia;
import views.ventanaInscripciones;
import views.ventanaProfesores;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class moduloMenu {
    private JPanel panelMenu;

    public moduloMenu() {
        panelMenu = new JPanel();
        panelMenu.setBackground(new Color(240, 240, 240));
        panelMenu.setLayout(new GridLayout(2, 2, 20, 20));
        panelMenu.setBorder(BorderFactory.createEmptyBorder(40, 80, 40, 80));

        // Crear botones
        JButton btnAlumnos = crearBoton("Alumnos", Color.BLUE);
        JButton btnProfesores = crearBoton("Profesores", Color.BLUE);
        JButton btnAsistencia = crearBoton("Asistencia", Color.BLUE);
        JButton btnInscripciones = crearBoton("Inscripciones", Color.BLUE);

         btnAlumnos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ventanaAlumnos nuevaVentana = new ventanaAlumnos();
                nuevaVentana.setVisible(true);
                JFrame ventana = (JFrame) SwingUtilities.getWindowAncestor(btnAlumnos);
                ventana.dispose();
            }
        });

        btnProfesores.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ventanaProfesores nuevaVentana = new ventanaProfesores();
                nuevaVentana.setVisible(true);
                JFrame ventana = (JFrame) SwingUtilities.getWindowAncestor(btnProfesores);
                ventana.dispose();
            }
        });

        btnAsistencia.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ventanaAsistencia nuevaVentana = new ventanaAsistencia();
                nuevaVentana.setVisible(true);
                JFrame ventana = (JFrame) SwingUtilities.getWindowAncestor(btnAsistencia);
                ventana.dispose();
            }
        });

        btnInscripciones.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ventanaInscripciones nuevaVentana = new ventanaInscripciones();
                nuevaVentana.setVisible(true);
                JFrame ventana = (JFrame) SwingUtilities.getWindowAncestor(btnInscripciones);
                ventana.dispose();
            }
        });

        panelMenu.add(btnAlumnos);
        panelMenu.add(btnProfesores);
        panelMenu.add(btnAsistencia);
        panelMenu.add(btnInscripciones);
    }

    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Arial", Font.BOLD, 20));
        boton.setForeground(Color.WHITE);
        boton.setBackground(color);
        boton.setFocusPainted(false);
        boton.setOpaque(true);
        return boton;
    }

    public JPanel getPanel() {
        return panelMenu;
    }
}
