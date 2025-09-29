package views;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import database.Alumnos;
import database.Notas;
import modulos.moduloAlumnos;
import modulos.moduloNotas;
import modulos.moduloInscripciones;
import modulos.moduloCarreras;

public class ventanaAlumnos extends JFrame {

    private CardLayout cardLayout;
    private JPanel contentPanel;
    private JPanel panelDer;
    private moduloAlumnos tablaAlumnos;
    private moduloNotas tablaNotas;

    public ventanaAlumnos() {
        this.setTitle("Ventana Alumnos");
        this.setSize(1600, 800);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        Font tituloFuente = new Font("Serif", Font.BOLD, 28);

        // Panel Header
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setOpaque(true);
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setPreferredSize(new Dimension(1600, 70));

        JLabel tituloLabel = new JLabel("Gestión de Alumnos");
        tituloLabel.setFont(tituloFuente);
        tituloLabel.setForeground(Color.BLACK);
        tituloLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        tituloLabel.setBorder(new EmptyBorder(10, 0, 0, 0));
        panelPrincipal.add(tituloLabel);

        // Panel Izq
        JPanel panelIzq = new JPanel();
        panelIzq.setPreferredSize(new Dimension(200, 400));
        panelIzq.setBackground(Color.WHITE);
        panelIzq.setOpaque(true);
        panelIzq.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        // Botón Regresar
        JButton btnRegresar = new JButton("Regresar");
        btnRegresar.setFocusPainted(false);
        btnRegresar.setBackground(new Color(52, 152, 219));
        btnRegresar.setForeground(Color.WHITE);
        btnRegresar.setFont(new Font("Arial", Font.BOLD, 16));

        btnRegresar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnRegresar.setBackground(new Color(41, 128, 185));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnRegresar.setBackground(new Color(52, 152, 219));
            }
        });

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

        // Espacio
        JPanel espacio = new JPanel();
        espacio.setOpaque(false);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        panelIzq.add(espacio, gbc);

        // Botones menú lateral
        JButton btnAlumnos = new JButton("Alumnos");
        JButton btnNotas = new JButton("Notas");
        JButton btnInscripcion = new JButton("Inscripciones");

        btnAlumnos.setOpaque(true);
        btnAlumnos.setContentAreaFilled(true);
        btnAlumnos.setBackground(new Color(108, 117, 125));
        btnAlumnos.setForeground(Color.WHITE);
        btnAlumnos.setFont(new Font("Arial", Font.BOLD, 16));

        btnNotas.setOpaque(true);
        btnNotas.setContentAreaFilled(true);
        btnNotas.setBackground(new Color(108, 117, 125));
        btnNotas.setForeground(Color.WHITE);
        btnNotas.setFont(new Font("Arial", Font.BOLD, 16));

        btnInscripcion.setOpaque(true);
        btnInscripcion.setContentAreaFilled(true);
        btnInscripcion.setBackground(new Color(108, 117, 125));
        btnInscripcion.setForeground(Color.WHITE);
        btnInscripcion.setFont(new Font("Arial", Font.BOLD, 16));

        Dimension buttonSize = new Dimension(140, 35);
        btnAlumnos.setPreferredSize(buttonSize);
        btnNotas.setPreferredSize(buttonSize);
        btnInscripcion.setPreferredSize(buttonSize);

        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(Color.WHITE);
        panelBotones.setOpaque(true);
        panelBotones.setLayout(new BoxLayout(panelBotones, BoxLayout.Y_AXIS));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelBotones.add(btnAlumnos);
        panelBotones.add(Box.createVerticalStrut(10));
        panelBotones.add(btnNotas);
        panelBotones.add(Box.createVerticalStrut(10));
        panelBotones.add(btnInscripcion);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panelIzq.add(panelBotones, gbc);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(Color.RED);

        tablaAlumnos = new moduloAlumnos();
        tablaNotas = new moduloNotas();
        
        JPanel panelAlum = tablaAlumnos.getPanel();
        JPanel panelNots = tablaNotas.getPanel();
        JPanel panelInscribir = new moduloInscripciones().getPanel();

        contentPanel.add(panelAlum, "Alumnos");
        contentPanel.add(panelNots, "Notas");
        contentPanel.add(panelInscribir, "Inscripciones");

        Alumnos db = new Alumnos();
        Notas dbNotas = new Notas();
        moduloCarreras carreras = new moduloCarreras(db, this);
        panelDer = carreras.getPanel();

        // Panel central con CardLayout
        JPanel panelCentral = new JPanel(new CardLayout());
        panelCentral.add(panelDer, "der");
        panelCentral.add(contentPanel, "contenido");
        this.add(panelCentral, BorderLayout.CENTER);

        btnAlumnos.addActionListener(e -> {
            CardLayout cl = (CardLayout) panelCentral.getLayout();
            cl.show(panelCentral, "contenido");
            cardLayout.show(contentPanel, "Alumnos");
        });

        btnNotas.addActionListener(e -> {
            CardLayout cl = (CardLayout) panelCentral.getLayout();
            cl.show(panelCentral, "contenido");
            cardLayout.show(contentPanel, "Notas");
        });

        btnInscripcion.addActionListener(e -> {
            CardLayout cl = (CardLayout) panelCentral.getLayout();
            cl.show(panelCentral, "contenido");
            cardLayout.show(contentPanel, "Inscripciones");
        });

        JButton btnVolver = new JButton("Volver al Panel Principal");
        btnVolver.addActionListener(e -> {
            CardLayout cl = (CardLayout) panelCentral.getLayout();
            cl.show(panelCentral, "der");
        });

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panelIzq.add(btnVolver, gbc);

        this.add(panelPrincipal, BorderLayout.NORTH);
        this.add(panelIzq, BorderLayout.WEST);

        tablaAlumnos.getTabla().getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    int fila = tablaAlumnos.getTabla().getSelectedRow();
                    if (fila != -1) {
                        String nombreAlumno = tablaAlumnos.getTabla().getValueAt(fila, 0).toString();

                        Object[] notasAlumno = dbNotas.getNotasDeAlumno(nombreAlumno);

                        tablaNotas.mostrarNotasAlumno(notasAlumno);

                        CardLayout cl = (CardLayout) panelCentral.getLayout();
                        cl.show(panelCentral, "contenido");
                        cardLayout.show(contentPanel, "Notas");
                    }
                }
            }
        });

        this.setVisible(true);
    }

    public void mostrarAlumnosPorCarrera(Alumnos db, String carrera) {
        tablaAlumnos.actualizarTabla(db.getAlumnosPorCarrera(carrera));
        CardLayout cl = (CardLayout) ((JPanel) contentPanel.getParent()).getLayout();
        cl.show((JPanel) contentPanel.getParent(), "contenido");
        cardLayout.show(contentPanel, "Alumnos");
    }
}
