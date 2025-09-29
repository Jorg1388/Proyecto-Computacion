package modulos;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class moduloNotas {

    private JPanel panelNotas;
    private JTable tabla;
    private DefaultTableModel modelo;

    public moduloNotas() {
        panelNotas = new JPanel(new BorderLayout());

        String[] columnas = {"Nombre", "Matemáticas", "Inglés", "Física General", "Computación Aplicada", "Sistemas",
                             "Laboratorio", "Literatura", "Contabilidad", "Filosofia", "Ciencias Sociales"};

        modelo = new DefaultTableModel(columnas, 0);
        tabla = new JTable(modelo);

        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setPreferredSize(new Dimension(900, 400));
        panelNotas.add(scrollPane, BorderLayout.CENTER);
    }

    // Método para cargar las notas de un alumno específico
    public void mostrarNotasAlumno(Object[] filaNotas) {
        modelo.setRowCount(0); 
        if (filaNotas != null) {
            modelo.addRow(filaNotas);
        }
    }

    public JPanel getPanel() {
        return panelNotas;
    }
}
