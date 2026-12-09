
package clinicqueuesystem;
import javax.swing.*;
import java.awt.*;

    QueueManagementDashboard(PatientManager manager) {
    }

    void setVisible(boolean b) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

public class QueueManagementDashboard extends JFrame {

    private PatientManager manager;

    // Queue display fields
    private JTextField txtQueuePriorityLane1;
    private JTextField txtQueuePriorityLane2;
    private JTextField txtQueueRegularLane;
    private JTextField txtQueueRegularLane4;

    // Upcoming patient fields
    private JTextField txtQueue1;
    private JTextField txtQueue2;
    private JTextField txtQueue3;

    // Buttons
    private JButton btnLane1callnext;
    private JButton btnLane2callnext;
    private JButton btnLane3callnext;
    private JButton btnLane4callnext;
    private JButton btnRegistration;
    private JButton btnSearchPatient;

    // Colors
    private final Color HEADER_COLOR = new Color(22, 60, 69);
    private final Color LANE_COLOR = new Color(220, 248, 234);
    private final Color BUTTON_RED = new Color(204, 0, 51);
    private final Color BUTTON_BLUE = new Color(0, 0, 204);

    // Constructors
    public QueueManagementDashboard() {
        this(new PatientManager());
    }

    public QueueManagementDashboard(PatientManager manager) {

        this.manager = manager;

        initComponents();

        refreshQueues();
    }

    // Initialize JFrame
    private void initComponents() {

        setTitle("Queue Management Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 680);
        setLocationRelativeTo(null);
        setResizable(true);

        setLayout(new BorderLayout());

        // ==================================
        // HEADER
        // ==================================

        JPanel header = new JPanel();
        header.setBackground(HEADER_COLOR);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel lblHeader = new JLabel("QUEUE MANAGEMENT");
        lblHeader.setFont(new Font("Arial", Font.BOLD, 24));
        lblHeader.setForeground(Color.WHITE);

        JLabel lblTitle = new JLabel("Clinic Patient Queue System");
        lblTitle.setFont(new Font("Arial", Font.PLAIN, 14));
        lblTitle.setForeground(Color.WHITE);

        header.add(lblHeader);
        header.add(Box.createVerticalStrut(12));
        header.add(lblTitle);

        add(header, BorderLayout.NORTH);

        // ==================================
        // MAIN PANEL
        // ==================================

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(245, 245, 245));
        mainPanel.setLayout(new BorderLayout(10, 15));

        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );

        // ==================================
        // NOW SERVING / LANE PANELS
        // ==================================

        JPanel laneContainer = new JPanel(new GridLayout(1, 4, 15, 0));
        laneContainer.setBackground(new Color(245, 245, 245));

        txtQueuePriorityLane1 = new JTextField();
        txtQueuePriorityLane2 = new JTextField();
        txtQueueRegularLane = new JTextField();
        txtQueueRegularLane4 = new JTextField();

        btnLane1callnext = new JButton("Call Next");
        btnLane2callnext = new JButton("Call Next");
        btnLane3callnext = new JButton("Call Next");
        btnLane4callnext = new JButton("Call Next");

        laneContainer.add(createLanePanel(
            "PRIORITY LANE 1",
            txtQueuePriorityLane1,
            btnLane1callnext
        ));

        laneContainer.add(createLanePanel(
            "PRIORITY LANE 2",
            txtQueuePriorityLane2,
            btnLane2callnext
        ));

        laneContainer.add(createLanePanel(
            "REGULAR LANE 3",
            txtQueueRegularLane,
            btnLane3callnext
        ));

        laneContainer.add(createLanePanel(
            "REGULAR LANE 4",
            txtQueueRegularLane4,
            btnLane4callnext
        ));

        // Button events
        btnLane1callnext.addActionListener(e -> callNextPatient(1));
        btnLane2callnext.addActionListener(e -> callNextPatient(2));
        btnLane3callnext.addActionListener(e -> callNextPatient(3));
        btnLane4callnext.addActionListener(e -> callNextPatient(4));

        JLabel lblNowServing = new JLabel("Now Serving");
        lblNowServing.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel laneSection = new JPanel(new BorderLayout(5, 10));
        laneSection.setBackground(new Color(245, 245, 245));

        laneSection.add(lblNowServing, BorderLayout.NORTH);
        laneSection.add(laneContainer, BorderLayout.CENTER);

        // ==================================
        // UPCOMING PATIENTS
        // ==================================

        JPanel upcomingPanel = new JPanel();
        upcomingPanel.setBackground(new Color(245, 245, 245));
        upcomingPanel.setLayout(new BoxLayout(
            upcomingPanel, BoxLayout.Y_AXIS
        ));

        JLabel lblUpcomingPatient = new JLabel("Upcoming Patients");
        lblUpcomingPatient.setFont(new Font("Arial", Font.PLAIN, 14));

        txtQueue1 = createQueueField();
        txtQueue2 = createQueueField();
        txtQueue3 = createQueueField();

        upcomingPanel.add(lblUpcomingPatient);
        upcomingPanel.add(Box.createVerticalStrut(10));
        upcomingPanel.add(txtQueue1);
        upcomingPanel.add(Box.createVerticalStrut(8));
        upcomingPanel.add(txtQueue2);
        upcomingPanel.add(Box.createVerticalStrut(8));
        upcomingPanel.add(txtQueue3);

        // ==================================
        // ACTION BUTTONS
        // ==================================

        btnRegistration = new JButton("Register Patient");
        btnSearchPatient = new JButton("Search Patient");

        styleActionButton(btnRegistration);
        styleActionButton(btnSearchPatient);

        btnRegistration.addActionListener(e -> {

            PatientRegistration registration =
                new PatientRegistration(manager);

            registration.setLocationRelativeTo(this);
            registration.setVisible(true);

            this.dispose();
        });

        btnSearchPatient.addActionListener(
            e -> searchPatient()
        );

        JPanel actionPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 50, 30)
        );

        actionPanel.setBackground(new Color(245, 245, 245));

        actionPanel.add(btnRegistration);
        actionPanel.add(btnSearchPatient);

        // ==================================
        // BOTTOM SECTION
        // ==================================

        JPanel bottomPanel = new JPanel(new BorderLayout());

        bottomPanel.setBackground(new Color(245, 245, 245));

        bottomPanel.add(upcomingPanel, BorderLayout.WEST);
        bottomPanel.add(actionPanel, BorderLayout.CENTER);

        mainPanel.add(laneSection, BorderLayout.NORTH);
        mainPanel.add(bottomPanel, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);
    }

    // ==================================
    // CREATE LANE PANEL
    // ==================================

    private JPanel createLanePanel(
        String laneName,
        JTextField queueField,
        JButton callButton
    ) {

        JPanel panel = new JPanel();

        panel.setBackground(LANE_COLOR);

        panel.setLayout(new BoxLayout(
            panel, BoxLayout.Y_AXIS
        ));

        panel.setBorder(
            BorderFactory.createEmptyBorder(12, 10, 12, 10)
        );

        JLabel laneLabel = new JLabel(laneName);

        laneLabel.setFont(
            new Font("Arial", Font.BOLD, 17)
        );

        laneLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        queueField.setEditable(false);
        queueField.setHorizontalAlignment(JTextField.CENTER);
        queueField.setFont(new Font("Arial", Font.BOLD, 20));
        queueField.setMaximumSize(new Dimension(220, 42));
        queueField.setPreferredSize(new Dimension(180, 42));
        queueField.setAlignmentX(Component.CENTER_ALIGNMENT);

        callButton.setBackground(BUTTON_RED);
        callButton.setForeground(Color.WHITE);
        callButton.setFont(new Font("Arial", Font.BOLD, 14));
        callButton.setFocusPainted(false);
        callButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(laneLabel);
        panel.add(Box.createVerticalStrut(18));
        panel.add(queueField);
        panel.add(Box.createVerticalStrut(12));
        panel.add(callButton);

        return panel;
    }

    // ==================================
    // CREATE QUEUE FIELD
    // ==================================

    private JTextField createQueueField() {

        JTextField field = new JTextField();

        field.setEditable(false);

        field.setHorizontalAlignment(
            JTextField.CENTER
        );

        field.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        field.setMaximumSize(
            new Dimension(200, 40)
        );

        field.setPreferredSize(
            new Dimension(180, 40)
        );

        return field;
    }

    // ==================================
    // STYLE ACTION BUTTONS
    // ==================================

    private void styleActionButton(JButton button) {

        button.setBackground(BUTTON_BLUE);
        button.setForeground(Color.WHITE);

        button.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        button.setFocusPainted(false);
    }

    // ==================================
    // CALL NEXT PATIENT
    // ==================================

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
                "Patient has been called!\n"
                + "Queue Number: Q-" + patient.getQueueNumber()
            );
        }

        refreshQueues();
    }

    // ==================================
    // SEARCH PATIENT
    // ==================================

    private void searchPatient() {

        String patientId = JOptionPane.showInputDialog(
            this,
            "Enter Patient ID:"
        );

        if (patientId == null || patientId.trim().isEmpty()) {
            return;
        }

        Patient patient = manager.searchPatient(
            patientId.trim()
        );

        if (patient == null) {

            JOptionPane.showMessageDialog(
                this,
                "Patient not found in the waiting queues."
            );

        } else {

            JOptionPane.showMessageDialog(
                this,
                "Patient Found!\n"
                + "Queue Number: Q-" + patient.getQueueNumber()
            );
        }
    }

    // ==================================
    // REFRESH ALL QUEUES
    // ==================================

    private void refreshQueues() {

        displayLane(1, txtQueuePriorityLane1);
        displayLane(2, txtQueuePriorityLane2);
        displayLane(3, txtQueueRegularLane);
        displayLane(4, txtQueueRegularLane4);

        displayUpcomingPatients();
    }

    // ==================================
    // DISPLAY FIRST PATIENT IN EACH LANE
    // ==================================

    private void displayLane(
        int laneNumber,
        JTextField queueField
    ) {

        PatientQueue queue = manager.getLane(laneNumber);

        queueField.setEditable(false);

        if (queue.isEmpty()) {

            queueField.setText("");

        } else {

            Patient patient = queue.getAt(0);

            queueField.setText(
                "Q-" + patient.getQueueNumber()
            );
        }
    }

    // ==================================
    // DISPLAY UPCOMING PATIENTS
    // ==================================

    private void displayUpcomingPatients() {

        JTextField[] upcomingFields = {
            txtQueue1,
            txtQueue2,
            txtQueue3
        };

        // Clear all upcoming fields
        for (JTextField field : upcomingFields) {
            field.setText("");
        }

        int count = 0;

        // Check all four lanes
        for (int lane = 1; lane <= 4; lane++) {

            PatientQueue queue = manager.getLane(lane);

            // Skip index 0 because it is already
            // displayed in the lane's main field
            for (int i = 1; i < queue.getSize(); i++) {

                if (count >= upcomingFields.length) {
                    return;
                }

                Patient patient = queue.getAt(i);

                upcomingFields[count].setText(
                    "Q-" + patient.getQueueNumber()
                );

                count++;
            }
        }
    }

    // ==================================
    // MAIN METHOD
    // ==================================

    public static void main(String args[]) {

        try {

            for (UIManager.LookAndFeelInfo info :
                    UIManager.getInstalledLookAndFeels()) {

                if ("Nimbus".equals(info.getName())) {

                    UIManager.setLookAndFeel(
                        info.getClassName()
                    );

                    break;
                }
            }

        } catch (Exception ex) {

            ex.printStackTrace();
        }

        java.awt.EventQueue.invokeLater(() -> {

            new QueueManagementDashboard().setVisible(true);

        });
    }
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane3 = new javax.swing.JScrollPane();
        btnSearchPatient = new javax.swing.JButton();
        btnRegistration = new javax.swing.JButton();
        lblUpcomingPatient = new javax.swing.JLabel();
        lblNowServing = new javax.swing.JLabel();
        txtQueue1 = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        lblHeader = new javax.swing.JLabel();
        lblTitle = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        txtQueuePriorityLane1 = new javax.swing.JTextField();
        btnLane1callnext = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        txtQueue1Lane4 = new javax.swing.JTextField();
        jPanel4 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        txtQueuePriorityLane2 = new javax.swing.JTextField();
        btnLane2callnext = new javax.swing.JButton();
        txtQueue2 = new javax.swing.JTextField();
        txtQueue3 = new javax.swing.JTextField();
        jPanel5 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        btnLane3callnext = new javax.swing.JButton();
        txtQueueRegularLane = new javax.swing.JTextField();
        jPanel6 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        txtQueueRegularLane4 = new javax.swing.JTextField();
        btnLane4callnext = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(0, 153, 204));

        btnSearchPatient.setBackground(new java.awt.Color(0, 0, 204));
        btnSearchPatient.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSearchPatient.setForeground(new java.awt.Color(255, 255, 255));
        btnSearchPatient.setText("Search Patient");
        btnSearchPatient.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchPatientActionPerformed(evt);
            }
        });

        btnRegistration.setBackground(new java.awt.Color(0, 0, 204));
        btnRegistration.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnRegistration.setForeground(new java.awt.Color(255, 255, 255));
        btnRegistration.setText("Register Patient");
        btnRegistration.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrationActionPerformed(evt);
            }
        });

        lblUpcomingPatient.setText("Upcoming Patients");

        lblNowServing.setText("Now Serving");

        txtQueue1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtQueue1ActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(22, 60, 69));
        jPanel1.setToolTipText("");

        lblHeader.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblHeader.setForeground(new java.awt.Color(255, 255, 255));
        lblHeader.setText("QUEUE MANAGEMENT");

        lblTitle.setBackground(new java.awt.Color(255, 255, 255));
        lblTitle.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("Clinic Patient Queue System");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 318, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lblHeader, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(51, 560, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(lblHeader, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTitle)
                .addContainerGap(8, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(220, 248, 234));

        jLabel4.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("PRIORTY LANE 1");

        txtQueuePriorityLane1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtQueuePriorityLane1ActionPerformed(evt);
            }
        });

        btnLane1callnext.setBackground(new java.awt.Color(204, 0, 51));
        btnLane1callnext.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnLane1callnext.setForeground(new java.awt.Color(255, 255, 255));
        btnLane1callnext.setText("Call Next");
        btnLane1callnext.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLane1callnextActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtQueuePriorityLane1)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(btnLane1callnext)))
                .addContainerGap(21, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addGap(18, 18, 18)
                .addComponent(txtQueuePriorityLane1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addComponent(btnLane1callnext)
                .addContainerGap())
        );

        jPanel3.setBackground(new java.awt.Color(227, 252, 240));

        jLabel5.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("PRIORITY LANE 2");

        txtQueue1Lane4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtQueue1Lane4ActionPerformed(evt);
            }
        });

        jPanel4.setBackground(new java.awt.Color(227, 252, 240));

        jLabel8.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("PRIORITY LANE 2");

        txtQueuePriorityLane2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtQueuePriorityLane2ActionPerformed(evt);
            }
        });

        btnLane2callnext.setBackground(new java.awt.Color(204, 0, 51));
        btnLane2callnext.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnLane2callnext.setForeground(new java.awt.Color(255, 255, 255));
        btnLane2callnext.setText("Call Next");
        btnLane2callnext.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLane2callnextActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtQueuePriorityLane2)))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addComponent(btnLane2callnext)))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtQueuePriorityLane2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnLane2callnext)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtQueue1Lane4))
                .addContainerGap(42, Short.MAX_VALUE))
            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel3Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtQueue1Lane4, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel3Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        txtQueue2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtQueue2ActionPerformed(evt);
            }
        });

        txtQueue3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtQueue3ActionPerformed(evt);
            }
        });

        jPanel5.setBackground(new java.awt.Color(227, 252, 240));

        jLabel6.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("REGULAR LANE 3");

        btnLane3callnext.setBackground(new java.awt.Color(204, 0, 51));
        btnLane3callnext.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnLane3callnext.setForeground(new java.awt.Color(255, 255, 255));
        btnLane3callnext.setText("Call Next");
        btnLane3callnext.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLane3callnextActionPerformed(evt);
            }
        });

        txtQueueRegularLane.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtQueueRegularLaneActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addComponent(btnLane3callnext)
                .addContainerGap(55, Short.MAX_VALUE))
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtQueueRegularLane)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtQueueRegularLane, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnLane3callnext)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel6.setBackground(new java.awt.Color(227, 252, 240));

        jLabel7.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("REGULAR LANE 4");

        txtQueueRegularLane4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtQueueRegularLane4ActionPerformed(evt);
            }
        });

        btnLane4callnext.setBackground(new java.awt.Color(204, 0, 51));
        btnLane4callnext.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnLane4callnext.setForeground(new java.awt.Color(255, 255, 255));
        btnLane4callnext.setText("Call Next");
        btnLane4callnext.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLane4callnextActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel7))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addComponent(btnLane4callnext))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(txtQueueRegularLane4, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtQueueRegularLane4, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnLane4callnext)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtQueue3, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(txtQueue1, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtQueue2, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblUpcomingPatient, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnSearchPatient)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(22, 22, 22)
                                .addComponent(btnRegistration)
                                .addGap(78, 78, 78))))
                    .addComponent(lblNowServing, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblNowServing)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(lblUpcomingPatient)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtQueue1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtQueue2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtQueue3, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(61, 61, 61))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnSearchPatient)
                            .addComponent(btnRegistration))
                        .addGap(74, 74, 74))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLane1callnextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLane1callnextActionPerformed
        callNextPatient(1);
    }//GEN-LAST:event_btnLane1callnextActionPerformed

    private void btnRegistrationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrationActionPerformed
            PatientRegistration registration =
                new PatientRegistration(manager);

        registration.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnRegistrationActionPerformed

    private void btnSearchPatientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchPatientActionPerformed
            String patientId = javax.swing.JOptionPane.showInputDialog(
                this,
                "Enter Patient ID:"
            );

            if (patientId == null || patientId.trim().isEmpty()) {
                return;
            }

            Patient patient = manager.searchPatient(patientId.trim());

            if (patient == null) {

                javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Patient not found in the waiting queues."
                );

            } else {

                javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Patient Found!\n"
                    + "Patient ID: " + patient.getPatientId()
                    + "\nQueue Number: " + patient.getQueueNumber()
                );
    }//GEN-LAST:event_btnSearchPatientActionPerformed
    
    }
    private void btnLane2callnextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLane2callnextActionPerformed
        callNextPatient(2);
    }//GEN-LAST:event_btnLane2callnextActionPerformed

    private void btnLane4callnextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLane4callnextActionPerformed
        callNextPatient(4);
    }//GEN-LAST:event_btnLane4callnextActionPerformed

    private void btnLane3callnextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLane3callnextActionPerformed
        callNextPatient(3);
    }//GEN-LAST:event_btnLane3callnextActionPerformed

    private void txtQueuePriorityLane1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtQueuePriorityLane1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtQueuePriorityLane1ActionPerformed

    private void txtQueueRegularLane4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtQueueRegularLane4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtQueueRegularLane4ActionPerformed

    private void txtQueue1Lane4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtQueue1Lane4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtQueue1Lane4ActionPerformed

    private void txtQueueRegularLaneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtQueueRegularLaneActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtQueueRegularLaneActionPerformed

    private void txtQueue1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtQueue1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtQueue1ActionPerformed

    private void txtQueue2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtQueue2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtQueue2ActionPerformed

    private void txtQueue3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtQueue3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtQueue3ActionPerformed

    private void txtQueuePriorityLane2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtQueuePriorityLane2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtQueuePriorityLane2ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            ex.printStackTrace();
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new QueueManagementDashboard().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLane1callnext;
    private javax.swing.JButton btnLane2callnext;
    private javax.swing.JButton btnLane3callnext;
    private javax.swing.JButton btnLane4callnext;
    private javax.swing.JButton btnRegistration;
    private javax.swing.JButton btnSearchPatient;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblNowServing;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblUpcomingPatient;
    private javax.swing.JTextField txtQueue1;
    private javax.swing.JTextField txtQueue1Lane4;
    private javax.swing.JTextField txtQueue2;
    private javax.swing.JTextField txtQueue3;
    private javax.swing.JTextField txtQueuePriorityLane1;
    private javax.swing.JTextField txtQueuePriorityLane2;
    private javax.swing.JTextField txtQueueRegularLane;
    private javax.swing.JTextField txtQueueRegularLane4;
    // End of variables declaration//GEN-END:variables
