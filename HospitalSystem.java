import java.io.*;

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

        PatientRecord<String, String> p1 = new PatientRecord<>();
        System.out.print("Enter Alphanumeric ID & Doctor Name: ");
        p1.addRecord(br.readLine(), br.readLine());

        PatientRecord<String, String> p2 = new PatientRecord<>();
        System.out.print("Enter Numeric ID (as String) & Doctor Name: ");
        p2.addRecord(br.readLine(), br.readLine());

        System.out.println("\n--- Patient Records ---");
        p1.displayRecord();
        p2.displayRecord();
    }
}
