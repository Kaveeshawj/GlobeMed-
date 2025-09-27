package patterns;

import java.util.Set;

public class UserPermissions {
    private final Set<String> permissions;

    public UserPermissions(Set<String> permissions) {
        this.permissions = permissions;
    }

    public boolean hasPermission(String permission) {
        // Check if the permission exists in the set
        return permissions.contains(permission);
    }
}