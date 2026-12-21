// Name: SALOMEY APPIAH
// Student ID: 22489732
// Question 2: Inheritance (VipBus)

public class VipBus extends IntercityBus {
    private boolean hasWifi;

    public VipBus(String reg, int capacity, double baseFare, String company, boolean hasWifi) {
        super(reg, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        return 1.5 * super.calculateFare(km);
    }

    @Override
    public String getDetails() {
        String wifi;
        if (hasWifi) {
            wifi = "Yes";
        } else {
            wifi = "No";
        }
        return super.getDetails() + " | Wi-Fi: " + wifi;
    }
}
