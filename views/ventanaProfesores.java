package views;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import database.Temas;
import modulos.moduloProfesores;
import modulos.moduloInscripciones;

public class ventanaProfesores extends JFrame {

    private JPanel panelCentro;
    private String profesorSeleccionado = null; // Para almacenar el profesor seleccionado

    public ventanaProfesores() {
        this.setTitle("Ventana Profesores");
        this.setSize(1600, 800);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        Font tituloFuente = new Font("Serif", Font.BOLD, 28);

        // Panel Header
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setPreferredSize(new Dimension(1600, 70));

        JLabel tituloLabel = new JLabel("Gestión de Profesores");
        tituloLabel.setFont(tituloFuente);
        tituloLabel.setForeground(Color.BLACK);
        tituloLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        tituloLabel.setBorder(new EmptyBorder(10, 0, 0, 0));
        panelPrincipal.add(tituloLabel);

        // Panel Izq
        JPanel panelIzq = new JPanel(new GridBagLayout());
        panelIzq.setPreferredSize(new Dimension(200, 400));
        panelIzq.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();

        JButton btnRegresar = new JButton("Regresar");
        btnRegresar.setFocusPainted(false);
        btnRegresar.setBackground(new Color(52, 152, 219));
        btnRegresar.setForeground(Color.WHITE);
        btnRegresar.setFont(new Font("Arial", Font.BOLD, 16));

        btnRegresar.addActionListener(e -> {
            new dashboardPrincipal();
            dispose();
        });

        gbc.gridx = 0; 
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTH;
        panelIzq.add(btnRegresar, gbc);

        JButton btnProfesores = new JButton("Profesores");
        JButton btnTemas = new JButton("Temas");
        JButton btnInscripcion = new JButton("Agregar");

        JButton[] menuBtns = { btnProfesores, btnTemas, btnInscripcion };
        for (JButton b : menuBtns) {
            b.setBackground(new Color(108, 117, 125));
            b.setForeground(Color.WHITE);
            b.setFont(new Font("Arial", Font.BOLD, 16));
            b.setPreferredSize(new Dimension(140, 35));
        }

        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new BoxLayout(panelBotones, BoxLayout.Y_AXIS));
        panelBotones.setBackground(Color.WHITE);
        panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelBotones.add(btnProfesores);
        panelBotones.add(Box.createVerticalStrut(10));
        panelBotones.add(btnTemas);
        panelBotones.add(Box.createVerticalStrut(10));
        panelBotones.add(btnInscripcion);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panelIzq.add(panelBotones, gbc);

        JPanel espacio = new JPanel();
        espacio.setOpaque(false);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        panelIzq.add(espacio, gbc);

        // Panel Centro
        panelCentro = new JPanel(new BorderLayout());
        panelCentro.setBackground(Color.WHITE);

        // Acción Profesores
        btnProfesores.addActionListener(e -> {
            moduloProfesores modProf = new moduloProfesores(this, btnTemas);
            panelCentro.removeAll();
            panelCentro.add(modProf.getPanel(), BorderLayout.CENTER);
            panelCentro.revalidate();
            panelCentro.repaint();
        });

        btnTemas.addActionListener(e -> mostrarTemas());

        btnInscripcion.addActionListener(e -> {
            moduloInscripciones modIns = new moduloInscripciones();
            panelCentro.removeAll();
            panelCentro.add(modIns.getPanel(), BorderLayout.CENTER);
            panelCentro.revalidate();
            panelCentro.repaint();
        });

        this.add(panelPrincipal, BorderLayout.NORTH);
        this.add(panelIzq, BorderLayout.WEST);
        this.add(panelCentro, BorderLayout.CENTER);

        btnProfesores.doClick();
        this.setVisible(true);
    }

    private void mostrarTemas() {
        panelCentro.removeAll();
        Temas temasDB = new Temas();
        Object[][] todosTemas = temasDB.getTemas();

        JPanel panelTemas = new JPanel(new GridLayout(0, 1, 10, 10));
        panelTemas.setBackground(Color.WHITE);

        for (Object[] fila : todosTemas) {
            String profDB = (String) fila[0];
            String[] listaTemas = (String[]) fila[1];

            if (profesorSeleccionado == null || profDB.equals(profesorSeleccionado)) {
                JLabel lblProf = new JLabel(profDB + ":");
                lblProf.setFont(new Font("Arial", Font.BOLD, 14));
                panelTemas.add(lblProf);

                for (String tema : listaTemas) {
                    JLabel lblTema = new JLabel("  • " + tema);
                    lblTema.setFont(new Font("Arial", Font.PLAIN, 14));
                    panelTemas.add(lblTema);
                }
            }
        }

        profesorSeleccionado = null;
        panelCentro.add(panelTemas, BorderLayout.CENTER);
        panelCentro.revalidate();
        panelCentro.repaint();
    }

    public void setProfesorSeleccionado(String profesor) {
        this.profesorSeleccionado = profesor;
    }
}
