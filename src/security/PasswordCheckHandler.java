package security;

import model.MySQL;
import model.PasswordEncryptor;
import java.sql.ResultSet;

public class PasswordCheckHandler implements AuthenticationHandler {
    private AuthenticationHandler nextHandler;

    @Override
    public void setNextHandler(AuthenticationHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public boolean handleAuthentication(String username, String password) {
        try {
            ResultSet resultset = MySQL.excute("SELECT `password` FROM `staff` WHERE `contact`='" + username + "'");
            if (resultset.next()) {
                String storedPasswordHash = resultset.getString("password");
                String enteredPasswordHash = PasswordEncryptor.encrypt(password);
                return storedPasswordHash.equals(enteredPasswordHash);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}