package clinicqueuesystem;

import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {

        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        // LoginFrame creates the one PatientManager used by every screen.
        java.awt.EventQueue.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}