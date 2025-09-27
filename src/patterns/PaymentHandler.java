package patterns;

import javax.swing.JOptionPane;
import model.MySQL;

public class PaymentHandler implements ClaimHandler {
    private ClaimHandler nextHandler;

    @Override
    public void setNext(ClaimHandler handler) {
        this.nextHandler = handler;
    }

    @Override
    public void handleClaim(InsuranceClaim claim) {
        if (!claim.isApproved()) {
            System.out.println("PaymentHandler: Skipping as claim " + claim.getBillId() + " is not approved.");
            return;
        }

        System.out.println("PaymentHandler: Processing payment for Claim ID " + claim.getBillId());

        try {
            double insurancePaid = claim.getApprovedAmount();
            double patientOwes = claim.getRequestedAmount() - insurancePaid;
            if (patientOwes < 0) patientOwes = 0;

            String updateBillingSql = "UPDATE `billing` SET " +
                                      "`insurance_amount` = " + insurancePaid + ", " +
                                      "`patient_amount` = " + patientOwes + ", " +
                                      "`payment_status` = 'Pending' " +
                                      "WHERE `billl_id` = " + claim.getBillId();
            MySQL.excute(updateBillingSql);
            
            claim.setStatus("Processed");

            if (nextHandler != null) {
                nextHandler.handleClaim(claim);
            }
        } catch (Exception e) {
            claim.setStatus("Rejected");
            claim.setRejectionReason("Error during payment processing: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Error processing payment for claim " + claim.getBillId() + ".", "Payment Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}