package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import model.MySQL;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.ServiceReport;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.view.JasperViewer;

public class Payments extends javax.swing.JFrame {

    private int billId;
    private double totalAmount;
    private String patientId;
    private double currentPatientAmountDue;
    private String patientName;
    private List<ServiceReport> services;

    public Payments(int billId, double totalAmount, String patientId, String patientName, List<ServiceReport> services) {
        initComponents();
        setIconImage(new javax.swing.ImageIcon("src/resources/logo.png").getImage());
        setLocationRelativeTo(null);

        this.billId = billId;
        this.totalAmount = totalAmount;
        this.patientId = patientId;
        this.currentPatientAmountDue = getPatientAmountDueFromDB(billId);
        this.patientName = patientName;
        this.services = services;

        billid.setText(String.valueOf(this.billId));
        totaltextField.setText(String.format("Rs. %.2f", this.totalAmount));
        pid.setText(this.patientId);
        amountDueField.setText(String.format("Rs. %.2f", this.currentPatientAmountDue));

        pid.setEditable(false);
        totaltextField.setEditable(false);
        amountDueField.setEditable(false);
        billid.setEditable(false);

        paymentbtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                paymentbtnActionPerformed(e);
            }
        });
    }

    private double getPatientAmountDueFromDB(int billId) {
        double amount = 0.0;
        try {
            // Select the patient_amount, which is what the patient owes
            String sql = "SELECT `patient_amount` FROM `billing` WHERE `billl_id` = " + billId;
            ResultSet rs = MySQL.excute(sql);
            if (rs.next()) {
                amount = rs.getDouble("patient_amount");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error fetching patient amount due.", "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
        return amount;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        totaltextField = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        pid = new javax.swing.JTextField();
        paymntCombo = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        paymentbtn = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        billid = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        amountDueField = new javax.swing.JTextField();
        paymentbtn1 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("GlobeMed - Payment");
        setMaximumSize(new java.awt.Dimension(950, 700));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel6.setText("Total");

        totaltextField.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        totaltextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                totaltextFieldActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel4.setText("Patient's ID");

        pid.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        pid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pidActionPerformed(evt);
            }
        });

        paymntCombo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        paymntCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select", "Cash", "Card", "Online" }));
        paymntCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                paymntComboActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel9.setText("Payment Method");

        paymentbtn.setBackground(new java.awt.Color(153, 0, 153));
        paymentbtn.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        paymentbtn.setForeground(new java.awt.Color(255, 255, 255));
        paymentbtn.setText("Make Payments");
        paymentbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                paymentbtnActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel5.setText("Bill ID");

        billid.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        billid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                billidActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel7.setText("Amount Due");

        amountDueField.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        amountDueField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                amountDueFieldActionPerformed(evt);
            }
        });

        paymentbtn1.setBackground(new java.awt.Color(255, 0, 0));
        paymentbtn1.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        paymentbtn1.setForeground(new java.awt.Color(255, 255, 255));
        paymentbtn1.setText("Cancel");
        paymentbtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                paymentbtn1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pid, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(billid, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(41, 41, 41)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(47, 47, 47)
                        .addComponent(totaltextField, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(amountDueField, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 54, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(paymntCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(170, 170, 170))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(paymentbtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(paymentbtn1)
                        .addGap(15, 15, 15))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(paymntCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel9))
                            .addComponent(jLabel6)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(pid, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel4))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(totaltextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(billid, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel5))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(paymentbtn1)
                        .addComponent(paymentbtn))
                    .addComponent(amountDueField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addGap(25, 25, 25))
        );

        jPanel2.setBackground(new java.awt.Color(220, 230, 240));

        jLabel1.setBackground(new java.awt.Color(0, 51, 102));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(30, 60, 90));
        jLabel1.setText("Payments");
        jLabel1.setToolTipText("");

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/logo.png"))); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(233, 233, 233)
                .addComponent(jLabel1)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(jLabel1)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 0, 0))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void totaltextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_totaltextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_totaltextFieldActionPerformed

    private void pidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pidActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pidActionPerformed

    private void paymntComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_paymntComboActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_paymntComboActionPerformed

    private void paymentbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_paymentbtnActionPerformed
        if (currentPatientAmountDue <= 0) {
            JOptionPane.showMessageDialog(this, "No outstanding amount to pay for this bill.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        try {

            String updateSql = "UPDATE `billing` SET "
                    + "`payment_status` = 'Paid', "
                    + "`payment_date` = NOW() " // Add a payment_date column to your billing table
                    + "WHERE `billl_id` = " + this.billId;

            MySQL.excute(updateSql);

          
            List<ServiceReport> servicesForInvoice = new ArrayList<>();

            // This query fetches all services associated with the bill.
            String getServicesSql = "SELECT * FROM `billing_item` AS bs JOIN `service` AS s ON bs.service_id = s.service_id WHERE `billl_id` = " + this.billId;

            ResultSet rs = MySQL.excute(getServicesSql);

            while (rs.next()) {
                String serviceName = rs.getString("service");
                double unitPrice = rs.getDouble("cost");

                // Add a new ServiceReport object for each service
                servicesForInvoice.add(new ServiceReport(serviceName, unitPrice, unitPrice)); // Assuming total is unitPrice for now
            }

            // Step 3: Set the services list for the invoice
            this.services = servicesForInvoice;

            // Step 4: Generate and show the invoice
            generateAndShowInvoice();
            this.dispose();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Failed to record payment.", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }    }//GEN-LAST:event_paymentbtnActionPerformed

    // Inside Payments.java
    private void generateAndShowInvoice() {
        try {
            JasperReport jasperReport = JasperCompileManager.compileReport("src/reports/GlobeMed.jrxml");

            Map<String, Object> parameters = new HashMap<>();

            parameters.put("invoiceNo", this.billId);
            parameters.put("patientId", this.patientId);
            parameters.put("patientName", this.patientName);
            parameters.put("totalAmount", this.totalAmount);
            parameters.put("invoiceDate", new java.util.Date());

            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(this.services);

            // 4. Fill the report with data and parameters
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);

            // 5. View the report
            JasperViewer.viewReport(jasperPrint, false);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Failed to generate invoice: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }


    private void billidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_billidActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_billidActionPerformed

    private void amountDueFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_amountDueFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_amountDueFieldActionPerformed

    private void paymentbtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_paymentbtn1ActionPerformed
        this.dispose();
    }//GEN-LAST:event_paymentbtn1ActionPerformed

   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField amountDueField;
    private javax.swing.JTextField billid;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JButton paymentbtn;
    private javax.swing.JButton paymentbtn1;
    private javax.swing.JComboBox<String> paymntCombo;
    private javax.swing.JTextField pid;
    private javax.swing.JTextField totaltextField;
    // End of variables declaration//GEN-END:variables
}
