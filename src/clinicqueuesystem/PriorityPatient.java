
package clinicqueuesystem;

public class PriorityPatient extends Patient {

    // Stores the specific priority classification
    private String priorityType;

    // Constructor
    public PriorityPatient(String patientId, String fullName,
            int age, String birthdate, String address,
            int queueNumber, String classification,
            String gender, String priorityType) {

        super(patientId, fullName, age, birthdate,
                address, queueNumber, classification, gender);

        this.priorityType = priorityType;
    }

    // Getter
    
    public String getPriorityType() {
        return priorityType;
    }

    // Polymorphism: Overrides the parent method
    @Override
    public String getPatientType() {
        return "Priority";
    }
}
