import java.util.regex.Pattern;

public class User {
    private String username;
    private String passwordHash;
    private String salt; // Added salt field

    public User(String username, String passwordHash, String salt) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.salt = salt;
    }

    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }
    
    public String getSalt() {
        return salt;
    }

    @Override
    public String toString() {
        // Format: username:passwordHash:salt
        return username + ":" + passwordHash + ":" + salt;
    }

    public static User fromString(String line) {
        String[] parts = line.split(":");
        // Expecting 3 parts now: username, passwordHash, salt
        if (parts.length == 3) {
            return new User(parts[0], parts[1], parts[2]);
        }
        return null;
    }
}
