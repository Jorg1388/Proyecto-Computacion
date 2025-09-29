package modulos;

import javax.swing.*;
import java.awt.*;
import database.Profesores;
import views.ventanaProfesores;

public class moduloProfesores {

    private JPanel panelProfesores;

    public moduloProfesores(ventanaProfesores ventana, JButton btnTemas) {
        panelProfesores = new JPanel(new GridLayout(0, 2, 15, 15));
        panelProfesores.setBackground(Color.WHITE);
        panelProfesores.setBorder(new javax.swing.border.EmptyBorder(20, 20, 20, 20));

        Object[][] profesores = Profesores.getProfesores();

        for (Object[] prof : profesores) {
            String nombre = (String) prof[0];
            String materia = (String) prof[1];

            JButton btn = new JButton(nombre + " - " + materia);
            btn.setFont(new Font("Arial", Font.PLAIN, 14));
            btn.setBackground(new Color(230, 230, 230));
            btn.setFocusPainted(false);

            btn.addActionListener(e -> {
                ventana.setProfesorSeleccionado(nombre + " - " + materia);
                btnTemas.doClick();
            });

            panelProfesores.add(btn);
        }
    }

    public JPanel getPanel() {
        return panelProfesores;
    }
}
