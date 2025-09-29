package views;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ventanaInscripciones extends JFrame {

    private DefaultTableModel modeloTabla;
    private JTable tablaAlumnos;

    public ventanaInscripciones() {
        this.setTitle("Ventana Inscripciones");
        this.setSize(1600, 800);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        Font tituloFuente = new Font("Serif", Font.BOLD, 28);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setPreferredSize(new Dimension(1600, 80));
        
        JLabel tituloLabel = new JLabel("Gestión de Inscripciones", SwingConstants.CENTER);
        tituloLabel.setFont(tituloFuente);
        tituloLabel.setForeground(Color.BLACK);
        panelPrincipal.add(tituloLabel, BorderLayout.CENTER);
        
        JButton btnRegresar = new JButton("Regresar");
        btnRegresar.setFocusPainted(false);
        btnRegresar.setBackground(new Color(52, 152, 219));
        btnRegresar.setForeground(Color.WHITE);
        btnRegresar.setFont(new Font("Arial", Font.BOLD, 18));
        btnRegresar.setPreferredSize(new Dimension(150, 40));
        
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
        
        panelPrincipal.add(btnRegresar, BorderLayout.WEST);
        this.add(panelPrincipal, BorderLayout.NORTH);

        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BorderLayout());
        panelCentral.setBackground(Color.WHITE);

        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblNombre = new JLabel("Nombre del Alumno:");
        JTextField txtNombre = new JTextField(20);

        JLabel lblEdad = new JLabel("Edad:");
        JTextField txtEdad = new JTextField(5);

        JLabel lblGenero = new JLabel("Género:");
        String[] generos = {"Masculino", "Femenino"};
        JComboBox<String> comboGenero = new JComboBox<>(generos);

        JLabel lblCurso = new JLabel("Curso:");
        String[] cursos = {"IV Computación", "IV Biologicas", "IV Diseño", "IV Perito", "V Computación", "V Biologicas", "V Diseño", "V Perito"};
        JComboBox<String> comboCurso = new JComboBox<>(cursos);

        JButton btnGuardar = new JButton("Guardar Inscripción");
        btnGuardar.setBackground(new Color(46, 204, 113));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(new Font("Arial", Font.BOLD, 16));

        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Edad");
        modeloTabla.addColumn("Género");
        modeloTabla.addColumn("Curso");

        tablaAlumnos = new JTable(modeloTabla);
        JScrollPane scrollTabla = new JScrollPane(tablaAlumnos);

        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = txtNombre.getText().trim();
                String edad = txtEdad.getText().trim();
                String genero = (String) comboGenero.getSelectedItem();
                String curso = (String) comboCurso.getSelectedItem();

                if (nombre.isEmpty() || edad.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Por favor complete todos los campos.");
                } else {
                    modeloTabla.addRow(new Object[]{nombre, edad, genero, curso});

                    txtNombre.setText("");
                    txtEdad.setText("");
                    comboGenero.setSelectedIndex(0);
                    comboCurso.setSelectedIndex(0);
                }
            }
        });

        gbc.gridx = 0; gbc.gridy = 0;
        panelFormulario.add(lblNombre, gbc);
        gbc.gridx = 1;
        panelFormulario.add(txtNombre, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panelFormulario.add(lblEdad, gbc);
        gbc.gridx = 1;
        panelFormulario.add(txtEdad, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panelFormulario.add(lblGenero, gbc);
        gbc.gridx = 1;
        panelFormulario.add(comboGenero, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        panelFormulario.add(lblCurso, gbc);
        gbc.gridx = 1;
        panelFormulario.add(comboCurso, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        panelFormulario.add(btnGuardar, gbc);

        panelCentral.add(panelFormulario, BorderLayout.NORTH);
        panelCentral.add(scrollTabla, BorderLayout.CENTER);

        this.add(panelCentral, BorderLayout.CENTER);

        this.setVisible(true);
    }

}
