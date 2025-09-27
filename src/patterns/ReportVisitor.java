package patterns;

import model.FinancialRecord;
import model.Patient;

public interface ReportVisitor {

    void visit(Patient patient);

    void visit(FinancialRecord record);
    void visit(DiagnosticResult result);
}
