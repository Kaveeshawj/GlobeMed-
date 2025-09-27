package gui;

import com.formdev.flatlaf.FlatLightLaf;
import java.awt.CardLayout;
import java.awt.Color;
import java.util.HashSet;
import java.util.Set;
import model.MySQL;
import patterns.UserPermissions;
import java.sql.ResultSet;
import javax.swing.JPanel;
import model.GradientPanel;

public class Home extends javax.swing.JFrame {

    private String userRole;
    private UserPermissions userPermissions;
    public static int loggedInStaffId;
    private PatientsRecords patientsRecordsPanel;
    private MyAppointments myAppointmentsPanel;
    private JPanel mainPanel;

    public Home(String role, int staffId) {
        initComponents();
        setLocationRelativeTo(null);
        setIconImage(new javax.swing.ImageIcon("src/resources/logo.png").getImage());

        this.loggedInStaffId = staffId;

        this.userRole = role;
        Set<String> permissions = getPermissionsForRole(role);
        this.userPermissions = new UserPermissions(permissions);

        applyPermissions();

       
    }

    public void showPatientRecords(int patientId) {
               PatientsRecords patientsRecordsPanel = new PatientsRecords();
                       showPanel(patientsRecordsPanel);

        patientsRecordsPanel.loadPatientRecord(patientId);
    }

   private void showPanel(javax.swing.JPanel panel) {
        jPanel3.removeAll();                 // remove current content
        jPanel3.setLayout(new java.awt.BorderLayout()); // force border layout
        jPanel3.add(panel, java.awt.BorderLayout.CENTER);
        jPanel3.revalidate();                 // refresh layout
        jPanel3.repaint();                    // repaint UI
    }

    public String getUserRole() {
        return userRole;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jButtonPatientDetails = new javax.swing.JButton();
        jButtonappointment = new javax.swing.JButton();
        jButtonmyappointments = new javax.swing.JButton();
        jButtonBilling = new javax.swing.JButton();
        reports = new javax.swing.JButton();
        jButtonStaffMana = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("GlobeMed - Dashboard");
        setMinimumSize(new java.awt.Dimension(950, 700));
        setResizable(false);

        jPanel3.setBackground(new java.awt.Color(220, 230, 240));

        jPanel2.setBackground(new java.awt.Color(220, 230, 240));
        jPanel2.setPreferredSize(new java.awt.Dimension(400, 500));

        jLabel1.setBackground(new java.awt.Color(0, 51, 102));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(30, 60, 90));
        jLabel1.setText("Dashboard");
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
                .addGap(159, 159, 159)
                .addComponent(jLabel1)
                .addContainerGap(402, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/nurse-measuring-patient-blood-pressure.jpg"))); // NOI18N

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 847, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(55, Short.MAX_VALUE)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 861, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jLabel4)
                .addContainerGap())
        );

        jPanel4.setAlignmentX(2.0F);
        jPanel4.setAlignmentY(2.0F);
        jPanel4.setLayout(new java.awt.GridLayout(0, 1, 5, 20));

        jButtonPatientDetails.setBackground(new java.awt.Color(200, 220, 240));
        jButtonPatientDetails.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jButtonPatientDetails.setText("Patient Details");
        jButtonPatientDetails.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonPatientDetailsActionPerformed(evt);
            }
        });
        jPanel4.add(jButtonPatientDetails);

        jButtonappointment.setBackground(new java.awt.Color(200, 220, 240));
        jButtonappointment.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jButtonappointment.setText("Appointments");
        jButtonappointment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonappointmentActionPerformed(evt);
            }
        });
        jPanel4.add(jButtonappointment);

        jButtonmyappointments.setBackground(new java.awt.Color(200, 220, 240));
        jButtonmyappointments.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jButtonmyappointments.setText("My Appointmets");
        jButtonmyappointments.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonmyappointmentsActionPerformed(evt);
            }
        });
        jPanel4.add(jButtonmyappointments);

        jButtonBilling.setBackground(new java.awt.Color(200, 220, 240));
        jButtonBilling.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jButtonBilling.setText("Billing");
        jButtonBilling.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonBillingActionPerformed(evt);
            }
        });
        jPanel4.add(jButtonBilling);

        reports.setBackground(new java.awt.Color(200, 220, 240));
        reports.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        reports.setText("Reports");
        reports.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reportsActionPerformed(evt);
            }
        });
        jPanel4.add(reports);

        jButtonStaffMana.setBackground(new java.awt.Color(200, 220, 240));
        jButtonStaffMana.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jButtonStaffMana.setText("Staff Management");
        jButtonStaffMana.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonStaffManaActionPerformed(evt);
            }
        });
        jPanel4.add(jButtonStaffMana);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(20, 20, 20))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void applyPermissions() {
        jButtonPatientDetails.setVisible(userPermissions.hasPermission("view_patient_records"));
        jButtonappointment.setVisible(userPermissions.hasPermission("manage_appointments"));
        jButtonBilling.setVisible(userPermissions.hasPermission("manage_billing"));
        reports.setVisible(userPermissions.hasPermission("view_reports"));
        jButtonStaffMana.setVisible(userPermissions.hasPermission("manage_user_accounts"));
        jButtonmyappointments.setVisible(userPermissions.hasPermission("myAppointments"));
    }

    private Set<String> getPermissionsForRole(String roleName) {
        Set<String> permissions = new HashSet<>();
        try {
            String roleIdSql = "SELECT `role_id` FROM `role` WHERE `role` = '" + roleName + "'";
            ResultSet roleRs = MySQL.excute(roleIdSql);
            int roleId = -1;
            if (roleRs.next()) {
                roleId = roleRs.getInt("role_id");
            }

            if (roleId != -1) {
                String permissionsSql = "SELECT p.permission_name FROM `permission` p "
                        + "JOIN `role_permissions` rp ON p.permission_id = rp.permission_id "
                        + "WHERE rp.role_id = " + roleId;
                ResultSet permRs = MySQL.excute(permissionsSql);
                while (permRs.next()) {
                    permissions.add(permRs.getString("permission_name"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return permissions;
    }


    private void jButtonPatientDetailsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonPatientDetailsActionPerformed
        PatientsRecords patientsRecordspanel = new PatientsRecords(this.userRole);
        showPanel(patientsRecordspanel);

    }//GEN-LAST:event_jButtonPatientDetailsActionPerformed

    private void jButtonappointmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonappointmentActionPerformed
        AppoinmentSheduling appointmentPanel = new AppoinmentSheduling();
        showPanel(appointmentPanel);
    }//GEN-LAST:event_jButtonappointmentActionPerformed

    private void jButtonBillingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonBillingActionPerformed
        billing billingPanel = new billing();
        showPanel(billingPanel);
    }//GEN-LAST:event_jButtonBillingActionPerformed

    private void jButtonStaffManaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonStaffManaActionPerformed
        staffManagement staffPanel = new staffManagement();
        showPanel(staffPanel);
    }//GEN-LAST:event_jButtonStaffManaActionPerformed

    private void jButtonmyappointmentsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonmyappointmentsActionPerformed
        MyAppointments panel = new MyAppointments(this);
        showPanel(panel);

    }//GEN-LAST:event_jButtonmyappointmentsActionPerformed

    private void reportsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reportsActionPerformed
        Reports reportsPanel = new Reports(this.userRole);
        showPanel(reportsPanel);
    }//GEN-LAST:event_reportsActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonBilling;
    private javax.swing.JButton jButtonPatientDetails;
    private javax.swing.JButton jButtonStaffMana;
    private javax.swing.JButton jButtonappointment;
    private javax.swing.JButton jButtonmyappointments;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JButton reports;
    // End of variables declaration//GEN-END:variables
}
