package ra.edu.ex2.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.ex2.entity.UserAccount;
import ra.edu.ex2.service.AuthService;
import ra.edu.ex2.service.JwtService;

import java.util.Map;

@RestController
public class AuthController {
    private final AuthService authService;
    private final JwtService jwtService;

    public AuthController(AuthService authService, JwtService jwtService) {
        this.authService = authService;
        this.jwtService = jwtService;
    }

    @PostMapping("/api/auth/login")
    public Map<String, String> login(@RequestBody Map<String, String> body) {
        UserAccount user = authService.findByUsername(body.get("username"));
        if (!user.getPassword().equals(body.get("password"))) {
            throw new RuntimeException("Invalid credentials");
        }
        return Map.of("token", jwtService.generateToken(user));
    }
}
