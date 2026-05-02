package rs.aleksa.rfid.auth;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final JwtService jwtService;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    private final String adminUsername;
    private final String adminPasswordHash;

    public AuthController(JwtService jwtService,
                          @Value("${security.admin.username:admin}") String adminUsername,
                          @Value("${security.admin.password-hash:$2a$10$qQM8DR7Kq6yn9J8Mz0HkVuV2b8vNccA0j2PD7WvyaManIeZDV4SSW}") String adminPasswordHash) {
        this.jwtService = jwtService;
        this.adminUsername = adminUsername;
        this.adminPasswordHash = adminPasswordHash;
    }

    @PostMapping("/login")
    public AuthDtos.LoginResponse login(@RequestBody AuthDtos.LoginRequest request) {
        if (request == null || request.username() == null || request.password() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "username and password are required");
        }
        if (!adminUsername.equals(request.username()) || !encoder.matches(request.password(), adminPasswordHash)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
        }
        return new AuthDtos.LoginResponse(jwtService.generate(request.username()), "Bearer");
    }
}
