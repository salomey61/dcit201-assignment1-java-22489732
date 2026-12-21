// Name: SALOMEY APPIAH
// Student ID: 22489732
// Question 2: Inheritance (VehicleTest)

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[5];
        vehicles[0] = new Vehicle("GR-0001-24", 10, 5.0);
        vehicles[1] = new Trotro("GR-1234-24", 15, 2.0, "Madina - Circle");
        vehicles[2] = new Taxi("GT-5678-23", 6.0, true);
        vehicles[3] = new IntercityBus("AS-4321-22", 60, 20.0, "STC");
        vehicles[4] = new VipBus("GW-9999-24", 45, 30.0, "VIP Jeoun", true);

        for (int i = 0; i < vehicles.length; i++) {
            System.out.println(vehicles[i].getDetails());
            System.out.println("  Fare for 20 km: GHS " + String.format("%.2f", vehicles[i].calculateFare(20)));
        }
    }
}
