package Controller;

import Model.User;

public class AuthorizationService {

    // Checks if a user can perform a certain action
    public static boolean isAuthorized(User user, String action) {
        if (user == null) return false;
        int role = user.getRole(); // 1=Disabled, 2=Client, 3=Staff, 4=Manager, 5=Admin
        if (role == 1) return false; // Disabled users have no permissions

        switch(action) {
            case "VIEW_USERS":
            case "DELETE_USER":
            case "EDIT_ROLE":
            case "LOCK_USER":
            case "CHANGE_PASSWORD":

            case "VIEW_LOGS":
            case "CLEAR_LOGS":
            case "TOGGLE_DEBUG":
                return role == 5; // Only admin

            case "ADD_PRODUCT":
            case "EDIT_PRODUCT":
            case "DELETE_PRODUCT":
                return role == 3 || role == 4; // Only Staff and Manager

            case "VIEW_HISTORY":
                return role == 2 || role == 4; // Only Client and Manager

            case "PURCHASE":
                return role == 2; // Only Client

            case "VIEW_PRODUCTS":
                return role >= 2 && role <= 4; // All except Disabled and Admin

            default:
                return false;
        }
    }
}
