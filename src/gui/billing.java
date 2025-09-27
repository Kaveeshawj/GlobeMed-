package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import model.MySQL;
import patterns.BillingMediator;
import java.util.List;
import model.ServiceReport;
import patterns.ApprovalHandler;
import patterns.Bill;
import patterns.ClaimHandler;
import patterns.InsuranceClaim;
import patterns.PaymentHandler;
import patterns.Service;
import patterns.SimpleBillingFactory;
import patterns.ValidationHandler;

public class billing extends javax.swing.JPanel {

    private JTabbedPane tabbedPane;
    private JTable servicesTable;
    private JTextField patientIdField, totalField;
    private JComboBox<String> providerCombo;
    public static HashMap<String, Integer> ServiceMap = new HashMap();
    public static HashMap<String, Integer> ProviderMap = new HashMap();

    public billing() {
        initComponents();

        loadSevices();
        LoadInsuranceProviders();

        id.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                loadPatientName();
                LoadAppoinTable();

            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                loadPatientName();
                LoadAppoinTable();

            }

            @Override
            public void changedUpdate(DocumentEvent e) {
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        id = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        addService = new javax.swing.JButton();
        totaltextField = new javax.swing.JTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        appointmentTable = new javax.swing.JTable();
        jLabel9 = new javax.swing.JLabel();
        service = new javax.swing.JComboBox<>();
        fname = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel3 = new javax.swing.JPanel();
        generateInvoice = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        servicesTabl = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        policyNumberField = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        claimbtn = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        providerCombobox = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        claimStatusLabel = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        approvedAmountLabel = new javax.swing.JLabel();
        tjsfgjj = new javax.swing.JLabel();
        patientPortion = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        paymentbtn = new javax.swing.JButton();

        jPanel1.setBackground(new java.awt.Color(220, 230, 240));

        jLabel1.setBackground(new java.awt.Color(0, 51, 102));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 51, 102));
        jLabel1.setText("Billing and Insurance Claim");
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
                .addGap(170, 170, 170)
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
                        .addGap(25, 25, 25)
                        .addComponent(jLabel1)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel6.setText("Total");

        id.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                idActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel5.setText("Full Name");

        addService.setBackground(new java.awt.Color(0, 204, 0));
        addService.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        addService.setForeground(new java.awt.Color(255, 255, 255));
        addService.setText("Add the Service");
        addService.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addServiceActionPerformed(evt);
            }
        });

        totaltextField.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        totaltextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                totaltextFieldActionPerformed(evt);
            }
        });

        appointmentTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Appointment Id", "Doctor's Name", "Date", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, true, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane3.setViewportView(appointmentTable);

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel9.setText("Service");

        service.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        service.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        service.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                serviceActionPerformed(evt);
            }
        });

        fname.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        fname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fnameActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel4.setText("Patient's ID");

        generateInvoice.setBackground(new java.awt.Color(51, 51, 255));
        generateInvoice.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        generateInvoice.setForeground(new java.awt.Color(255, 255, 255));
        generateInvoice.setText("Generate Invoice");
        generateInvoice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                generateInvoiceActionPerformed(evt);
            }
        });

        servicesTabl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Service", "Description", "Amount"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(servicesTabl);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 904, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(generateInvoice))
                .addGap(2, 2, 2))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(generateInvoice)
                .addGap(0, 0, 0))
        );

        jTabbedPane1.addTab("Direct Billing", jPanel3);

        policyNumberField.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        policyNumberField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                policyNumberFieldActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel7.setText("Provider");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel8.setText("Upload Docs");

        claimbtn.setBackground(new java.awt.Color(0, 51, 153));
        claimbtn.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        claimbtn.setForeground(new java.awt.Color(255, 255, 255));
        claimbtn.setText("Submit Claim");
        claimbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                claimbtnActionPerformed(evt);
            }
        });

        jButton4.setBackground(new java.awt.Color(255, 102, 102));
        jButton4.setText("Upload");

        providerCombobox.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        providerCombobox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        providerCombobox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                providerComboboxActionPerformed(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel10.setText("Policy Number");

        claimStatusLabel.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        claimStatusLabel.setText("Pending");
        claimStatusLabel.setOpaque(true);

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel12.setText("Approval Status");

        approvedAmountLabel.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        approvedAmountLabel.setText("Approved Amount");

        tjsfgjj.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        tjsfgjj.setText("Patient Portion");

        patientPortion.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        patientPortion.setText("Rs. 0");
        patientPortion.setOpaque(true);

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel16.setText("Rs.  0");
        jLabel16.setOpaque(true);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(claimStatusLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(44, 44, 44)
                        .addComponent(providerCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(30, 30, 30)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(policyNumberField, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(approvedAmountLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 38, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(tjsfgjj, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(patientPortion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(3, 3, 3))
                    .addComponent(claimbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(providerCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel7)
                        .addComponent(jLabel10)
                        .addComponent(policyNumberField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel8)
                        .addComponent(jButton4)))
                .addGap(26, 26, 26)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(claimStatusLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(approvedAmountLabel)
                    .addComponent(tjsfgjj)
                    .addComponent(patientPortion, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addComponent(claimbtn)
                .addGap(30, 30, 30))
        );

        jTabbedPane1.addTab("Insurance Claims", jPanel4);

        paymentbtn.setBackground(new java.awt.Color(153, 0, 153));
        paymentbtn.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        paymentbtn.setForeground(new java.awt.Color(255, 255, 255));
        paymentbtn.setText("Make Payments");
        paymentbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                paymentbtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jTabbedPane1)
                .addGap(15, 15, 15))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(paymentbtn)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paymentbtn)
                .addGap(8, 8, 8))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(id, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(fname, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(service, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane3))
                .addGap(42, 42, 42)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(addService, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(totaltextField, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(totaltextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(id, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel4))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel5)
                        .addComponent(fname, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(service, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel9)
                        .addComponent(jLabel6)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(addService)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void LoadInsuranceProviders() {
        try {
            ResultSet resultSet = MySQL.excute("SELECT * FROM `insurance`");

            Vector<String> v = new Vector<>();
            v.add("Select");

            while (resultSet.next()) {
                String name = resultSet.getString("providr_name");
                v.add(name);
                ProviderMap.put(name, resultSet.getInt("idinsurance_id"));
            }

            DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>(v);
            providerCombobox.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void LoadAppoinTable() {
        DefaultTableModel dtm = (DefaultTableModel) appointmentTable.getModel();
        dtm.setRowCount(0); // Clear the table before adding new results
        String patientId = id.getText();

        if (patientId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a Patient ID.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String sql = "SELECT * "
                    + "FROM `appointments` a "
                    + "JOIN `staff` s ON a.staff_id = s.staff_id "
                    + "WHERE a.patient_id = '" + patientId + "' AND a.status= 'Pending' "
                    + "ORDER BY a.date ASC";

            ResultSet rs = MySQL.excute(sql);

            while (rs.next()) {
                Vector<Object> v = new Vector<>();
                v.add(rs.getString("appointment_id"));
                v.add(rs.getString("first_name") + " " + rs.getString("last_name"));
                v.add(rs.getString("date"));
                v.add(rs.getString("status"));

                dtm.addRow(v);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Failed to load appointment history.", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void loadSevices() {
        try {
            ResultSet resultSet = MySQL.excute("SELECT * FROM `service`");

            Vector<String> v = new Vector<>();
            v.add("Select");

            while (resultSet.next()) {
                String name = resultSet.getString("service");
                v.add(name);
                ServiceMap.put(name, resultSet.getInt("service_id"));
            }

            DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>(v);
            service.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadPatientName() {
        String patientId = id.getText().trim();
        fname.setText("");

        if (!patientId.isEmpty()) {
            try {
                String sql = "SELECT `first_name`, `last_name` FROM `patient` WHERE `patient_id` = '" + patientId + "'";
                ResultSet rs = MySQL.excute(sql);

                if (rs.next()) {
                    String firstName = rs.getString("first_name");
                    String lastName = rs.getString("last_name");
                    fname.setText(firstName + " " + lastName);
                }
            } catch (Exception e) {
                e.printStackTrace();
                System.err.println("Error fetching patient name for ID: " + patientId);
            }
        }
    }
    private void idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_idActionPerformed

    private void addServiceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addServiceActionPerformed
        try {
            String selectedService = (String) service.getSelectedItem();

            if (selectedService == null || selectedService.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please select a valid service to add.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String query = "SELECT `service_id`, `cost` FROM `service` WHERE `service` = '" + selectedService + "'";
            ResultSet rs = MySQL.excute(query);

            if (rs.next()) {
                int serviceId = rs.getInt("service_id");
                double amount = rs.getDouble("cost");

                DefaultTableModel tableModel = (DefaultTableModel) servicesTabl.getModel();

                Vector<Object> row = new Vector<>();
                row.add(serviceId);
                row.add(selectedService);
                row.add(amount);

                tableModel.addRow(row);

                DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
                centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

                servicesTabl.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
                servicesTabl.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
                servicesTabl.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
            } else {
                JOptionPane.showMessageDialog(this, "Service not found in the database.", "Data Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "An unexpected error occurred.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_addServiceActionPerformed

    private void totaltextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_totaltextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_totaltextFieldActionPerformed

    private void serviceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_serviceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_serviceActionPerformed

    private void fnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fnameActionPerformed

    private void generateInvoiceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_generateInvoiceActionPerformed
        String patientId = id.getText();
        int appointmentId = getSelectedAppointmentId();
        List<Service> servicesToBill = getServicesFromTable();

        BillingMediator mediator = new BillingMediator();

        // STEP 1: Generate the invoice record.
        Bill generatedBill = mediator.generateInvoice(patientId, appointmentId, servicesToBill);

        if (generatedBill != null) {
            currentGeneratedBillId = generatedBill.getBillId();
            double total = generatedBill.getTotalAmount();

            // STEP 2: Set the strategy to process the bill (in this case, as a simple/direct payment).
            mediator.setBillingStrategy(new SimpleBillingFactory());
            mediator.processBill(currentGeneratedBillId, total);

            // STEP 3: Update the UI.
            totaltextField.setText(String.format("Rs. %.2f", total));
        } else {
            currentGeneratedBillId = -1;
        }
    }//GEN-LAST:event_generateInvoiceActionPerformed

    private void loadServicesTable() {
        try {

            ResultSet resultSet = MySQL.excute("SELECT * FROM `service`");

            DefaultTableModel model = (DefaultTableModel) servicesTabl.getModel();
            model.setRowCount(0);

            while (resultSet.next()) {

                Vector<String> v = new Vector();

                v.add(resultSet.getString("service_id"));
                v.add(resultSet.getString("service"));
                v.add(resultSet.getString("cost"));

                model.addRow(v);
            }
            servicesTabl.setModel(model);
            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
            centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

            servicesTabl.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
            servicesTabl.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
            servicesTabl.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);

        } catch (Exception ex) {
            Logger.getLogger(AppoinmentSheduling.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    private List<Service> getServicesFromTable() {
        List<Service> services = new ArrayList<>();
        DefaultTableModel model = (DefaultTableModel) servicesTabl.getModel();

        for (int i = 0; i < model.getRowCount(); i++) {
            try {
                int serviceId = Integer.parseInt(model.getValueAt(i, 0).toString());
                String description = model.getValueAt(i, 1).toString();
                double amount = Double.parseDouble(model.getValueAt(i, 2).toString());

                // Corrected this line: changed `ServiceI` to `Service`
                services.add(new Service(serviceId, description, amount));

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid number format in table data.", "Data Error", JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
                return new ArrayList<>();
            }
        }
        return services;
    }

    private int getSelectedAppointmentId() {
        int selectedRow = appointmentTable.getSelectedRow();
        if (selectedRow != -1) {
            String appointmentIdStr = appointmentTable.getModel().getValueAt(selectedRow, 0).toString();

            try {
                return Integer.parseInt(appointmentIdStr);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid appointment ID in table.", "Data Error", JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
                return -1; // Indicate a failure
            }
        }
        return -1;
    }
    private int currentGeneratedBillId;

    private void policyNumberFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_policyNumberFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_policyNumberFieldActionPerformed

    private void claimbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_claimbtnActionPerformed
        try {
            if (currentGeneratedBillId == -1) {
                JOptionPane.showMessageDialog(this, "Please generate an invoice first.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String patientId = id.getText().trim();
            if (patientId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Patient ID cannot be empty.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String selectedInsuranceProvider = (String) providerCombobox.getSelectedItem();
            if (selectedInsuranceProvider == null || selectedInsuranceProvider.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please select an insurance provider.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int insuranceId = ProviderMap.get(selectedInsuranceProvider);

            String policyNumber = policyNumberField.getText().trim();
            if (policyNumber.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Policy Number cannot be empty.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            double requestedAmount = Double.parseDouble(totaltextField.getText().replace("Rs. ", ""));
            InsuranceClaim claim = new InsuranceClaim(currentGeneratedBillId, patientId, insuranceId, policyNumber, requestedAmount);

            // --- Build and Start the Chain of Handlers ---
            ClaimHandler validationHandler = new ValidationHandler();
            ClaimHandler approvalHandler = new ApprovalHandler();
            ClaimHandler paymentHandler = new PaymentHandler();

            validationHandler.setNext(approvalHandler);
            approvalHandler.setNext(paymentHandler);

            validationHandler.handleClaim(claim);

            claimStatusLabel.setText(claim.getStatus());
            jLabel16.setText("Rs. " + String.format("%.2f", claim.getApprovedAmount()));
            patientPortion.setText("Rs. " + String.format("%.2f", (claim.getRequestedAmount() - claim.getApprovedAmount())));

            if (claim.isApproved()) {
                JOptionPane.showMessageDialog(this, "Claim submitted and approved!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Claim submission failed: " + claim.getRejectionReason(), "Claim Failed", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid total amount format.", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Failed to submit claim due to an unexpected error.", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }//GEN-LAST:event_claimbtnActionPerformed

    private void providerComboboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_providerComboboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_providerComboboxActionPerformed

    private void paymentbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_paymentbtnActionPerformed
        if (currentGeneratedBillId == -1) {
            JOptionPane.showMessageDialog(this, "Please generate or select a bill first.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String patientName = fname.getText(); // Get the patient's name
        double total = Double.parseDouble(totaltextField.getText().replace("Rs. ", ""));
        String patientId = id.getText();

        List<ServiceReport> services = new ArrayList<>();
        DefaultTableModel dtm = (DefaultTableModel) servicesTabl.getModel();

        for (int i = 0; i < dtm.getRowCount(); i++) {

            String serviceName = dtm.getValueAt(i, 0).toString();
            double unitPrice = 0.0;

            try {
                ResultSet rs = MySQL.excute("SELECT `cost` FROM `service` WHERE `service` = '" + serviceName + "'");
                if (rs.next()) {
                    unitPrice = rs.getDouble("cost");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            services.add(new ServiceReport(serviceName, unitPrice, total));
        }
        new Payments(currentGeneratedBillId, total, patientId, patientName, services).setVisible(true);
        clearAllFields();

    }//GEN-LAST:event_paymentbtnActionPerformed

    private void clearAllFields() {

        totaltextField.setText("");
        policyNumberField.setText("");

        // Clear tables by setting row count to 0
        DefaultTableModel servicesTableModel = (DefaultTableModel) servicesTabl.getModel();
        servicesTableModel.setRowCount(0);

        DefaultTableModel appointmentTableModel = (DefaultTableModel) appointmentTable.getModel();
        appointmentTableModel.setRowCount(0);

        // Reset combo boxes to their default "Select" value
        service.setSelectedIndex(0);
        providerCombobox.setSelectedIndex(0);

        // Reset labels to their default values
        claimStatusLabel.setText("Pending");
        jLabel16.setText("Rs. 0");
        patientPortion.setText("Rs. 0");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addService;
    private javax.swing.JTable appointmentTable;
    private javax.swing.JLabel approvedAmountLabel;
    private javax.swing.JLabel claimStatusLabel;
    private javax.swing.JButton claimbtn;
    private javax.swing.JTextField fname;
    private javax.swing.JButton generateInvoice;
    private javax.swing.JTextField id;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel patientPortion;
    private javax.swing.JButton paymentbtn;
    private javax.swing.JTextField policyNumberField;
    private javax.swing.JComboBox<String> providerCombobox;
    private javax.swing.JComboBox<String> service;
    private javax.swing.JTable servicesTabl;
    private javax.swing.JLabel tjsfgjj;
    private javax.swing.JTextField totaltextField;
    // End of variables declaration//GEN-END:variables
}
