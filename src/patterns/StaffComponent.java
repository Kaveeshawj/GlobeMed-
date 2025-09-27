package patterns;


// 1. Component Interface: Defines the common operations.
public interface StaffComponent {

    String getName();

    String getMobile();

    int getRoleId();

    void updateRoleAndPermissions(int newRoleId, java.util.Set<Integer> permissions);
}
