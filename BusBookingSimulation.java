class BusReservation {
    private int availableSeats = 1; 
    public void bookSeatUnsafe(String customerName) {
        System.out.println(customerName + " is checking seat availability...");
        
        if (availableSeats > 0) {
            System.out.println(customerName + " sees " + availableSeats + " seat available. Proceeding to book...");
            
            try {
                Thread.sleep(100); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            availableSeats--;
            System.out.println("SUCCESS (Unsafe): " + customerName + " booked the seat! Remaining seats: " + availableSeats);
        } else {
            System.out.println("FAILED (Unsafe): Sorry " + customerName + ", no seats available.");
            }
           }
        public synchronized void bookSeatSafe(String customerName) {
        System.out.println(customerName + " is checking seat availability...");
        
        if (availableSeats > 0) {
            System.out.println(customerName + " sees " + availableSeats + " seat available. Proceeding to book...");
            
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            availableSeats--;
            System.out.println("SUCCESS (Safe): " + customerName + " booked the seat! Remaining seats: " + availableSeats);
        } else {
            System.out.println("FAILED (Safe): Sorry " + customerName + ", no seats available.");
        }
    }
}

public class BusBookingSimulation {
    public static void main(String[] args) throws InterruptedException {
        
        System.out.println("\n=== WITHOUT SYNCHRONIZATION (RACE CONDITION) ===");
        BusReservation unsafeBus = new BusReservation();

        Thread customer1 = new Thread(() -> unsafeBus.bookSeatUnsafe("Customer A"));
        Thread customer2 = new Thread(() -> unsafeBus.bookSeatUnsafe("Customer B"));

        customer1.start();
        customer2.start();

        customer1.join();
        customer2.join();

        System.out.println("\n=== WITH SYNCHRONIZATION (THREAD-SAFE) ===");
        BusReservation safeBus = new BusReservation();

        Thread customer3 = new Thread(() -> safeBus.bookSeatSafe("Customer C"));
        Thread customer4 = new Thread(() -> safeBus.bookSeatSafe("Customer D"));

        customer3.start();
        customer4.start();
    }
}
