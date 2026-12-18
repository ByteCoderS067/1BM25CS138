import java.util.InputMismatchException;
import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String msg) {
        super(msg);
    }
}

public class Reservation {
    static final int TOTAL_SEATS = 50;
    boolean[] booked = new boolean[TOTAL_SEATS + 1];

    public void reserveSeat(int seat) throws SeatAlreadyBookedException {
        if (seat < 1 || seat > TOTAL_SEATS) {
            throw new IllegalArgumentException("Invalid seat number! Choose between 1 and " + TOTAL_SEATS + ".");
        }
        if (booked[seat]) {
            throw new SeatAlreadyBookedException("Seat " + seat + " is already booked.");
        }
        booked[seat] = true;
        System.out.println("Seat " + seat + " booked successfully.");
    }

    public static void main(String[] args) {
        Reservation bus = new Reservation();
        Scanner sc = new Scanner(System.in);

        // Pre-book a seat so SeatAlreadyBookedException can also be tested directly
        bus.booked[5] = true;

        try {
            while (true) {
                System.out.print("\nEnter seat number to book (1-50, or 0 to exit): ");
                try {
                    int seat = sc.nextInt();
                    if (seat == 0) {
                        break;
                    }
                    bus.reserveSeat(seat);
                } catch (InputMismatchException e) {
                    System.out.println("Please enter a valid number.");
                    sc.nextLine(); // clear invalid input
                } catch (SeatAlreadyBookedException | IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }
        } finally {
            System.out.println("Booking session ended.");
            sc.close();
        }
    }
}
