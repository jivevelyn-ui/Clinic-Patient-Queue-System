package clinicqueuesystem;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

/**
 * Login screen for the Clinic Patient Queue System.
 *
 * Demo credentials (stored in this class, no database):
 * Username: admin
 * Password: clinic123
 *
 * One PatientManager is created the first time this screen opens.
 * Logout passes that same object back in, so the queues stay intact.
 */
public class LoginFrame extends JFrame {

    // Predefined credentials for the class demonstration.
    private static final String VALID_USERNAME = "admin";
    private static final String VALID_PASSWORD = "clinic123";

    // Shared for the whole time the application is running.
    private final PatientManager manager;

    // Same colors as Patient Registration.
    private static final Color TEAL = new Color(44, 146, 161);
    private static final Color HEADER = new Color(22, 60, 69);
    private static final Color LOGIN_BLUE = new Color(0, 51, 204);
    private static final Color CLEAR_BLUE = new Color(204, 255, 255);

    // Use the full Swing class name. This package also has an empty
    // class named JTextField, and a short name would use that class instead.
    private javax.swing.JTextField txtUsername;
    private JPasswordField txtPassword;

    public LoginFrame() {
        this(new PatientManager());
    }

    public LoginFrame(PatientManager manager) {
        this.manager = manager;
        initComponents();
    }

    private void initComponents() {
        setTitle("Clinic Patient Queue System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(480, 520);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel background = new JPanel(new BorderLayout());
        background.setBackground(TEAL);
        background.setBorder(new EmptyBorder(24, 24, 24, 24));
        setContentPane(background);

        background.add(createHeader(), BorderLayout.NORTH);
        background.add(createLoginCard(), BorderLayout.CENTER);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BorderLayout());

        JLabel icon = new JLabel("+");
        icon.setFont(new Font("Arial", Font.BOLD, 36));
        icon.setForeground(Color.WHITE);
        icon.setOpaque(true);
        icon.setBackground(HEADER);
        icon.setHorizontalAlignment(SwingConstants.CENTER);
        icon.setPreferredSize(new Dimension(64, 64));

        JPanel iconWrap = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        iconWrap.setOpaque(false);
        iconWrap.add(icon);

        JLabel title = new JLabel("CLINIC PATIENT QUEUE SYSTEM", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Staff Login", SwingConstants.CENTER);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.WHITE);

        JPanel titles = new JPanel(new GridBagLayout());
        titles.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(12, 0, 0, 0);
        titles.add(title, gbc);
        gbc.gridy = 1;
        gbc.insets = new Insets(4, 0, 8, 0);
        titles.add(subtitle, gbc);

        header.add(iconWrap, BorderLayout.NORTH);
        header.add(titles, BorderLayout.CENTER);
        return header;
    }

    private JPanel createLoginCard() {
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 230, 235)),
                new EmptyBorder(24, 28, 24, 28)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.insets = new Insets(0, 0, 6, 0);

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setFont(new Font("Arial", Font.PLAIN, 14));
        card.add(lblUsername, gbc);

        txtUsername = new javax.swing.JTextField(18);
        txtUsername.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 14, 0);
        card.add(txtUsername, gbc);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 6, 0);
        card.add(lblPassword, gbc);

        txtPassword = new JPasswordField(18);
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 14));
        txtPassword.addActionListener(e -> login());
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 20, 0);
        card.add(txtPassword, gbc);

        JButton btnLogin = new JButton("Login");
        btnLogin.setFont(new Font("Arial", Font.BOLD, 14));
        btnLogin.setBackground(LOGIN_BLUE);
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.addActionListener(e -> login());

        JButton btnClear = new JButton("Clear");
        btnClear.setFont(new Font("Arial", Font.BOLD, 14));
        btnClear.setBackground(CLEAR_BLUE);
        btnClear.setFocusPainted(false);
        btnClear.addActionListener(e -> clearFields());

        JPanel buttons = new JPanel(new GridBagLayout());
        buttons.setOpaque(false);
        GridBagConstraints buttonConstraints = new GridBagConstraints();
        buttonConstraints.gridx = 0;
        buttonConstraints.gridy = 0;
        buttonConstraints.weightx = 1;
        buttonConstraints.fill = GridBagConstraints.HORIZONTAL;
        buttonConstraints.insets = new Insets(0, 0, 0, 8);
        buttons.add(btnLogin, buttonConstraints);
        buttonConstraints.gridx = 1;
        buttonConstraints.insets = new Insets(0, 8, 0, 0);
        buttons.add(btnClear, buttonConstraints);

        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 0, 0);
        card.add(buttons, gbc);

        return card;
    }

    /**
     * Checks the username and password.
     * A correct login opens the dashboard with the shared PatientManager.
     */
    private void login() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please complete the username and password.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (!username.equals(VALID_USERNAME) || !password.equals(VALID_PASSWORD)) {
            JOptionPane.showMessageDialog(
                    this,
                    "Incorrect username or password.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        QueueManagementDashboard dashboard = new QueueManagementDashboard(manager);
        dashboard.setVisible(true);
        dispose();
    }

    private void clearFields() {
        txtUsername.setText("");
        txtPassword.setText("");
        txtUsername.requestFocus();
    }

    /**
     * Run File on this class also starts at the login screen.
     */
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
