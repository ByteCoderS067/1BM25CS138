import java.util.Scanner;

enum Result { PASS, FAIL, ABSENT }

class Student {
    String usn, name;
    Integer marks
    Result status;

    Student(String usn, String name, int m) {
        this.usn = usn;
        this.name = name;
        this.marks = m;

        if (marks == -1) status = Result.ABSENT;
        else if (marks >= 40) status = Result.PASS;
        else status = Result.FAIL;
    }

    void display() {
        System.out.println("\nUSN: " + usn + " | Name: " + name + " | Marks: " + marks + " | Result: " + status);
    }
}

public class ExamResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter USN, Name, and Marks (-1 for Absent): ");
        Student s = new Student(sc.next(), sc.next(), sc.nextInt());
        s.display();
    }
}
