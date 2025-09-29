import views.ventanaPrincipal;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ventanaPrincipal().setVisible(true);
        });
    }
}
