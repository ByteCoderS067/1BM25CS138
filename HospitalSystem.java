import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class PatientRecord<T1, T2> {
    T1 patientID;
    T2 doctorAssigned;

    void addRecord(T1 id, T2 doc) {
        patientID = id;
        doctorAssigned = doc;
    }

    void displayRecord() {
        System.out.println("Patient ID: " + patientID + " | Doctor: " + doctorAssigned);
    }
}

public class HospitalSystem {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // Alphanumeric patient ID (String, String)
        PatientRecord<String, String> p1 = new PatientRecord<>();
        System.out.print("Enter Patient 1 Alphanumeric ID: ");
        String id1 = br.readLine();
        System.out.print("Enter Doctor Name: ");
        String doc1 = br.readLine();
        p1.addRecord(id1, doc1);

        // Numeric patient ID (Integer, String)
        PatientRecord<Integer, String> p2 = new PatientRecord<>();
        System.out.print("\nEnter Patient 2 Numeric ID: ");
        int id2 = Integer.parseInt(br.readLine());
        System.out.print("Enter Doctor Name: ");
        String doc2 = br.readLine();
        p2.addRecord(id2, doc2);

        System.out.println("\nPatient Records:");
        p1.displayRecord();
        p2.displayRecord();
    }
}
