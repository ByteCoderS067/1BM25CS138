import java.util.Scanner;

public class Student {
    int usn;
    String name;

    void accept(Scanner sc) {
        System.out.print("Enter USN (roll no): ");
        usn = sc.nextInt();
        sc.nextLine(); // clear newline from buffer

        System.out.print("Enter Name: ");
        name = sc.nextLine();
    }

    void display() {
        System.out.println("USN: " + usn + " | Name: " + name);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        Student[] arr = new Student[n];

        System.out.println("\nEnter student details:");
        for (int i = 0; i < n; i++) {
            System.out.println("Student " + (i + 1) + ":");
            arr[i] = new Student();
            arr[i].accept(sc);
        }

        System.out.println("\nStudent Details:");
        for (int i = 0; i < n; i++) {
            arr[i].display();
        }

        sc.close();
    }
}
