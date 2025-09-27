
package security;

import model.PatientRecord;

public abstract class PatientDataDecorator implements SecurePatientData  {
    protected PatientRecord decoratedRecord;

    public PatientDataDecorator(PatientRecord decoratedRecord) {
        this.decoratedRecord = decoratedRecord;
    }

    // Default methods that pass calls to the decorated object
    @Override
    public String getPatientId() { return decoratedRecord.getPatientId(); }
    @Override
    public String getFirstName() { return decoratedRecord.getFirstName(); }
    @Override
    public String getLastName() { return decoratedRecord.getLastName(); }
    
}