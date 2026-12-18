import java.util.Scanner;

public class EmailOps {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email: ");
        String email = sc.nextLine().trim();

        System.out.println("1. Trimmed email: " + email);
        System.out.println("2. Length: " + email.length());

        int atIndex = email.indexOf('@');
        if (atIndex > 0 && atIndex < email.length() - 1) {
            String username = email.substring(0, atIndex);
            String domain = email.substring(atIndex + 1);
            System.out.println("3. Username: " + username);
            System.out.println("4. Domain: " + domain + " (Valid BMSCE: " + domain.equalsIgnoreCase("bmsce.ac.in") + ")");
        } else {
            System.out.println("3 & 4. Invalid email format (missing @).");
        }

        String lower = email.toLowerCase();
        System.out.println("5. Lowercase: " + lower);

        System.out.print("Enter prefix to check: ");
        String prefix = sc.nextLine();
        System.out.println("6. Starts with '" + prefix + "': " + email.startsWith(prefix));

        System.out.println("7. Ends with bmsce.ac.in: " + lower.endsWith("bmsce.ac.in"));
        System.out.println("8. Updated domain: " + lower.replace("bmsce.ac.in", "cse.bmsce.ac.in"));

        System.out.print("Enter word/sequence to search: ");
        String seq = sc.nextLine();
        System.out.println("9. Contains '" + seq + "': " + email.contains(seq));

        System.out.print("Enter second email to compare: ");
        String email2 = sc.nextLine().trim();
        System.out.println("10. Same email (ignore case): " + email.equalsIgnoreCase(email2));

        sc.close();
    }
}
