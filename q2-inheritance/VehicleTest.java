public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1224-24", "Accra - Madina", 17, 5.00),
            new Taxi("GT-4478-24", "Osu - Airport", 4, 10.00, 3.50, 8.0),
            new IntercityBus("AS-9012-24", "Accra - Kumasi", 45, 0.45, 250.0, 5.00),
            new VipBus("AS-3376-24", "Accra - Kumasi", 30, 0.45, 250.0, 5.00, 40.00)
        };

        double total = 0;
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.describe());
            System.out.println("  Fare for 2 passengers: GHS "
                    + String.format("%.2f", vehicle.fareFor(2)));
            total += vehicle.baseFare();
        }
        System.out.printf("Total of base fares: GHS %.2f%n", total);

        try {
            new Trotro("", "Accra - Tema", 15, 5.00);
            System.out.println("ERROR: blank registration was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("Correctly rejected: " + e.getMessage());
        }
    }
}