package patterns;

import javax.swing.JOptionPane;
import patterns.ClaimHandler;

public class ValidationHandler implements ClaimHandler {
    private ClaimHandler nextHandler;

    @Override
    public void setNext(ClaimHandler handler) {
        this.nextHandler = handler;
    }

    @Override
    public void handleClaim(InsuranceClaim claim) {
        System.out.println("ValidationHandler: Validating claim for Bill ID " + claim.getBillId());

        boolean valid = (claim.getBillId() > 0 && 
                         claim.getPatientId() != null && !claim.getPatientId().isEmpty() &&
                         claim.getInsuranceId() > 0 && 
                         claim.getPolicyNumber() != null && !claim.getPolicyNumber().isEmpty() &&
                         claim.getRequestedAmount() > 0);

        if (valid) {
            claim.setStatus("Validated");
            System.out.println("ValidationHandler: Claim " + claim.getBillId() + " validated successfully. Passing to next handler.");
            if (nextHandler != null) {
                nextHandler.handleClaim(claim);
            }
        } else {
            claim.setStatus("Rejected");
            claim.setRejectionReason("Missing or invalid claim information.");
            JOptionPane.showMessageDialog(null, "Claim Validation Failed: Missing information.", "Claim Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}