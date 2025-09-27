package gui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Vector;
import com.toedter.calendar.JDateChooser;
import model.FinancialRecord;
import model.MySQL;
import model.Patient;
import patterns.DiagnosticResult;
import patterns.DiagnosticResultsVisitor;
import patterns.FinancialReportVisitor;
import patterns.PatientTreatmentSummaryVisitor;
import patterns.ReportVisitor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.FileOutputStream;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

public class Reports extends javax.swing.JPanel {

    private String userRole;

    public Reports(String role) {
        this.userRole = role;
        initComponents();

        setupComponents();
        applyReportPermissions();
    }

    private void applyReportPermissions() {
        Vector<String> reportTypes = new Vector<>();
        reportTypes.add("Select Report");
        reportTypes.add("Patient Treatment Summary");
        reportTypes.add("Diagnostic Results Report");

        // Check if the user is an "Admin"
        if ("Admin".equalsIgnoreCase(userRole)) {
            reportTypes.add("Financial Report");
        } else {
            // You can add other reports here for other roles if needed
            // e.g., if("Doctor".equalsIgnoreCase(userRole)) { ... }
        }

        // Update the JComboBox model with the filtered list of report types
        jComboBox1.setModel(new DefaultComboBoxModel<>(reportTypes));
    }

    private void setupComponents() {
        // 1. Setup the JTextArea inside the JScrollPane
        reportOutputTextArea = new JTextArea();
        reportOutputTextArea.setEditable(false);
        jScrollPane1.setViewportView(reportOutputTextArea);

        jComboBox1.setModel(new DefaultComboBoxModel<>(new String[]{"Select Report", "Patient Treatment Summary", "Financial Report", "Diagnostic Results Report"}));

        jButton2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generateReport();
            }
        });

        // 4. Handle visibility of input fields based on JComboBox selection
        jComboBox1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedReport = (String) jComboBox1.getSelectedItem();
                if ("Patient Treatment Summary".equals(selectedReport)) {
                    id.setVisible(true);
                    jLabel4.setVisible(true);
                    jDateChooser1.setVisible(false);
                    jDateChooser2.setVisible(false);
                    jLabel5.setVisible(false);
                    jLabel6.setVisible(false);
                } else if ("Financial Report".equals(selectedReport)) {
                    id.setVisible(false);
                    jLabel4.setVisible(false);
                    jDateChooser1.setVisible(true);
                    jDateChooser2.setVisible(true);
                    jLabel5.setVisible(true);
                    jLabel6.setVisible(true);
                } else {
                    id.setVisible(true);
                    jLabel4.setVisible(true);
                    jDateChooser1.setVisible(false);
                    jDateChooser2.setVisible(false);
                    jLabel5.setVisible(false);
                    jLabel6.setVisible(false);
                }
            }
        });

        // Initial state of input fields
        id.setVisible(false);
        jLabel4.setVisible(false);
        jDateChooser1.setVisible(false);
        jDateChooser2.setVisible(false);
        jLabel5.setVisible(false);
        jLabel6.setVisible(false);
    }

    private void generateReport() {
        String selectedReport = (String) jComboBox1.getSelectedItem();
        reportOutputTextArea.setText(""); // Clear previous report

        // Fetch data from the database
        List<Object> allData = fetchAllData();

        if ("Patient Treatment Summary".equals(selectedReport)) {
            String patientId = id.getText();
            if (patientId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a patient ID.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            ReportVisitor visitor = new PatientTreatmentSummaryVisitor(reportOutputTextArea, patientId);

            for (Object data : allData) {
                if (data instanceof Patient) {
                    ((Patient) data).accept(visitor);
                }
            }
        } else if ("Financial Report".equals(selectedReport)) {
            Date startDate = jDateChooser1.getDate();
            Date endDate = jDateChooser2.getDate();
            if (startDate == null || endDate == null) {
                JOptionPane.showMessageDialog(this, "Please select a date range.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            ReportVisitor visitor = new FinancialReportVisitor(reportOutputTextArea, startDate, endDate);

            for (Object data : allData) {
                if (data instanceof FinancialRecord) {
                    ((FinancialRecord) data).accept(visitor);
                }
            }
        } else if ("Diagnostic Results Report".equals(selectedReport)) {
            String patientId = id.getText();
            if (patientId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a patient ID.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            ReportVisitor visitor = new DiagnosticResultsVisitor(reportOutputTextArea, patientId);
            DiagnosticResult dummyResult = new DiagnosticResult(patientId, null, null, null);
            dummyResult.accept(visitor);
        } else {
            JOptionPane.showMessageDialog(this, "Please select a report type.", "Validation Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private List<Object> fetchAllData() {
        List<Object> dataList = new ArrayList<>();
        try {
            // Fetch all patients
            ResultSet patientRs = MySQL.excute("SELECT `patient_id`, `first_name`, `last_name`, `contact_number` FROM `patient`");
            while (patientRs.next()) {
                String fullName = patientRs.getString("first_name") + " " + patientRs.getString("last_name");
                dataList.add(new Patient(patientRs.getString("patient_id"), fullName, patientRs.getString("contact_number")));
            }

            ResultSet financialRs = MySQL.excute("SELECT `billl_id`, `total`, `billingDate` FROM `billing`");
            while (financialRs.next()) {
                // Mapping billing table columns to FinancialRecord object
                String billId = financialRs.getString("billl_id");
                double total = financialRs.getDouble("total");
                Date billingDate = financialRs.getDate("billingDate");
                // Using a placeholder description as there's no such column
                dataList.add(new FinancialRecord(billId, total, "Service Payment", billingDate));
            }

            ResultSet diagnosticRs = MySQL.excute("SELECT `patient_id`, `diagnosis`, `vitals`, `careNotes` FROM `patient`");
            while (diagnosticRs.next()) {
                dataList.add(new DiagnosticResult(
                        diagnosticRs.getString("patient_id"),
                        diagnosticRs.getString("diagnosis"),
                        diagnosticRs.getString("vitals"),
                        diagnosticRs.getString("careNotes")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return dataList;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        id = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jDateChooser2 = new com.toedter.calendar.JDateChooser();
        jButton2 = new javax.swing.JButton();
        pdftn = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        reportOutputTextArea = new javax.swing.JTextArea();
        jButton1 = new javax.swing.JButton();

        setMaximumSize(new java.awt.Dimension(943, 600));
        setMinimumSize(new java.awt.Dimension(943, 600));
        setPreferredSize(new java.awt.Dimension(943, 600));

        jComboBox1.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel3.setText("Report Type");

        id.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                idActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel4.setText("Patient's ID");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel5.setText("Start Date ");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel6.setText("End Date ");

        jButton2.setBackground(new java.awt.Color(0, 102, 153));
        jButton2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Generate ");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(id, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addGap(0, 0, 0)
                .addComponent(jDateChooser2, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton2)
                .addGap(14, 14, 14))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jDateChooser2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(id, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addGap(4, 4, 4)
                                .addComponent(jLabel6))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jButton2)
                        .addGap(5, 5, 5)))
                .addGap(10, 10, 10))
        );

        pdftn.setBackground(new java.awt.Color(204, 204, 0));
        pdftn.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pdftn.setText("Export to PDF");
        pdftn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pdftnActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(220, 230, 240));

        jLabel1.setBackground(new java.awt.Color(0, 51, 102));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(30, 60, 90));
        jLabel1.setText("Reports");
        jLabel1.setToolTipText("");

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/logo.png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(258, 258, 258)
                .addComponent(jLabel1)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(jLabel1)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        reportOutputTextArea.setColumns(20);
        reportOutputTextArea.setRows(5);
        jScrollPane1.setViewportView(reportOutputTextArea);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 915, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(21, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 355, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jButton1.setBackground(new java.awt.Color(0, 204, 0));
        jButton1.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jButton1.setText("Print");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pdftn)
                .addGap(18, 18, 18)
                .addComponent(jButton1)
                .addGap(13, 13, 13))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 25, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(pdftn))
                .addGap(37, 37, 37))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_idActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void pdftnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pdftnActionPerformed
        String reportContent = reportOutputTextArea.getText();
        if (reportContent.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No report to export. Please generate a report first.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Use JFileChooser to let the user select a save location
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Report as PDF");
        fileChooser.setFileFilter(new FileNameExtensionFilter("PDF Documents (*.pdf)", "pdf"));

        int userSelection = fileChooser.showSaveDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            // Get the selected file path
            String filePath = fileChooser.getSelectedFile().getAbsolutePath();
            if (!filePath.endsWith(".pdf")) {
                filePath += ".pdf"; // Ensure the file has a .pdf extension
            }

            // Use iText to create and write to the PDF file
            Document document = new Document();
            try {
                PdfWriter.getInstance(document, new FileOutputStream(filePath));
                document.open();

                // Split the report content by lines and add each line as a paragraph
                String[] lines = reportContent.split("\n");
                for (String line : lines) {
                    document.add(new Paragraph(line));
                }

                document.close();
                JOptionPane.showMessageDialog(this, "Report exported successfully to:\n" + filePath, "Success", JOptionPane.INFORMATION_MESSAGE);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error exporting report to PDF:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_pdftnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField id;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JComboBox<String> jComboBox1;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private com.toedter.calendar.JDateChooser jDateChooser2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton pdftn;
    private javax.swing.JTextArea reportOutputTextArea;
    // End of variables declaration//GEN-END:variables
}
