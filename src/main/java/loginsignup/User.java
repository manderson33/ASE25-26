package loginsignup;

/**
 * @author marilounanderson on 10/09/2025
 */

public class User {
    private Integer id;
    private String username;
    private String email;
    private String passwordHash;

    public User(Integer id, String username, String email, String passwordHash) {
        this.id = id; this.username = username; this.email = email; this.passwordHash = passwordHash;
    }
    public Integer getId() { return id; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getPasswordHash() { return passwordHash; }
}
