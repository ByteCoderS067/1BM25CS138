interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    String vehNo;
    String vehType;
    double hours;

    public VehicleParking(String vehNo, String vehType, double hours) {
        this.vehNo = vehNo;
        this.vehType = vehType;
        this.hours = hours;
    }

    public void printDetails(double charge) {
        System.out.println(vehType + " (" + vehNo + ") - Parked for " + hours + " hrs | Charge: Rs. " + charge);
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {
    public TwoWheeler(String vehNo, double hours) {
        super(vehNo, "Two Wheeler", hours);
    }

    public double calculateCharge() {
        if (hours <= 2) {
            return hours * 20;
        } else {
            return 40 + (hours - 2) * 10;
        }
    }

    public void displayParkingDetails() {
        printDetails(calculateCharge());
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {
    public FourWheeler(String vehNo, double hours) {
        super(vehNo, "Four Wheeler", hours);
    }

    public double calculateCharge() {
        if (hours <= 2) {
            return hours * 50;
        } else {
            return 100 + (hours - 2) * 30;
        }
    }

    public void displayParkingDetails() {
        printDetails(calculateCharge());
    }
}

public class ParkingCharges {
    public static void main(String[] args) {
        ParkingCharge p;

        p = new TwoWheeler("KA-01-AB-1234", 4);
        p.displayParkingDetails();

        p = new FourWheeler("KA-05-MJ-5678", 4);
        p.displayParkingDetails();
    }
}
