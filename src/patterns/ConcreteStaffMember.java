package patterns;

import model.MySQL;

public class ConcreteStaffMember implements StaffComponent {
    private String staffId;
    private String firstName;
    private String lastName;
    private String contact;
    private int roleId;

    public ConcreteStaffMember(String staffId, String firstName, String lastName, String contact, int roleId) {
        this.staffId = staffId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.contact = contact;
        this.roleId = roleId;
    }

    @Override
    public String getName() {
        return firstName + " " + lastName;
    }

    @Override
    public String getMobile() {
        return contact;
    }
    
    @Override
    public int getRoleId() {
        return roleId;
    }

    @Override
    public void updateRoleAndPermissions(int newRoleId, java.util.Set<Integer> permissions) {
        
        try {
            String updateSql = "UPDATE `staff` SET `role_id` = '" + newRoleId + "' WHERE `staff_id` = '" + this.staffId + "'";
            MySQL.excute(updateSql);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
