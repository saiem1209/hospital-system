
import frames.LoginFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Start {
    public static void main(String[] args) {
        // Enforce application styling parameters native environment setup engine mappings
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("System visual design parameters failed to initialize. Reverting to basic rendering system framework layout parameters.");
        }

        // Thread safe application loop start window frames instantiation workflow wrapper execution
        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}