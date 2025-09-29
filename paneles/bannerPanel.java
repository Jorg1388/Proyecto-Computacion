package paneles;

import javax.swing.*;
import java.awt.*;

public class bannerPanel {
    private JPanel panelBanner;

    public bannerPanel() {
        this.panelBanner = new JPanel();
        panelBanner.setPreferredSize(new Dimension(500, 800));
        panelBanner.setOpaque(true);
        panelBanner.setBackground(new Color(70, 130, 180));

        panelBanner.setLayout(new GridBagLayout());

        JLabel titulo = new JLabel("Bienvenido al Sistema de Gestión Escolar");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setVerticalAlignment(SwingConstants.CENTER);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;  
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        JLabel titulo2 = new JLabel("Ingresa tus datos para entrar al sistema");
        titulo2.setForeground(Color.WHITE);
        titulo2.setFont(new Font("Arial", Font.BOLD, 15));
        titulo2.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 1;
        panelBanner.add(titulo2, gbc);
        gbc.insets = new Insets(0, 0, 55, 0); // top, left, bottom, right
        panelBanner.add(titulo, gbc);
    }

    public JPanel getBanner() {
        return panelBanner;
    }
}
