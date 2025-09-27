
package patterns;

import javax.swing.JTextArea;
import java.util.Date;
import java.sql.ResultSet;
import model.MySQL;
import java.text.SimpleDateFormat;
import model.FinancialRecord;
import model.Patient;

public class FinancialReportVisitor implements ReportVisitor {

    private JTextArea outputArea;
    private Date startDate;
    private Date endDate;

    public FinancialReportVisitor(JTextArea outputArea, Date startDate, Date endDate) {
        this.outputArea = outputArea;
        this.startDate = startDate;
        this.endDate = endDate;
    }
    
    @Override
    public void visit(Patient patient) {
    }

    @Override
    public void visit(FinancialRecord record) {
        if (record.getDate() != null && !record.getDate().before(startDate) && !record.getDate().after(endDate)) {
            outputArea.append("--- Financial Report ---\n\n");
            outputArea.append(String.format("Date: %s\n", new SimpleDateFormat("yyyy-MM-dd").format(record.getDate())));
            outputArea.append(String.format("Record ID: %s\n", record.getRecordId()));
            outputArea.append(String.format("Description: %s\n", record.getDescription()));
            outputArea.append(String.format("Amount: %.2f\n\n", record.getAmount()));
        }
    }

    @Override
    public void visit(DiagnosticResult result) {
    }
}
