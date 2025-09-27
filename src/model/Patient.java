
package model;

import patterns.ReportVisitor;


public class Patient {
    private String patientId;
    private String name;
    private String contact;
    

    public Patient(String patientId, String name, String contact) {
        this.patientId = patientId;
        this.name = name;
        this.contact = contact;
    }

    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }
    
    // Getters for all fields
    public String getPatientId() { return patientId; }
    public String getName() { return name; }
    public String getContact() { return contact; }
}
