package views;

import java.awt.BorderLayout;
import javax.swing.JFrame;

import modulos.moduloMenu;
import paneles.headerPanel;

public class dashboardPrincipal extends JFrame{
    
    public dashboardPrincipal() {
        this.setTitle("Ventana Principal"); 
        this.setSize(1600, 800); 
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        this.add(new headerPanel().getPanel(), BorderLayout.NORTH);
        this.add(new moduloMenu().getPanel(), BorderLayout.CENTER);

        this.setVisible(true);
    }
}
