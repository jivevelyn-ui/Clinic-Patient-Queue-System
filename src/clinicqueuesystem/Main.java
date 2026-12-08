package clinicqueuesystem;

public class Main {

    public static void main(String[] args) {

        PatientManager manager = new PatientManager();

        java.awt.EventQueue.invokeLater(() -> {

            new QueueManagementDashboard(manager)
                    .setVisible(true);

        });
        
                Patient patient1 = new PriorityPatient(
            "P001", "John", 25, "2001-01-01",
            "Manolo Fortich", 1001, "Adult",
            "Male", "Senior Citizen"
        );

        Patient patient2 = new RegularPatient(
            "P002", "Mary", 20, "2006-01-01",
            "Malaybalay", 1002, "Adult", "Female"
        );

        System.out.println(patient1.getPatientType());
        System.out.println(patient2.getPatientType());
            }
}