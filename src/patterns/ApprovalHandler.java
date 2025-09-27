package patterns;

import javax.swing.JOptionPane;
import patterns.ClaimHandler;

public class ApprovalHandler implements ClaimHandler {
    private ClaimHandler nextHandler;

    @Override
    public void setNext(ClaimHandler handler) {
        this.nextHandler = handler;
    }

    @Override
    public void handleClaim(InsuranceClaim claim) {
        if (claim.isRejected()) {
            System.out.println("ApprovalHandler: Skipping as claim " + claim.getBillId() + " is already rejected.");
            return;
        }

        System.out.println("ApprovalHandler: Processing approval for Claim ID " + claim.getBillId());

        double coveragePercentage = 0.80;
        double approvedAmount = claim.getRequestedAmount() * coveragePercentage;

        if (approvedAmount > 0) {
            claim.setApprovedAmount(approvedAmount);
            claim.setStatus("Approved");
            JOptionPane.showMessageDialog(null, "Claim " + claim.getBillId() + " Approved for Rs. " + String.format("%.2f", approvedAmount), "Claim Status", JOptionPane.INFORMATION_MESSAGE);
            System.out.println("ApprovalHandler: Claim " + claim.getBillId() + " approved. Passing to next handler.");
            if (nextHandler != null) {
                nextHandler.handleClaim(claim);
            }
        } else {
            claim.setStatus("Rejected");
            claim.setRejectionReason("Claim amount not approved by insurance.");
            JOptionPane.showMessageDialog(null, "Claim " + claim.getBillId() + " Rejected during approval.", "Claim Status", JOptionPane.ERROR_MESSAGE);
        }
    }
}