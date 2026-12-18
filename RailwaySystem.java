import java.util.Scanner;

abstract class TrainTicket {
    String passengerName;
    String trainName;
    double distance;

    TrainTicket(String passengerName, String trainName, double distance) {
        this.passengerName = passengerName;
        this.trainName = trainName;
        this.distance = distance;
    }

    abstract double calculateFare();

    void displayTicket(String coachType) {
        System.out.println("\nTicket Details:");
        System.out.println("Passenger : " + passengerName);
        System.out.println("Train     : " + trainName);
        System.out.println("Coach     : " + coachType);
        System.out.println("Distance  : " + distance + " km");
        System.out.println("Total Fare: Rs. " + calculateFare());
    }
}

class SleeperTicket extends TrainTicket {
    SleeperTicket(String passengerName, String trainName, double distance) {
        super(passengerName, trainName, distance);
    }

    double calculateFare() {
        return (distance * 1.5) + 30; // base fare + reservation charge
    }
}

class ACTicket extends TrainTicket {
    ACTicket(String passengerName, String trainName, double distance) {
        super(passengerName, trainName, distance);
    }

    double calculateFare() {
        return (distance * 3.0) + 60; // AC fare + reservation charge
    }
}

public class RailwaySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Train Name: ");
        String train = sc.nextLine();

        System.out.print("Enter Distance (in km): ");
        double dist = sc.nextDouble();

        System.out.print("Select Coach (1 for Sleeper, 2 for AC): ");
        int choice = sc.nextInt();

        TrainTicket ticket;
        if (choice == 1) {
            ticket = new SleeperTicket(name, train, dist);
            ticket.displayTicket("Sleeper");
        } else if (choice == 2) {
            ticket = new ACTicket(name, train, dist);
            ticket.displayTicket("AC 3-Tier");
        } else {
            System.out.println("Invalid coach choice.");
        }

        sc.close();
    }
}
