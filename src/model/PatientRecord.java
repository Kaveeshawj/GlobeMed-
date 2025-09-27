package model;

public class PatientRecord {
    
    private String patientId;
    private String firstName;
    private String lastName;
    private String address; // sensitive
    private String contactNumber; // sensitive

    // Constructor for the data
    public PatientRecord(String patientId, String firstName, String lastName, String address, String contactNumber) {
        this.patientId = patientId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.contactNumber = contactNumber;
    }
    
    // Getters and setters for all data fields
    public String getPatientId() { return patientId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

}