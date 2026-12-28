// Name: Michelle Acquah Oforiwa
// Student ID: 22494971
// Question 2

public class Vehicle {
    public static final double RATE_PER_KM = 1.50;

    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;   // subclasses can use this directly

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    // final: subclasses cannot override this
    public final String getRegistrationNumber() { return registrationNumber; }
    public int getCapacity() { return capacity; }

    public double calculateFare(double km) {
        return baseFare + RATE_PER_KM * km;
    }

    public String getDetails() {
        return "Reg: " + registrationNumber + " | Capacity: " + capacity;
    }
}