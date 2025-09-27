package patterns;

import javax.swing.JTextArea;
import model.FinancialRecord;
import java.sql.ResultSet;
import model.MySQL;
import model.Patient;
import security.DataEncryptionDecorator;

public class DiagnosticResultsVisitor implements ReportVisitor {

    private JTextArea outputArea;
    private String patientId;

    public DiagnosticResultsVisitor(JTextArea outputArea, String patientId) {
        this.outputArea = outputArea;
        this.patientId = patientId;
    }

    @Override
    public void visit(Patient patient) {
    }

    @Override
    public void visit(FinancialRecord record) {
    }

@Override
    public void visit(DiagnosticResult result) {
        try {
            // Corrected: The SQL query and decryption logic are correct.
            String sql = "SELECT `diagnosis`, `vitals`, `careNotes` FROM `patient` WHERE `patient_id` = '" + this.patientId + "'";
            ResultSet resultSet = MySQL.excute(sql);

            if (resultSet.next()) {
                String encryptedDiagnosis = resultSet.getString("diagnosis");
                String encryptedVitals = resultSet.getString("vitals");
                String encryptedCareNotes = resultSet.getString("careNotes");

                String decryptedDiagnosis = (encryptedDiagnosis != null) ? DataEncryptionDecorator.decryptString(encryptedDiagnosis) : "N/A";
                String decryptedVitals = (encryptedVitals != null) ? DataEncryptionDecorator.decryptString(encryptedVitals) : "N/A";
                String decryptedCareNotes = (encryptedCareNotes != null) ? DataEncryptionDecorator.decryptString(encryptedCareNotes) : "N/A";

                outputArea.append("--- Diagnostic Results Report ---\n\n");
                outputArea.append("Patient ID: " + this.patientId + "\n");
                outputArea.append("Diagnosis: " + decryptedDiagnosis + "\n");
                outputArea.append("Vitals: " + decryptedVitals + "\n");
                outputArea.append("Care Notes: " + decryptedCareNotes + "\n");
                outputArea.append("\n");
            } else {
                outputArea.append("No diagnostic records found for patient ID: " + this.patientId + "\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
            outputArea.append("Error fetching or decrypting data for patient ID: " + this.patientId + "\n");
        }
    }
}   
