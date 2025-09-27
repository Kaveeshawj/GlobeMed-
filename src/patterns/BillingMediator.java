// Corrected patterns.BillingMediator file
package patterns;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.MySQL;
import patterns.Bill;

public class BillingMediator {

    private BillingFactory billingStrategy;

    public void setBillingStrategy(BillingFactory strategy) {
        this.billingStrategy = strategy;
    }

    public Bill generateInvoice(String patientId, int appointmentId, List<Service> services) {
        try {
            if (services.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No services to bill. Invoice not generated.", "Error", JOptionPane.ERROR_MESSAGE);
                return null;
            }

            String insertBillSql = "INSERT INTO `billing`(`appointment_id`, `Patient_patient_id`, `total`, `billingDate`) "
                    + "VALUES(" + appointmentId + ", '" + patientId + "', 0, NOW())";
            MySQL.excute(insertBillSql);

             ResultSet generatedKeys = MySQL.excute("SELECT LAST_INSERT_ID()");                 
             int billId = -1;
            if (generatedKeys.next()) {
                billId = generatedKeys.getInt(1);
            }

            if (billId == -1) {
                throw new Exception("Could not retrieve the generated Bill ID.");
            }

            double totalAmount = 0.0;

            // STEP 2: Insert each service into the billing_item table and calculate total
            for (Service service : services) {
                String insertItemSql = "INSERT INTO `billing_item`(`billl_id`, `service_id`, `description`, `amount`) "
                        + "VALUES(" + billId + ", " + service.getServiceId() + ", '" + service.getDescription() + "', " + service.getAmount() + ")";
                MySQL.excute(insertItemSql);
                totalAmount += service.getAmount();
            }

            if (totalAmount == 0) {
                JOptionPane.showMessageDialog(null, "Total amount is 0. Invoice not generated.", "Error", JOptionPane.ERROR_MESSAGE);
                return null;
            }

            String updateTotalSql = "UPDATE `billing` SET `total` = " + totalAmount + " WHERE `billl_id` = " + billId;
            MySQL.excute(updateTotalSql);

            String updateStatusSql = "UPDATE `appointments` SET `status` = 'Completed' WHERE `appointment_id` = " + appointmentId;
            MySQL.excute(updateStatusSql);

            JOptionPane.showMessageDialog(null, "Invoice generated successfully! Total: Rs. " + totalAmount, "Success", JOptionPane.INFORMATION_MESSAGE);
            return new Bill(billId, totalAmount);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Failed to generate invoice. Check the logs for details.", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return null;
        }
    }
    
    
   public void processBill(int billId, double totalAmount) {
        if (billingStrategy != null) {
            billingStrategy.processBilling(billId, totalAmount);
        } else {
            JOptionPane.showMessageDialog(null, "No billing strategy selected.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
}
