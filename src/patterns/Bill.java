package patterns;

public class Bill {
    private int billId;
    private double totalAmount;

    public Bill(int billId, double totalAmount) {
        this.billId = billId;
        this.totalAmount = totalAmount;
    }

 
    public int getBillId() {
        return billId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}