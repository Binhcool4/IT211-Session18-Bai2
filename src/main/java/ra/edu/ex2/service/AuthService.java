package ra.edu.ex2.service;

import org.springframework.stereotype.Service;
import ra.edu.ex2.entity.UserAccount;

import java.util.Map;
import java.util.Set;

@Service
public class AuthService {
    private final Map<String, UserAccount> users;

    public AuthService() {
        this.users = Map.of(
                "admin", new UserAccount("admin", "admin123", Set.of("ADMIN")),
                "staff", new UserAccount("staff", "staff123", Set.of("STAFF")),
                "customer", new UserAccount("customer", "customer123", Set.of("CUSTOMER"))
        );
    }

    public UserAccount findByUsername(String username) {
        UserAccount user = users.get(username);
        if (user == null) {
            throw new RuntimeException("User not found");
        }
        return user;
    }
}
