package gui;

import com.formdev.flatlaf.FlatLightLaf;
import static gui.AddPatient.gendermap;
import java.awt.Component;
import javax.swing.JTable;
import model.MySQL;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.AbstractCellEditor;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;
import model.PasswordEncryptor;
import patterns.ConcreteStaffMember;
import patterns.RolePermissionUpdaterDecorator;
import patterns.StaffComponent;

public class staffManagement1 extends javax.swing.JFrame {
    
    private java.util.Map<String, Integer> roleIdMap;
    private java.util.Map<String, Integer> permissionIdMap;
    private DefaultTableModel tableModel;
    public static HashMap<String, Integer> gendermap = new HashMap();
    
    public staffManagement1() {
        initComponents();
        loadStaffData();
        loadRolesToComboBox();
        setupPermissionsTable();
        loadAllPermissions();
        loadGender();
        setIconImage(new javax.swing.ImageIcon("src/resources/logo.png").getImage());
        setLocationRelativeTo(null);
        
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                // Clear all checkboxes when the role changes.
                // This prevents permissions from a previous role from being checked.
                for (int i = 0; i < jTable2.getRowCount(); i++) {
                    jTable2.setValueAt(false, i, 0);
                }
                
                String selectedRoleName = (String) jComboBox1.getSelectedItem();
                if (selectedRoleName != null && !selectedRoleName.equals("Select")) {
                    int selectedRoleId = roleIdMap.get(selectedRoleName);
                    setPermissionsForRole(selectedRoleId);
                }
            }
        });
    }
    
    private void setupPermissionsTable() {
        // Get the model from your table component
        tableModel = (DefaultTableModel) jTable2.getModel();

        // Apply the custom renderer and editor to the first column (index 0)
        TableColumn selectColumn = jTable2.getColumnModel().getColumn(0);
        selectColumn.setCellRenderer(new CheckboxRenderer());
        selectColumn.setCellEditor(new CheckboxEditor());

        // --- Adjusting column widths ---
        // Set the "Select" column to a small fixed width
        selectColumn.setPreferredWidth(50);
        selectColumn.setMinWidth(50);
        selectColumn.setMaxWidth(50);
        
        loadAllPermissions();
    }
    
    private void loadAllPermissions() {
        tableModel.setRowCount(0);
        permissionIdMap = new java.util.HashMap<>();
        
        try {
            String sql = "SELECT `permission_id`, `permission_name` FROM `permission`";
            ResultSet resultSet = MySQL.excute(sql);
            
            while (resultSet.next()) {
                int permissionId = resultSet.getInt("permission_id");
                String permissionName = resultSet.getString("permission_name");
                
                tableModel.addRow(new Object[]{false, permissionName});
                permissionIdMap.put(permissionName, permissionId);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void setPermissionsForRole(int roleId) {
        try {
            String sql = "SELECT `permission_id` FROM `role_permissions` WHERE `role_id` = " + roleId;
            ResultSet resultSet = MySQL.excute(sql);
            
            java.util.Set<Integer> grantedPermissions = new java.util.HashSet<>();
            while (resultSet.next()) {
                grantedPermissions.add(resultSet.getInt("permission_id"));
            }

            // Iterate through the table
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                // Get the permission name from the table
                String permissionName = (String) tableModel.getValueAt(i, 1);
                // Use the map to get the corresponding ID
                int permissionId = permissionIdMap.get(permissionName);
                
                boolean isGranted = grantedPermissions.contains(permissionId);
                tableModel.setValueAt(isGranted, i, 0); // Set the checkbox value
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        fname = new javax.swing.JTextField();
        lname = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        mobile = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        jPasswordField1 = new javax.swing.JPasswordField();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        addbtn = new javax.swing.JButton();
        updatebtn = new javax.swing.JButton();
        deletebtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("GlobeMed - Staff & Permission Management");
        setMaximumSize(new java.awt.Dimension(950, 700));
        setMinimumSize(new java.awt.Dimension(950, 700));
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(220, 230, 240));

        jLabel1.setBackground(new java.awt.Color(0, 51, 102));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 51, 102));
        jLabel1.setText("Staff & Permission Management");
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
                .addGap(144, 144, 144)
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
                        .addGap(26, 26, 26)
                        .addComponent(jLabel1)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel3.setText("First Name");

        fname.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        fname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fnameActionPerformed(evt);
            }
        });

        lname.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lnameActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel4.setText("Last Name");

        mobile.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        mobile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mobileActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel5.setText("mobile");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel6.setText("Role");

        jComboBox1.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Select", "Permissions"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                true, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(jTable2);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel7.setText("Gender");

        jComboBox2.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel8.setText("Password");

        jPasswordField1.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(19, 19, 19))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(mobile, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(fname, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lname, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap())
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jComboBox1, 0, 275, Short.MAX_VALUE)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jComboBox2, 0, 275, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jPasswordField1)
                            .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap())))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel3)
                .addGap(0, 0, 0)
                .addComponent(fname, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(jLabel4)
                .addGap(0, 0, 0)
                .addComponent(lname, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(jLabel5)
                .addGap(0, 0, 0)
                .addComponent(mobile, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(jLabel6)
                .addGap(0, 0, 0)
                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(jLabel7)
                .addGap(0, 0, 0)
                .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(jLabel8)
                .addGap(0, 0, 0)
                .addComponent(jPasswordField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "First Name", "Last Name", "Contact Number", "Role"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 631, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 529, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        addbtn.setBackground(new java.awt.Color(0, 204, 51));
        addbtn.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        addbtn.setForeground(new java.awt.Color(255, 255, 255));
        addbtn.setText("Add ");
        addbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addbtnActionPerformed(evt);
            }
        });

        updatebtn.setBackground(new java.awt.Color(0, 51, 204));
        updatebtn.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        updatebtn.setForeground(new java.awt.Color(255, 255, 255));
        updatebtn.setText("Update ");
        updatebtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updatebtnActionPerformed(evt);
            }
        });

        deletebtn.setBackground(new java.awt.Color(255, 0, 0));
        deletebtn.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        deletebtn.setForeground(new java.awt.Color(255, 255, 255));
        deletebtn.setText("Delete ");
        deletebtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deletebtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(addbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addComponent(updatebtn, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addComponent(deletebtn, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(21, 21, 21))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(addbtn)
                            .addComponent(updatebtn)
                            .addComponent(deletebtn))
                        .addGap(39, 39, 39))
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void loadRolesToComboBox() {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        roleIdMap = new java.util.HashMap<>();
        
        try {
            String sql = "SELECT `role_id`, `role` FROM `role`";
            ResultSet resultSet = MySQL.excute(sql);
            model.addElement("Select");
            while (resultSet.next()) {
                int roleId = resultSet.getInt("role_id");
                String roleName = resultSet.getString("role");
                
                model.addElement(roleName);
                roleIdMap.put(roleName, roleId);
            }
            
            jComboBox1.setModel(model);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void loadStaffData() {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        
        model.setRowCount(0);
        
        try {
            String sql = "SELECT * "
                    + "FROM `staff` "
                    + "INNER JOIN `role` ON `staff`.`role_id` = `role`.`role_id`";
            
            ResultSet resultSet = MySQL.excute(sql);
            
            while (resultSet.next()) {
                Vector<String> v = new Vector();
                v.add(resultSet.getString("staff_id"));
                v.add(resultSet.getString("first_name"));
                v.add(resultSet.getString("last_name"));
                v.add(resultSet.getString("contact"));
                v.add(resultSet.getString("role"));
                
                model.addRow(v);
                jTable1.setModel(model);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void loadGender() {
        try {
            
            ResultSet resultSet = MySQL.excute("SELECT * FROM `gender`");
            
            Vector v = new Vector();
            v.add("Select");
            
            while (resultSet.next()) {
                v.add(resultSet.getString("gender"));
                gendermap.put(resultSet.getString("gender"), resultSet.getInt("gender_id"));
            }
            
            DefaultComboBoxModel model = new DefaultComboBoxModel(v);
            jComboBox2.setModel(model);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void fnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fnameActionPerformed

    private void lnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_lnameActionPerformed

    private void mobileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mobileActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_mobileActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        if (evt.getClickCount() == 2) {
            int row = jTable1.getSelectedRow();
            if (row != -1) {
                // Get the staff ID from the selected table row
                String staffId = jTable1.getValueAt(row, 0).toString();
                
                try {
                    // Corrected SQL query to select only the staff member with the matching ID
                    String sql = "SELECT * "
                            + "FROM `staff` "
                            + "INNER JOIN `role` ON `staff`.`role_id` = `role`.`role_id` "
                            + "INNER JOIN `gender` ON `staff`.`gender_id` = `gender`.`gender_id` "
                            + "WHERE `staff`.`staff_id` = '" + staffId + "'";
                    
                    ResultSet resultSet = MySQL.excute(sql);
                    
                    if (resultSet.next()) {
                        fname.setText(resultSet.getString("first_name"));
                        lname.setText(resultSet.getString("last_name"));
                        mobile.setText(resultSet.getString("contact"));
                        jPasswordField1.setText(resultSet.getString("password"));
                        jComboBox1.setSelectedItem(resultSet.getString("role"));
                        jComboBox2.setSelectedItem(resultSet.getString("gender"));
                        
                        int roleId = resultSet.getInt("role_id");
                        setPermissionsForRole(roleId);
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void addbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addbtnActionPerformed
        String firstName = fname.getText();
        String lastName = lname.getText();
        String mobileNumber = mobile.getText();
        String password = new String(jPasswordField1.getPassword());
        String selectedRoleName = (String) jComboBox1.getSelectedItem();
        String selectedGenderName = (String) jComboBox2.getSelectedItem();
        
        if (firstName.isEmpty() || lastName.isEmpty() || mobileNumber.isEmpty() || password.isEmpty()
                || selectedRoleName.equals("Select") || selectedGenderName.equals("Select")) {
            JOptionPane.showMessageDialog(this, "Please fill in all the details.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int selectedRoleId = roleIdMap.get(selectedRoleName);
        int selectedGenderId = gendermap.get(selectedGenderName);

        // Encrypt the password before using it
        String encryptedPassword = PasswordEncryptor.encrypt(password);
        if (encryptedPassword == null) {
            JOptionPane.showMessageDialog(this, "Password encryption failed. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            String insertSql = "INSERT INTO `staff` (`first_name`, `last_name`, `contact`, `password`, `role_id`, `gender_id`) VALUES "
                    + "('" + firstName + "', '" + lastName + "', '" + mobileNumber + "', '" + encryptedPassword + "', '" + selectedRoleId + "', '" + selectedGenderId + "')";
            
            MySQL.excute(insertSql);
            
            JOptionPane.showMessageDialog(this, "New staff member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            
            loadStaffData();
            clearFields();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "An error occurred while adding the staff member.", "Error", JOptionPane.ERROR_MESSAGE);
        }    }//GEN-LAST:event_addbtnActionPerformed
    

    private void updatebtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updatebtnActionPerformed
        int selectedRow = jTable1.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a staff member to update.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String staffId = jTable1.getValueAt(selectedRow, 0).toString();
        String firstName = fname.getText();
        String lastName = lname.getText();
        String mobileNumber = mobile.getText();
        String selectedRoleName = (String) jComboBox1.getSelectedItem();
        
        if (selectedRoleName.equals("Select")) {
            JOptionPane.showMessageDialog(this, "Please select a role.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int selectedRoleId = roleIdMap.get(selectedRoleName);
        
        java.util.Set<Integer> newPermissions = new java.util.HashSet<>();
        for (int i = 0; i < jTable2.getRowCount(); i++) {
            Boolean isSelected = (Boolean) jTable2.getValueAt(i, 0);
            if (isSelected) {
                String permissionName = (String) jTable2.getValueAt(i, 1);
                if (permissionIdMap.containsKey(permissionName)) {
                    newPermissions.add(permissionIdMap.get(permissionName));
                }
            }
        }
        
        try {
            // Create the core staff object.
            StaffComponent staff = new ConcreteStaffMember(staffId, firstName, lastName, mobileNumber, selectedRoleId);

            // Decorate the staff object with the new role permission updater logic.
            StaffComponent decoratedStaff = new RolePermissionUpdaterDecorator(staff, staffId, selectedRoleId, newPermissions);

            // Execute the update operation through the decorated object.
            decoratedStaff.updateRoleAndPermissions(selectedRoleId, newPermissions);

            // Refresh the main table to show updated data.
            loadStaffData();
            clearFields();
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "An error occurred during the update.", "Error", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_updatebtnActionPerformed

    private void deletebtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deletebtnActionPerformed
        
        int selectedRow = jTable1.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a staff member to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this staff member?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            String staffId = jTable1.getValueAt(selectedRow, 0).toString();
            
            try {
                // Start a transaction to ensure both deletions happen or none do
                MySQL.excute("SET autocommit = 0;");

                // Delete associated permissions first
                MySQL.excute("DELETE FROM `role_permissions` WHERE `role_id` = (SELECT `role_id` FROM `staff` WHERE `staff_id` = '" + staffId + "')");

                // Then delete the staff member
                MySQL.excute("DELETE FROM `staff` WHERE `staff_id` = '" + staffId + "'");

                // Commit the transaction
                MySQL.excute("COMMIT;");
                
                JOptionPane.showMessageDialog(this, "Staff member deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                // Refresh the table and clear input fields
                loadStaffData();
                clearFields();
                
            } catch (Exception e) {
                try {
                    MySQL.excute("ROLLBACK;");
                } catch (Exception ex) {
                    Logger.getLogger(staffManagement1.class.getName()).log(Level.SEVERE, null, ex);
                }
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "An error occurred during deletion.", "Error", JOptionPane.ERROR_MESSAGE);
            } finally {
                try {
                    MySQL.excute("SET autocommit = 1;");
                } catch (Exception ex) {
                    Logger.getLogger(staffManagement1.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }//GEN-LAST:event_deletebtnActionPerformed
    
    private void clearFields() {
        fname.setText("");
        lname.setText("");
        mobile.setText("");
        jComboBox1.setSelectedIndex(0);
        jPasswordField1.setText("");
        for (int i = 0; i < jTable2.getRowCount(); i++) {
            jTable2.setValueAt(false, i, 0);
        }
        jTable1.clearSelection();
    }
    
    class CheckboxRenderer extends JCheckBox implements TableCellRenderer {
        
        public CheckboxRenderer() {
            // Center the checkbox in the cell
            setHorizontalAlignment(JCheckBox.CENTER);
        }
        
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {

            // This method is called to get the component to draw.
            // The `value` object will be either `true` or `false`.
            if (value instanceof Boolean) {
                setSelected(((Boolean) value).booleanValue());
            }

            // Handle selection coloring
            if (isSelected) {
                setBackground(table.getSelectionBackground());
            } else {
                setBackground(table.getBackground());
            }
            return this;
        }
    }
    
    class CheckboxEditor extends AbstractCellEditor implements TableCellEditor {
        
        private JCheckBox component = new JCheckBox();
        
        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            component.setSelected(value instanceof Boolean ? (Boolean) value : false);
            return component;
        }
        
        @Override
        public Object getCellEditorValue() {
            return component.isSelected();
        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton addbtn;
    public javax.swing.JButton deletebtn;
    private javax.swing.JTextField fname;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextField lname;
    private javax.swing.JTextField mobile;
    public javax.swing.JButton updatebtn;
    // End of variables declaration//GEN-END:variables
}
