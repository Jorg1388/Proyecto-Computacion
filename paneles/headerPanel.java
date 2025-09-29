package paneles;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;

public class headerPanel extends JPanel {
    
    public headerPanel() {
        this.setBackground(new Color(255, 128, 0));
        this.setPreferredSize(new Dimension(1600, 70));
        this.setLayout(new BorderLayout());

        Font tituloFuente = new Font("Serif", Font.BOLD, 28);

        JPanel panelPrincipal = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelPrincipal.setOpaque(false);
        JLabel tituloLabel = new JLabel("Sistema de gestión escolar");
        tituloLabel.setFont(tituloFuente);
        tituloLabel.setForeground(Color.BLACK);
        tituloLabel.setBorder(new EmptyBorder(10, 0, 0, 0)); 
        panelPrincipal.add(tituloLabel);

        this.add(panelPrincipal, BorderLayout.CENTER);
    }

    public JPanel getPanel() {
        return this;
    }
}
