import java.util.Scanner;

public class EmailOps {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email: ");
        String email = sc.nextLine().trim(); 
        System.out.println("9. Trimmed: " + email);

        System.out.println("1. Length: " + email.length());
        int at = email.indexOf('@');
        if (at > 0 && at < email.length() - 1) {
            String domain = email.substring(at + 1);
            System.out.println("2. Username: " + email.substring(0, at));
            System.out.println("3. Domain: " + domain + " | Valid BMSCE: " + domain.equalsIgnoreCase("bmsce.ac.in"));
        }

        
        String lower = email.toLowerCase();
        System.out.println("4. Lowercase: " + lower);

       
        System.out.print("Enter prefix: ");
        System.out.println("5. Starts with prefix: " + email.startsWith(sc.nextLine()));

     
        System.out.println("6. Ends with bmsce.ac.in: " + lower.endsWith("bmsce.ac.in"));

      
        System.out.println("7. Updated: " + lower.replace("bmsce.ac.in", "cse.bmsce.ac.in"));

      
        System.out.print("Enter sequence to search: ");
        System.out.println("8. Contains sequence: " + email.contains(sc.nextLine()));

     
        System.out.print("Enter second email: ");
        System.out.println("10. Identical (ignore case): " + email.equalsIgnoreCase(sc.nextLine().trim()));

        sc.close();
    }
}
