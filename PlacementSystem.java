import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

class PlacedStudent {
    String usn;
    String name;
    String branch;
    double cgpa;

    PlacedStudent(String usn, String name, String branch, double cgpa) {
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
        ArrayList<PlacedStudent> list = new ArrayList<>();
        HashMap<String, PlacedStudent> map = new HashMap<>();

        PlacedStudent s1 = new PlacedStudent("1BM25CS101", "Rahul", "CSE", 8.9);
        PlacedStudent s2 = new PlacedStudent("1BM25EC045", "Sneha", "ECE", 9.2);
        PlacedStudent s3 = new PlacedStudent("1BM25CS118", "Karthik", "CSE", 8.5);

        list.add(s1);
        map.put(s1.usn, s1);

        list.add(s2);
        map.put(s2.usn, s2);

        list.add(s3);
        map.put(s3.usn, s3);

        System.out.println("Searching 1BM25CS101:");
        System.out.println(map.get("1BM25CS101"));

        PlacedStudent removed = map.remove("1BM25EC045");
        if (removed != null) {
            list.remove(removed);
            System.out.println("\nRemoved student: " + removed.usn);
        }

        System.out.println("\nRegistered Students:");
        Iterator<PlacedStudent> it = list.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
