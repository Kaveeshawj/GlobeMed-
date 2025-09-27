// Corrected Service.java
package patterns;

public class Service {
    private int serviceId;
    private String description;
    private double amount;

    // This is the correct constructor. Remove the other one.
    public Service(int serviceId, String description, double amount) {
        this.serviceId = serviceId;
        this.description = description;
        this.amount = amount;
    }

    // Getters
    public int getServiceId() {
        return serviceId;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }
}