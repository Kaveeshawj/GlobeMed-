package security;

public interface AuthenticationHandler {
    void setNextHandler(AuthenticationHandler nextHandler);
    boolean handleAuthentication(String username, String password);
}