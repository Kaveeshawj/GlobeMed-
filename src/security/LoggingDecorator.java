package security;

import java.time.LocalDateTime;

public class LoggingDecorator implements AuthenticationHandler {
    private final AuthenticationHandler wrappedHandler;

    public LoggingDecorator(AuthenticationHandler handler) {
        this.wrappedHandler = handler;
    }

    @Override
    public void setNextHandler(AuthenticationHandler nextHandler) {
        wrappedHandler.setNextHandler(nextHandler);
    }

    @Override
    public boolean handleAuthentication(String username, String password) {
        boolean success = wrappedHandler.handleAuthentication(username, password);
        String status = success ? "SUCCESS" : "FAILURE";
        System.out.println("LOG: Login attempt for '" + username + "' at " + LocalDateTime.now() + " - " + status);
        return success;
    }
}