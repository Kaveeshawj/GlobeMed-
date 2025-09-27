package security;

import model.MySQL;
import java.sql.ResultSet;

public class UsernameCheckHandler implements AuthenticationHandler {
    private AuthenticationHandler nextHandler;

    @Override
    public void setNextHandler(AuthenticationHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public boolean handleAuthentication(String username, String password) {
        try {
            ResultSet resultset = MySQL.excute("SELECT `contact` FROM `staff` WHERE `contact`='" + username + "'");
            if (resultset.next()) {
                if (nextHandler != null) {
                    return nextHandler.handleAuthentication(username, password);
                }
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
