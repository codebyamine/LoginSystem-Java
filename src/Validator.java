import java.util.regex.Pattern;

public class Validator {

    private static final int MIN_USERNAME_LENGTH = 3;
    private static final int MAX_USERNAME_LENGTH = 20;
    private static final int MIN_PASSWORD_LENGTH = 8; // Increased minimum length for better security

    public static boolean isValidUsername(String username) {
        if (username == null || username.trim().isEmpty()) return false;
        
        int len = username.length();
        if (len < MIN_USERNAME_LENGTH || len > MAX_USERNAME_LENGTH) return false;

        // Allows letters, numbers, and underscore
        return Pattern.matches("^[a-zA-Z0-9_]+$", username);
    }

    public static boolean isValidPassword(String password) {
        if (password == null || password.isEmpty()) return false;

        if (password.length() < MIN_PASSWORD_LENGTH) return false;

        // Enforce complexity: at least one uppercase, one lowercase, one digit, and one special character
        boolean hasUpper = false, hasLower = false, hasDigit = false, hasSpecial = false;

        // Regex for special characters: [^a-zA-Z0-9\s]
        Pattern specialCharPattern = Pattern.compile("[^a-zA-Z0-9\\s]");

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else if (specialCharPattern.matcher(String.valueOf(c)).matches()) hasSpecial = true;
        }

        return hasUpper && hasLower && hasDigit && hasSpecial;
    }

    public static void printPasswordRequirements() {
        System.out.println("متطلبات كلمة المرور:");
        System.out.println("- على الأقل " + MIN_PASSWORD_LENGTH + " أحرف");
        System.out.println("- تحتوي على حرف كبير");
        System.out.println("- تحتوي على حرف صغير");
        System.out.println("- تحتوي على رقم");
        System.out.println("- تحتوي على رمز خاص (مثل !@#$%)");
    }
}
