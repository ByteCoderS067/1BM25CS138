import java.util.LinkedList;

public class BusRoute {
    public static void main(String[] args) {
        LinkedList<String> stops = new LinkedList<>();

        stops.addLast("Majestic");
        stops.addFirst("Banashankari");
        stops.add(1, "Jayanagar"); 
        System.out.println("Added stops successfully: " + stops);

        String search = "Jayanagar";
        if (stops.contains(search))
            System.out.println("Found stop: " + search + " at index " + stops.indexOf(search));
        else
            System.out.println(search + " not found.");

        if (stops.remove("Majestic"))
            System.out.println("Removed 'Majestic' successfully.");
        else
            System.out.println("Stop not found.");

        System.out.println("Removed at index 0: " + stops.remove(0));

        System.out.println("Final Route: " + stops);
    }
}
