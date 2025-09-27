
package model;

import java.util.Date;
import patterns.ReportVisitor;

public class FinancialRecord {
    private String recordId;
    private double amount;
    private String description;
    private Date date;
    
    public FinancialRecord(String recordId, double amount, String description, Date date) {
        this.recordId = recordId;
        this.amount = amount;
        this.description = description;
        this.date = date;
    }

    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }
    
    // Getters for all fields
    public String getRecordId() { return recordId; }
    public double getAmount() { return amount; }
    public String getDescription() { return description; }
    public Date getDate() { return date; }
}
