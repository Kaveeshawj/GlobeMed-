package patterns;

import javax.swing.JOptionPane;
import model.MySQL;

abstract class StaffDecorator implements StaffComponent {
    protected StaffComponent decoratedStaff;

    public StaffDecorator(StaffComponent decoratedStaff) {
        this.decoratedStaff = decoratedStaff;
    }
    
    @Override
    public String getName() {
        return decoratedStaff.getName();
    }
    
    @Override
    public String getMobile() {
        return decoratedStaff.getMobile();
    }
    
    @Override
    public int getRoleId() {
        return decoratedStaff.getRoleId();
    }

 
}

public class RolePermissionUpdaterDecorator extends StaffDecorator {

    private String staffId;
    private int newRoleId;
    private java.util.Set<Integer> newPermissions;

    public RolePermissionUpdaterDecorator(StaffComponent decoratedStaff, String staffId, int newRoleId, java.util.Set<Integer> newPermissions) {
        super(decoratedStaff);
        this.staffId = staffId;
        this.newRoleId = newRoleId;
        this.newPermissions = newPermissions;
    }

    @Override
    public void updateRoleAndPermissions(int newRoleId, java.util.Set<Integer> permissions) {
        try {
            decoratedStaff.updateRoleAndPermissions(newRoleId, permissions);

           
            MySQL.excute("DELETE FROM `role_permissions` WHERE `role_id` = '" + newRoleId + "'");

            for (Integer permissionId : permissions) {
                MySQL.excute("INSERT INTO `role_permissions` (`role_id`, `permission_id`, `is_granted`) VALUES ('" + newRoleId + "', '" + permissionId + "', 1)");
            }
            
            JOptionPane.showMessageDialog(null, "Staff member and role permissions updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error updating staff member and role permissions.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
