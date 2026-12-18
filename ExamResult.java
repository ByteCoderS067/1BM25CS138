import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class ExamStudent {
    String usn;
    String name;
    int marks;
    Result status;

    ExamStudent(String usn, String name, int marks) {
        this.usn = usn;
        this.name = name;
        this.marks = marks;

        if (marks == -1) {
            status = Result.ABSENT;
        } else if (marks >= 40) {
            status = Result.PASS;
        } else {
            status = Result.FAIL;
        }
    }

    void display() {
        System.out.println("\nUSN: " + usn + " | Name: " + name + " | Marks: " + marks + " | Result: " + status);
    }
}

public class ExamResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks (-1 if Absent): ");
        int marks = sc.nextInt();

        ExamStudent s = new ExamStudent(usn, name, marks);
        s.display();

        sc.close();
    }
}
