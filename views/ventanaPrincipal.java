package views;

import javax.swing.JFrame;
import java.awt.BorderLayout;

import paneles.bannerPanel;
import paneles.loginPanel;

public class ventanaPrincipal extends JFrame {

    public ventanaPrincipal() {
        this.setTitle("Sistema de gestión escolar");
        this.setSize(1000, 800);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());
        this.setLocationRelativeTo(null);

        bannerPanel bannerPanel = new bannerPanel();
        this.add(bannerPanel.getBanner(), BorderLayout.WEST);

        loginPanel loginPanel = new loginPanel();
        this.add(loginPanel.getPanel(), BorderLayout.CENTER);

        this.setVisible(true);
    }
}
