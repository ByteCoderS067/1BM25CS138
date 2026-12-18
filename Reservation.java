import java.util.InputMismatchException;
import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
        public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

public class Reservation {
    private static final int TOTAL_SEATS = 50;
    private boolean[] bookedSeats = new boolean[TOTAL_SEATS + 1];

    public void reserveSeat(int seatNumber) throws SeatAlreadyBookedException {
        if (seatNumber < 1 || seatNumber > TOTAL_SEATS) {
            throw new IllegalArgumentException("Error: Invalid seat number (" + seatNumber + "). Please choose a seat between 1 and " + TOTAL_SEATS + ".");
        }

        if (bookedSeats[seatNumber]) {
            throw new SeatAlreadyBookedException("Error: Seat number " + seatNumber + " is already booked!");
        }

        bookedSeats[seatNumber] = true;
        System.out.println("Success: Seat number " + seatNumber + " has been successfully reserved for you.");
    }

    public static void main(String[] args) {
        Reservation system = new Reservation();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter seat number to reserve (1 - 50): ");

        try {
            int seat = scanner.nextInt();
            system.reserveSeat(seat);
        } catch (InputMismatchException e) {
            System.out.println("Input Error: Please enter a valid numeric value for the seat number.");
        } catch (SeatAlreadyBookedException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            System.out.println("Transaction status: Reservation process completed.");
            scanner.close();
        }
    }
}
