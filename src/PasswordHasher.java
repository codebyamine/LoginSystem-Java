import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

public class PasswordHasher {

    private static final int SALT_LENGTH = 16; // 16 bytes for salt

    /**
     * Generates a cryptographically secure random salt.
     * @return A Base64 encoded salt string.
     */
    public static String generateSalt() {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[SALT_LENGTH];
        random.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }

    /**
     * Hashes the password using SHA-256 with a provided salt.
     * @param password The plain text password.
     * @param salt The salt string.
     * @return The SHA-256 hash as a hex string, or null on error.
     */
    public static String hashPassword(String password, String salt) {
        try {
            // Combine password and salt before hashing
            String saltedPassword = password + salt;
            
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            
            // Hash the salted password
            byte[] hashBytes = md.digest(saltedPassword.getBytes());

            // Convert byte array to hex string
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }

            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            // This should not happen with SHA-256
            System.err.println("خطأ في التشفير: " + e.getMessage());
            return null;
        }
    }

    /**
     * Verifies a plain text password against a stored hash and salt.
     * @param password The plain text password to verify.
     * @param storedHash The stored hash.
     * @param storedSalt The stored salt.
     * @return true if the password matches the hash, false otherwise.
     */
    public static boolean verifyPassword(String password, String storedHash, String storedSalt) {
        String newHash = hashPassword(password, storedSalt);
        return newHash != null && newHash.equals(storedHash);
    }
}
