package rs.aleksa.rfid.auth;

public class AuthDtos {
    public record LoginRequest(String username, String password) {}
    public record LoginResponse(String token, String tokenType) {}
}
