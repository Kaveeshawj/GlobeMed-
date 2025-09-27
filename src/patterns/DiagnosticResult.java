
package patterns;

public class DiagnosticResult {
    private String patientId;
    private String diagnosis;
    private String vitals;
    private String careNotes;

    public DiagnosticResult(String patientId, String diagnosis, String vitals, String careNotes) {
        this.patientId = patientId;
        this.diagnosis = diagnosis;
        this.vitals = vitals;
        this.careNotes = careNotes;
    }

    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }
    
    // Getters for all fields
    public String getPatientId() { return patientId; }
    public String getDiagnosis() { return diagnosis; }
    public String getVitals() { return vitals; }
    public String getCareNotes() { return careNotes; }
}