// Name: Khadijatu Joanita Alhassan | Student ID: 22450799 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Legon"),
            new Taxi("GW-5678-25", 4, 10.00, true),
            new IntercityBus("GT-2468-26", 50, 20.00, "STC"),
            new VipBus("GV-1357-26", 30, 40.00, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.printf("%s | 20 km fare: GHS %.2f%n",
                    vehicle.getDetails(), vehicle.calculateFare(20));
        }
    }
}
