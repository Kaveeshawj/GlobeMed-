package patterns;

import javax.swing.JTextArea;
import java.sql.ResultSet;
import model.FinancialRecord;
import model.MySQL;
import model.Patient;
import security.DataEncryptionDecorator;

public class PatientTreatmentSummaryVisitor implements ReportVisitor {

    private JTextArea outputArea;
    private String patientId;

    public PatientTreatmentSummaryVisitor(JTextArea outputArea, String patientId) {
        this.outputArea = outputArea;
        this.patientId = patientId;
    }

    @Override
    public void visit(Patient patient) {
        if (patient.getPatientId().equals(this.patientId)) {
            outputArea.append("--- Patient Treatment Summary Report ---\n\n");
            outputArea.append("Patient ID: " + patient.getPatientId() + "\n");
            outputArea.append("Name: " + patient.getName() + "\n");
            String contact = patient.getContact();
            String decryptedContact = (contact != null) ? DataEncryptionDecorator.decryptString(contact) : "N/A";
            outputArea.append("Contact: " + decryptedContact + "\n\n");
            try {
                String sql = "SELECT `diagnosis`, `prescription`, `vitals`, `careNotes` FROM `patient` WHERE `patient_id` = '" + patient.getPatientId() + "'";
                ResultSet resultSet = MySQL.excute(sql);

                if (resultSet.next()) {
                    String encryptedDiagnosis = resultSet.getString("diagnosis");
                    String encryptedPrescription = resultSet.getString("prescription");
                    String encryptedVitals = resultSet.getString("vitals");
                    String encryptedCareNotes = resultSet.getString("careNotes");

                    String diagnosis = (encryptedDiagnosis != null) ? DataEncryptionDecorator.decryptString(encryptedDiagnosis) : "N/A";
                    String prescription = (encryptedPrescription != null) ? DataEncryptionDecorator.decryptString(encryptedPrescription) : "N/A";
                    String vitals = (encryptedVitals != null) ? DataEncryptionDecorator.decryptString(encryptedVitals) : "N/A";
                    String careNotes = (encryptedCareNotes != null) ? DataEncryptionDecorator.decryptString(encryptedCareNotes) : "N/A";

                    outputArea.append("Medical Details:\n");
                    outputArea.append("Diagnosis: " + diagnosis + "\n");
                    outputArea.append("Prescription: " + prescription + "\n");
                    outputArea.append("Vitals: " + vitals + "\n");
                    outputArea.append("Care Notes: " + careNotes + "\n");

                } else {
                    outputArea.append("No medical records found for this patient.\n");
                }
            } catch (Exception e) {
                e.printStackTrace();
                outputArea.append("Error fetching or decrypting medical data.\n");
            }
            outputArea.append("\n");
        }
    }

    @Override
    public void visit(FinancialRecord record) {
    }

    @Override
    public void visit(DiagnosticResult result) {
    }
}
