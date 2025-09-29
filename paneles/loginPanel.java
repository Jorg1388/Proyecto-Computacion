package paneles;
import javax.swing.*;
import java.awt.Dimension;

import control.usuariosControl;
import views.dashboardPrincipal;

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.*;

public class loginPanel {

    private JPanel loginPanel;

    public loginPanel() {
      loginPanel = new JPanel();
      loginPanel.setSize(500, 800);
      loginPanel.setOpaque(true);
      loginPanel.setBackground(Color.WHITE);
      loginPanel.setLayout(new GridBagLayout());

      GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 80, 10, 80);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

    
      JLabel titulo = new JLabel("Ingresa Aquí");
        titulo.setPreferredSize(new Dimension(100, 40));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setVerticalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        loginPanel.add(titulo, gbc);

     JTextField entradaCorreo = new JTextField();
        entradaCorreo.setPreferredSize(new Dimension(100, 35));
        gbc.gridx = 1;
        gbc.gridy = 1;
        loginPanel.add(entradaCorreo, gbc);

     JPasswordField contraseña = new JPasswordField();
        contraseña.setPreferredSize(new Dimension(100, 35));
        gbc.gridx = 1;
        gbc.gridy = 2;
        contraseña.setText("");
        loginPanel.add(contraseña, gbc);

     JButton boton = new JButton("Iniciar");
        boton.setSize(new Dimension(100, 70));
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.fill = GridBagConstraints.NONE;
        loginPanel.add(boton, gbc);


     boton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e ){

            String entradaUsuario = entradaCorreo.getText();
            String entradaContra = contraseña.getSelectedText();

            if (new usuariosControl().validacionDatos(entradaUsuario, entradaContra)) {
        
        new dashboardPrincipal();
        JFrame ventanaPadre = (JFrame) SwingUtilities.getWindowAncestor(loginPanel);
        ventanaPadre.dispose();
    }
        }
    });
    
    }
      
    public JPanel getPanel(){
        return loginPanel;
    }
}