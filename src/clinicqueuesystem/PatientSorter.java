
package clinicqueuesystem;

public class PatientSorter {

    // 1. INSERTION SORT - Queue Number (Ascending)
    public static void insertionSortByQueueNumber(Patient[] patients) {

        for (int i = 1; i < patients.length; i++) {

            Patient key = patients[i];
            int j = i - 1;

            while (j >= 0 &&
                   patients[j].getQueueNumber() > key.getQueueNumber()) {

                patients[j + 1] = patients[j];
                j--;
            }

            patients[j + 1] = key;
        }
    }

    // 2. SELECTION SORT - Patient ID (Alphabetical)
    public static void selectionSortByPatientID(Patient[] patients) {

        for (int i = 0; i < patients.length - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < patients.length; j++) {

                if (patients[j].getPatientId().compareToIgnoreCase(
                    patients[minIndex].getPatientId()) < 0) {

                    minIndex = j;
                }
            }

            Patient temp = patients[minIndex];
            patients[minIndex] = patients[i];
            patients[i] = temp;
        }
    }

    // 3. BUBBLE SORT - Priority Patients First
    public static void bubbleSortByPriority(Patient[] patients) {

        for (int i = 0; i < patients.length - 1; i++) {

            for (int j = 0; j < patients.length - i - 1; j++) {

                int firstRank =
                    patients[j] instanceof PriorityPatient ? 0 : 1;

                int secondRank =
                    patients[j + 1] instanceof PriorityPatient ? 0 : 1;

                if (firstRank > secondRank) {

                    Patient temp = patients[j];

                    patients[j] = patients[j + 1];
                    patients[j + 1] = temp;
                }
            }
        }
    }
}
