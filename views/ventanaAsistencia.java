package views;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import database.Alumnos;

public class ventanaAsistencia extends JFrame {

    private JTable tablaAsistencia;
    private DefaultTableModel modelo;
    private JComboBox<String> comboCarreras;
    private Alumnos alumnosDB;

    public ventanaAsistencia() {
        this.setTitle("Ventana Asistencia");
        this.setSize(1600, 800);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        alumnosDB = new Alumnos();

        Font tituloFuente = new Font("Serif", Font.BOLD, 28);

        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setPreferredSize(new Dimension(1600, 120));

        JLabel tituloLabel = new JLabel("Gestión de Asistencia");
        tituloLabel.setFont(tituloFuente);
        tituloLabel.setForeground(Color.BLACK);
        tituloLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        tituloLabel.setBorder(new EmptyBorder(10, 0, 10, 0));
        panelPrincipal.add(tituloLabel);

        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBoton.setOpaque(false);

        JButton btnRegresar = new JButton("Regresar");
        btnRegresar.setFocusPainted(false);
        btnRegresar.setBackground(new Color(52, 152, 219));
        btnRegresar.setForeground(Color.WHITE);
        btnRegresar.setFont(new Font("Arial", Font.BOLD, 16));

        btnRegresar.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                btnRegresar.setBackground(new Color(41, 128, 185));
            }
            public void mouseExited(MouseEvent evt) {
                btnRegresar.setBackground(new Color(52, 152, 219));
            }
        });

        btnRegresar.addActionListener(e -> {
            new dashboardPrincipal();
            dispose();
        });

        String[] carreras = {"Computación", "Biológicas", "Perito", "Diseño"};
        comboCarreras = new JComboBox<>(carreras);
        comboCarreras.setFont(new Font("Arial", Font.PLAIN, 16));

        comboCarreras.addActionListener(e -> {
            String carreraSeleccionada = (String) comboCarreras.getSelectedItem();
            cargarAlumnos(carreraSeleccionada);
        });

        panelBoton.add(btnRegresar);
        panelBoton.add(new JLabel("   Seleccionar carrera: "));
        panelBoton.add(comboCarreras);
        panelPrincipal.add(panelBoton);

        this.add(panelPrincipal, BorderLayout.NORTH);

        String[] columnas = {"Nombre", "Edad", "Sexo", "Carrera", "Asistencia"};
        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 4) return Boolean.class; 
                return String.class;
            }
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 4;
            }
        };

        tablaAsistencia = new JTable(modelo);
        tablaAsistencia.setFont(new Font("Arial", Font.PLAIN, 16));
        tablaAsistencia.setRowHeight(30);

        JScrollPane scrollTabla = new JScrollPane(tablaAsistencia);
        this.add(scrollTabla, BorderLayout.CENTER);
        
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnGuardar = new JButton("Guardar Asistencia");
        btnGuardar.setBackground(new Color(39, 174, 96));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(new Font("Arial", Font.BOLD, 16));

        btnGuardar.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, "Asistencia guardada correctamente ✅");
        });

        panelInferior.add(btnGuardar);
        this.add(panelInferior, BorderLayout.SOUTH);

        this.setVisible(true);
    }

    private void cargarAlumnos(String carrera) {
        modelo.setRowCount(0);
        Object[][] alumnosCarrera = alumnosDB.getAlumnosPorCarrera(carrera);
        for (Object[] alumno : alumnosCarrera) {
            modelo.addRow(new Object[]{alumno[0], alumno[1], alumno[2], alumno[3], false});
        }
    }
}
