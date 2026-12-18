import java.util.LinkedList;

public class BusRoute {
    public static void main(String[] args) {
        LinkedList<String> stops = new LinkedList<>();

        stops.addLast("Majestic");
        stops.addFirst("Banashankari");
        stops.add(1, "Jayanagar");
        stops.addLast("BTM Layout");
        System.out.println("Initial bus route: " + stops);

        String target = "Jayanagar";
        if (stops.contains(target)) {
            System.out.println(target + " found at index " + stops.indexOf(target));
        } else {
            System.out.println(target + " not found in route.");
        }

        if (stops.remove("Majestic")) {
            System.out.println("Removed stop: Majestic");
        } else {
            System.out.println("Majestic was not in the route.");
        }

        String removedFirst = stops.remove(0);
        System.out.println("Removed first stop (" + removedFirst + ")");

        System.out.println("Final bus route: " + stops);
    }
}
