package ra.edu.ex2.entity;

import java.util.Set;

public class UserAccount {
    private String username;
    private String password;
    private Set<String> roles;

    public UserAccount(String username, String password, Set<String> roles) {
        this.username = username;
        this.password = password;
        this.roles = roles;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public Set<String> getRoles() {
        return roles;
    }
}
