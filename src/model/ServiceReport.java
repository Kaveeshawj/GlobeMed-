
package model;

public class ServiceReport {
    private String serviceName;
    private double unitPrice;
    private double total;

    public ServiceReport(String serviceName, double unitPrice, double total) {
        this.serviceName = serviceName;
        this.unitPrice = unitPrice;
        this.total = total;
    }

    public String getServiceName() {
        return serviceName;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public double getTotal() {
        return total;
    }
}