package patterns;

import java.util.List;
import javax.swing.JOptionPane;
import model.MySQL;

interface BillingFactory {

    double calculateTotal(List<Service> services);
        void processBilling(int billId, double totalAmount); 

}

public class SimpleBillingFactory implements BillingFactory {

    @Override
    public double calculateTotal(List<Service> services) {
        double total = 0.0;
        for (Service service : services) {
            total += service.getAmount();
        }
        return total;
    }
    
    
      @Override
    public void processBilling(int billId, double totalAmount) {
        try {
            String updateSql = "UPDATE `billing` SET `patient_amount` = " + totalAmount + ", `insurance_amount` = 0 WHERE `billl_id` = " + billId;
            MySQL.excute(updateSql);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Failed to update direct payment details.", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}
