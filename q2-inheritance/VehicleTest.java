// Name: Michelle Acquah Oforiwa
// Student ID: 22494971
// Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 3.0, "Madina - Circle"),
            new Taxi("GW-5678-23", 5.0, true),
            new IntercityBus("AS-2468-22", 45, 20.0, "STC"),
            new VipBus("GT-1357-25", 30, 20.0, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}