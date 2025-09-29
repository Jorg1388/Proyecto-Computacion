package modulos;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class moduloInscripciones {

    private JPanel panel;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    public moduloInscripciones() {
        panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Registrar"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblNombre = new JLabel("Nombre:");
        JLabel lblEdad = new JLabel("Edad:");
        JLabel lblCurso = new JLabel("Curso:");

        JTextField txtNombre = new JTextField(15);
        JTextField txtEdad = new JTextField(5);
        JTextField txtCurso = new JTextField(10);

        JButton btnAgregar = new JButton("Guardar");
        JButton btnBorrar = new JButton("Borrar Selección");

        JButton[] botones = {btnAgregar, btnBorrar};
        for (JButton b : botones) {
            b.setBackground(new Color(52, 152, 219));
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            b.setFont(new Font("Arial", Font.BOLD, 14));
        }

        gbc.gridx = 0;
        gbc.gridy = 0;
        panelFormulario.add(lblNombre, gbc);
        gbc.gridx = 1;
        panelFormulario.add(txtNombre, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panelFormulario.add(lblEdad, gbc);
        gbc.gridx = 1;
        panelFormulario.add(txtEdad, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panelFormulario.add(lblCurso, gbc);
        gbc.gridx = 1;
        panelFormulario.add(txtCurso, gbc);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        panelBotones.setBackground(Color.WHITE);
        panelBotones.add(btnAgregar);
        panelBotones.add(btnBorrar);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.CENTER;
        panelFormulario.add(panelBotones, gbc);

        panel.add(panelFormulario, BorderLayout.NORTH);

        String[] columnas = {"Nombre", "Edad", "Curso"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tabla = new JTable(modeloTabla);

        // Diseño tabla
        tabla.setFillsViewportHeight(true);
        tabla.setRowHeight(25);
        tabla.setSelectionBackground(new Color(52, 152, 219));
        tabla.setSelectionForeground(Color.WHITE);
        tabla.setFont(new Font("Arial", Font.PLAIN, 14));
        tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        tabla.getTableHeader().setBackground(new Color(108, 117, 125));
        tabla.getTableHeader().setForeground(Color.WHITE);

        DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
        centrado.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setCellRenderer(centrado);
        }

        JScrollPane scroll = new JScrollPane(tabla);
        panel.add(scroll, BorderLayout.CENTER);

        btnAgregar.addActionListener(e -> {
            String nombre = txtNombre.getText().trim();
            String edad = txtEdad.getText().trim();
            String curso = txtCurso.getText().trim();

            if(nombre.isEmpty() || edad.isEmpty() || curso.isEmpty()){
                JOptionPane.showMessageDialog(panel, "Por favor, completa todos los campos.");
                return;
            }

            modeloTabla.addRow(new Object[]{nombre, edad, curso});
            txtNombre.setText("");
            txtEdad.setText("");
            txtCurso.setText("");
        });

        btnBorrar.addActionListener(e -> {
            int filaSeleccionada = tabla.getSelectedRow();
            if(filaSeleccionada != -1){
                modeloTabla.removeRow(filaSeleccionada);
            } else {
                JOptionPane.showMessageDialog(panel, "Selecciona un alumno para borrar.");
            }
        });
    }

    public JPanel getPanel() {
        return panel;
    }

    public JTable getTabla() {
        return tabla;
    }

    public DefaultTableModel getModeloTabla() {
        return modeloTabla;
    }
}
