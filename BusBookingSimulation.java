class BusCounter {
    private int seats = 1;

    // Without synchronization: two threads can read seats > 0 at the same time
    public void bookUnsafe(String name) {
        System.out.println(name + " checking seats...");
        if (seats > 0) {
            System.out.println(name + " saw " + seats + " seat left. Booking...");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
            seats--;
            System.out.println(name + " booked the seat! Seats left: " + seats);
        } else {
            System.out.println("Sorry " + name + ", no seats left.");
        }
    }

    // With synchronization: only one thread enters at a time
    public synchronized void bookSafe(String name) {
        System.out.println(name + " checking seats...");
        if (seats > 0) {
            System.out.println(name + " saw " + seats + " seat left. Booking...");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
            seats--;
            System.out.println(name + " booked the seat! Seats left: " + seats);
        } else {
            System.out.println("Sorry " + name + ", no seats left.");
        }
    }
}

public class BusBookingSimulation {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Without synchronization:");
        BusCounter bus1 = new BusCounter();
        Thread t1 = new Thread(new Runnable() {
            public void run() {
                bus1.bookUnsafe("Rahul");
            }
        });
        Thread t2 = new Thread(new Runnable() {
            public void run() {
                bus1.bookUnsafe("Sneha");
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("\nWith synchronization:");
        BusCounter bus2 = new BusCounter();
        Thread t3 = new Thread(new Runnable() {
            public void run() {
                bus2.bookSafe("Karthik");
            }
        });
        Thread t4 = new Thread(new Runnable() {
            public void run() {
                bus2.bookSafe("Priya");
            }
        });

        t3.start();
        t4.start();
        t3.join();
        t4.join();
    }
}
