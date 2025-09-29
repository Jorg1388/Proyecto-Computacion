package modulos;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class moduloAlumnos {

    private JPanel panelAlumnos;
    private JTable tabla;
    private DefaultTableModel modelo;

    public moduloAlumnos() {
        panelAlumnos = new JPanel(new BorderLayout());

        String[] columnas = {"Nombre", "Edad", "Genero", "Carrera"};
        modelo = new DefaultTableModel(columnas, 0);
        tabla = new JTable(modelo);

        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setPreferredSize(new Dimension(600, 400));
        panelAlumnos.add(scrollPane, BorderLayout.CENTER);
    }

    // Actualiza la tabla con los datos proporcionados
    public void actualizarTabla(Object[][] datos) {
        modelo.setRowCount(0);
        for (Object[] alumno : datos) {
            modelo.addRow(alumno);
        }
    }

    public JPanel getPanel() {
        return panelAlumnos;
    }

    public JTable getTabla() {
        return tabla;
    }
}
