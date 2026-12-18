import java.util.*;

class Student {
    String usn, name, branch;
    double cgpa;

    Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    public String toString() {
        return usn + " | " + name + " | " + branch + " | CGPA: " + cgpa;
    }
}

public class PlacementSystem {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        HashMap<String, Student> map = new HashMap<>();

        Student s1 = new Student("1RV23CS001", "Aarav", "CSE", 8.9);
        Student s2 = new Student("1RV23EC012", "Diya", "ECE", 9.2);
        list.add(s1); map.put(s1.usn, s1);
        list.add(s2); map.put(s2.usn, s2);

        System.out.println("Search Result: " + map.get("1RV23CS001"));

        Student removed = map.remove("1RV23EC012");
        list.remove(removed);
        System.out.println("Removed 1RV23EC012.");

        System.out.println("\nRegistered Students:");
        Iterator<Student> it = list.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
