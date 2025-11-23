import java.io.*;

public class UserDatabase {

    private static final String DB_FILE = "users.txt";

    
    public boolean userExists(String username) {
        try (BufferedReader reader = new BufferedReader(new FileReader(DB_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                User user = User.fromString(line);
                if (user != null && user.getUsername().equals(username)) {
                    return true;
                }
            }
        } catch (FileNotFoundException e) {
            
            return false;
        } catch (IOException e) {
            System.err.println("خطأ في قراءة الملف: " + e.getMessage());
        }
        return false;
    }

    
    public boolean registerUser(String username, String password) {

        if (!Validator.isValidUsername(username)) {
            System.out.println("❌ اسم المستخدم غير صالح! (يجب أن يكون بين 3 و 20 حرفاً، ويحتوي على أحرف إنجليزية وأرقام وشرطة سفلية فقط).");
            return false;
        }

        if (!Validator.isValidPassword(password)) {
            System.out.println("❌ كلمة المرور غير صالحة!");
            Validator.printPasswordRequirements();
            return false;
        }

        if (userExists(username)) {
            System.out.println("❌ اسم المستخدم موجود بالفعل!");
            return false;
        }

        
        String salt = PasswordHasher.generateSalt();
        String passwordHash = PasswordHasher.hashPassword(password, salt);

        if (passwordHash == null) {
            System.err.println("❌ فشل في تشفير كلمة المرور.");
            return false;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DB_FILE, true))) {
            User user = new User(username, passwordHash, salt);
            writer.write(user.toString());
            writer.newLine();
            return true;
        } catch (IOException e) {
            System.err.println("❌ خطأ في حفظ البيانات: " + e.getMessage());
            return false;
        }
    }

    
    public boolean login(String username, String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader(DB_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                User user = User.fromString(line);

                if (user != null && user.getUsername().equals(username)) {
                    
                    return PasswordHasher.verifyPassword(password, user.getPasswordHash(), user.getSalt());
                }
            }
        } catch (FileNotFoundException e) {
            
            System.out.println("❌ لا يوجد مستخدمين مسجلين. يرجى التسجيل أولاً.");
        } catch (IOException e) {
            System.err.println("❌ خطأ أثناء القراءة!");
        }

        return false;
    }

    
    public void listUsers() {
        System.out.println("\n📋 قائمة المستخدمين:");
        System.out.println("─────────────────────────────");

        try (BufferedReader reader = new BufferedReader(new FileReader(DB_FILE))) {
            String line;
            int count = 0;
            while ((line = reader.readLine()) != null) {
                User user = User.fromString(line);
                if (user != null) {
                    count++;
                    System.out.println(count + ". " + user.getUsername());
                }
            }
            if (count == 0) System.out.println("لا يوجد مستخدمين");
        } catch (Exception e) {
            System.out.println("لا يوجد مستخدمين");
        }

        System.out.println("─────────────────────────────");
    }
}
