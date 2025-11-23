import java.util.Scanner;

public class LoginSystem {

    // Use a static final instance for the database and scanner for better resource management
    private static final UserDatabase database = new UserDatabase();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════╗");
        System.out.println("║     نظام تسجيل الدخول       ║");
        System.out.println("║       (Java Console)         ║");
        System.out.println("╚══════════════════════════════╝");

        boolean running = true;

        while (running) {
            showMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": registerNewUser(); break;
                case "2": loginUser(); break;
                case "3": database.listUsers(); break;
                case "4":
                    running = false;
                    System.out.println("\n👋 شكراً لاستخدامك النظام!");
                    break;
                default:
                    System.out.println("❌ اختيار غير صحيح! يرجى اختيار رقم من القائمة.");
            }

            if (running) {
                System.out.println("\nاضغط Enter للمتابعة...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n--- القائمة الرئيسية ---");
        System.out.println("1. تسجيل مستخدم جديد");
        System.out.println("2. تسجيل الدخول");
        System.out.println("3. عرض المستخدمين (للتجربة فقط)");
        System.out.println("4. خروج");
        System.out.print("اختر: ");
    }

    private static void registerNewUser() {
        System.out.println("\n--- تسجيل مستخدم جديد ---");
        System.out.print("اسم المستخدم: ");
        String username = scanner.nextLine().trim();

        System.out.print("كلمة المرور: ");
        String password = scanner.nextLine();

        System.out.print("تأكيد كلمة المرور: ");
        String confirmPassword = scanner.nextLine();

        if (!password.equals(confirmPassword)) {
            System.out.println("❌ كلمتا المرور غير متطابقتين!");
            return;
        }

        if (database.registerUser(username, password)) {
            System.out.println("\n✅ تم التسجيل بنجاح! يمكنك الآن تسجيل الدخول.");
        }
    }

    private static void loginUser() {
        System.out.println("\n--- تسجيل الدخول ---");
        System.out.print("اسم المستخدم: ");
        String username = scanner.nextLine().trim();

        System.out.print("كلمة المرور: ");
        String password = scanner.nextLine();

        if (database.login(username, password)) {
            System.out.println("\n✅ تسجيل دخول ناجح! 🎉");
            showUserDashboard(username);
        } else {
            System.out.println("\n❌ اسم المستخدم أو كلمة المرور غير صحيحة!");
        }
    }

    private static void showUserDashboard(String username) {
        System.out.println("\n=====================================");
        System.out.println("🔵 مرحباً بك في لوحة التحكم يا " + username + "!");
        System.out.println("هنا يمكن إضافة المزيد من وظائف التطبيق.");
        System.out.println("=====================================");
    }
}
