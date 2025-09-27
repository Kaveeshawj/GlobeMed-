package patterns;

public interface ClaimHandler {
    void setNext(ClaimHandler handler);
    void handleClaim(InsuranceClaim claim);
}