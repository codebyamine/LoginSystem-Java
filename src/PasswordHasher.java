import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

public class PasswordHasher {

    private static final int SALT_LENGTH = 16; 

    
    public static String generateSalt() {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[SALT_LENGTH];
        random.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }

    
    public static String hashPassword(String password, String salt) {
        try {
            
            String saltedPassword = password + salt;
            
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            
            
            byte[] hashBytes = md.digest(saltedPassword.getBytes());

            
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }

            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            
            System.err.println("خطأ في التشفير: " + e.getMessage());
            return null;
        }
    }

    
    public static boolean verifyPassword(String password, String storedHash, String storedSalt) {
        String newHash = hashPassword(password, storedSalt);
        return newHash != null && newHash.equals(storedHash);
    }
}
