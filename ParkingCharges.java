interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    String vehNo, vehType;
    double hours;

    public VehicleParking(String vehNo, String vehType, double hours) {
        this.vehNo = vehNo;
        this.vehType = vehType;
        this.hours = hours;
    }

    public void printDetails(double charge) {
        System.out.println(vehType + " [" + vehNo + "] | Hours: " + hours + " | Charge: Rs. " + charge);
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {
    public TwoWheeler(String vehNo, double hours) {
        super(vehNo, "Two Wheeler", hours);
    }

    public double calculateCharge() {
        return hours <= 2 ? hours * 20 : 40 + (hours - 2) * 10;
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
        return hours <= 2 ? hours * 50 : 100 + (hours - 2) * 30;
    }

    public void displayParkingDetails() {
        printDetails(calculateCharge());
    }
}

public class Parking{
    public static void main(String[] args) {
        ParkingCharge p;
        p = new TwoWheeler("KA-01-1234", 4);
        p.displayParkingDetails();
        p = new FourWheeler("DL-02-5678", 4);
        p.displayParkingDetails();
    }
}
