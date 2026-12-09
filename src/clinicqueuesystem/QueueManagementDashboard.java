package clinicqueuesystem;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

/**
 * Staff screen for the four clinic lanes.
 * The lanes stay in PatientQueue circular arrays.
 * Sorting only changes a copied display array.
 */
public class QueueManagementDashboard extends JFrame {

    private final PatientManager manager;

    private final Color HEADER_COLOR = new Color(22, 60, 69);
    private final Color PAGE_COLOR = new Color(245, 248, 250);
    private final Color TEXT_COLOR = new Color(30, 40, 50);
    private final Color BUTTON_RED = new Color(204, 0, 51);
    private final Color BUTTON_BLUE = new Color(0, 0, 204);

    // Full Swing name: this package also contains an empty class named JTextField.
    private javax.swing.JTextField txtQueuePriorityLane1;
    private javax.swing.JTextField txtQueuePriorityLane2;
    private javax.swing.JTextField txtQueueRegularLane3;
    private javax.swing.JTextField txtQueueRegularLane4;
    private javax.swing.JTextField txtUpcoming1;
    private javax.swing.JTextField txtUpcoming2;
    private javax.swing.JTextField txtUpcoming3;

    public QueueManagementDashboard(PatientManager manager) {
        this.manager = manager;
        initComponents();
        refreshQueues();
    }

    private void initComponents() {
        setTitle("Queue Management Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1120, 720);
        setMinimumSize(new Dimension(980, 640));
        setLocationRelativeTo(null);

        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(PAGE_COLOR);
        setContentPane(page);

        page.add(createHeader(), BorderLayout.NORTH);
        page.add(createBody(), BorderLayout.CENTER);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout(16, 0));
        header.setBackground(HEADER_COLOR);
        header.setBorder(new EmptyBorder(16, 24, 16, 24));

        JLabel title = new JLabel("QUEUE MANAGEMENT");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Clinic Patient Queue System");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.WHITE);

        JPanel titles = new JPanel();
        titles.setOpaque(false);
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));
        titles.add(title);
        titles.add(Box.createVerticalStrut(4));
        titles.add(subtitle);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setFont(new Font("Arial", Font.BOLD, 14));
        btnLogout.setBackground(new Color(204, 255, 255));
        btnLogout.setForeground(TEXT_COLOR);
        btnLogout.setFocusPainted(false);
        btnLogout.setOpaque(true);
        btnLogout.setPreferredSize(new Dimension(120, 40));
        btnLogout.addActionListener(e -> logout());

        header.add(titles, BorderLayout.WEST);
        header.add(btnLogout, BorderLayout.EAST);
        return header;
    }

    private JPanel createBody() {
        JPanel body = new JPanel();
        body.setOpaque(false);
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBorder(new EmptyBorder(18, 24, 18, 24));

        body.add(createSectionTitle("Now Serving"));
        body.add(Box.createVerticalStrut(10));
        body.add(createLaneRow());
        body.add(Box.createVerticalStrut(22));
        body.add(createSectionTitle("Upcoming Patients"));
        body.add(Box.createVerticalStrut(10));
        body.add(createUpcomingCard());
        body.add(Box.createVerticalStrut(22));
        body.add(createSectionTitle("Actions"));
        body.add(Box.createVerticalStrut(10));
        body.add(createActionRow());
        body.add(Box.createVerticalGlue());
        return body;
    }

    private JLabel createSectionTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        label.setForeground(TEXT_COLOR);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JPanel createLaneRow() {
        txtQueuePriorityLane1 = createQueueField(32);
        txtQueuePriorityLane2 = createQueueField(32);
        txtQueueRegularLane3 = createQueueField(32);
        txtQueueRegularLane4 = createQueueField(32);

        JButton btnLane1 = createCallButton();
        JButton btnLane2 = createCallButton();
        JButton btnLane3 = createCallButton();
        JButton btnLane4 = createCallButton();

        btnLane1.addActionListener(e -> callNextPatient(1));
        btnLane2.addActionListener(e -> callNextPatient(2));
        btnLane3.addActionListener(e -> callNextPatient(3));
        btnLane4.addActionListener(e -> callNextPatient(4));

        JPanel row = new JPanel(new GridLayout(1, 4, 16, 0));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setPreferredSize(new Dimension(1040, 210));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 220));
        row.add(createLaneCard("PRIORITY LANE 1", txtQueuePriorityLane1, btnLane1));
        row.add(createLaneCard("PRIORITY LANE 2", txtQueuePriorityLane2, btnLane2));
        row.add(createLaneCard("REGULAR LANE 3", txtQueueRegularLane3, btnLane3));
        row.add(createLaneCard("REGULAR LANE 4", txtQueueRegularLane4, btnLane4));
        return row;
    }

    private JPanel createLaneCard(String laneName, javax.swing.JTextField queueField, JButton callButton) {
        JPanel card = new JPanel(new BorderLayout(0, 12));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 222, 228)),
                new EmptyBorder(16, 14, 16, 14)
        ));

        JLabel title = new JLabel(laneName, SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 15));
        title.setForeground(TEXT_COLOR);

        card.add(title, BorderLayout.NORTH);
        card.add(queueField, BorderLayout.CENTER);
        card.add(callButton, BorderLayout.SOUTH);
        return card;
    }

    private JPanel createUpcomingCard() {
        txtUpcoming1 = createQueueField(22);
        txtUpcoming2 = createQueueField(22);
        txtUpcoming3 = createQueueField(22);

        JPanel card = new JPanel(new GridLayout(1, 3, 16, 0));
        card.setBackground(Color.WHITE);
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 222, 228)),
                new EmptyBorder(16, 16, 16, 16)
        ));
        card.setPreferredSize(new Dimension(1040, 110));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));

        card.add(createUpcomingColumn("Next 1", txtUpcoming1));
        card.add(createUpcomingColumn("Next 2", txtUpcoming2));
        card.add(createUpcomingColumn("Next 3", txtUpcoming3));
        return card;
    }

    private JPanel createUpcomingColumn(String caption, javax.swing.JTextField field) {
        JPanel column = new JPanel(new BorderLayout(0, 6));
        column.setOpaque(false);

        JLabel label = new JLabel(caption, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.PLAIN, 13));
        label.setForeground(TEXT_COLOR);

        column.add(label, BorderLayout.NORTH);
        column.add(field, BorderLayout.CENTER);
        return column;
    }

    private JPanel createActionRow() {
        JButton btnRegister = createActionButton("Register Patient");
        JButton btnSearch = createActionButton("Search Patient");
        JButton btnSort = createActionButton("Sort Patients by Priority");

        btnRegister.addActionListener(e -> openRegistration());
        btnSearch.addActionListener(e -> openSearch());
        btnSort.addActionListener(e -> sortPatientsByPriority());

        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 0));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 56));
        row.add(btnRegister);
        row.add(btnSearch);
        row.add(btnSort);
        return row;
    }

    private javax.swing.JTextField createQueueField(int fontSize) {
        javax.swing.JTextField field = new javax.swing.JTextField();
        field.setEditable(false);
        field.setHorizontalAlignment(SwingConstants.CENTER);
        field.setFont(new Font("Arial", Font.BOLD, fontSize));
        field.setForeground(TEXT_COLOR);
        field.setBackground(PAGE_COLOR);
        return field;
    }

    private JButton createCallButton() {
        JButton button = new JButton("Call Next");
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(BUTTON_RED);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setPreferredSize(new Dimension(140, 38));
        return button;
    }

    private JButton createActionButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(BUTTON_BLUE);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setPreferredSize(new Dimension(230, 42));
        return button;
    }

    private void openRegistration() {
        PatientRegistration registration = new PatientRegistration(manager);
        registration.setLocationRelativeTo(this);
        registration.setVisible(true);
        dispose();
    }

    private void openSearch() {
        SearchPatient search = new SearchPatient(manager);
        search.setLocationRelativeTo(this);
        search.setVisible(true);
        dispose();
    }

    /**
     * Bubble sort is applied to a new array from PatientManager.
     * The four circular queues keep their original order.
     * getPatientType() runs the subclass method for each object.
     */
    private void sortPatientsByPriority() {
        Patient[] patients = manager.getAllPatients();

        if (patients.length == 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "There are no registered patients to sort.",
                    "Sort Patients by Priority",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        PatientSorter.bubbleSortByPriority(patients);

        StringBuilder report = new StringBuilder();
        report.append(String.format("%-24s %-14s %-12s %s%n",
                "Patient Name", "Patient ID", "Type", "Queue"));
        report.append("------------------------------------------------------------------\n");

        for (int i = 0; i < patients.length; i++) {
            Patient patient = patients[i];
            report.append(String.format("%-24s %-14s %-12s Q-%d%n",
                    patient.getFullName(),
                    patient.getPatientId(),
                    patient.getPatientType(),
                    patient.getQueueNumber()));
        }

        report.append("\nPriority patients are listed first.");
        report.append("\nThis list is for display only. The four lanes were not changed.");

        JTextArea area = new JTextArea(report.toString(), 14, 52);
        area.setEditable(false);
        area.setFont(new Font("Consolas", Font.PLAIN, 13));
        area.setForeground(TEXT_COLOR);

        JOptionPane.showMessageDialog(
                this,
                new JScrollPane(area),
                "Sort Patients by Priority",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void logout() {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to log out?",
                "Logout",
                JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        new LoginFrame(manager).setVisible(true);
        dispose();
    }

    private void callNextPatient(int laneNumber) {
        Patient patient = manager.callNextPatient(laneNumber);

        if (patient == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "No waiting patients in Lane " + laneNumber + "."
            );
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Patient has been called!\nQueue Number: Q-" + patient.getQueueNumber()
            );
        }

        refreshQueues();
    }

    private void refreshQueues() {
        displayLane(1, txtQueuePriorityLane1);
        displayLane(2, txtQueuePriorityLane2);
        displayLane(3, txtQueueRegularLane3);
        displayLane(4, txtQueueRegularLane4);
        displayUpcomingPatients();
    }

    private void displayLane(int laneNumber, javax.swing.JTextField queueField) {
        PatientQueue queue = manager.getLane(laneNumber);
        queueField.setEditable(false);

        if (queue == null || queue.isEmpty()) {
            queueField.setText("--");
        } else {
            queueField.setText("Q-" + queue.getAt(0).getQueueNumber());
        }
    }

    /**
     * Shows the next three waiting queue numbers after the patient
     * already shown on each lane card. Names and IDs stay hidden.
     */
    private void displayUpcomingPatients() {
        javax.swing.JTextField[] upcomingFields = {
            txtUpcoming1, txtUpcoming2, txtUpcoming3
        };

        for (int i = 0; i < upcomingFields.length; i++) {
            upcomingFields[i].setText("--");
        }

        int count = 0;

        for (int lane = 1; lane <= 4 && count < upcomingFields.length; lane++) {
            PatientQueue queue = manager.getLane(lane);

            for (int i = 1; i < queue.getSize() && count < upcomingFields.length; i++) {
                Patient patient = queue.getAt(i);
                upcomingFields[count].setText("Q-" + patient.getQueueNumber());
                count++;
            }
        }
    }
}
