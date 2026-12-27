public class Taxi extends Vehicle {
    private final double flagFall;
    private final double ratePerKm;
    private final double distanceKm;

    public Taxi(String registrationNumber, String route, int capacity,
                double flagFall, double ratePerKm, double distanceKm) {
        super(registrationNumber, route, capacity);
        if (flagFall < 0 || ratePerKm < 0 || distanceKm < 0) {
            throw new IllegalArgumentException("Taxi charges cannot be negative");
        }
        this.flagFall = flagFall;
        this.ratePerKm = ratePerKm;
        this.distanceKm = distanceKm;
    }

    @Override
    public double baseFare() {
        return flagFall + ratePerKm * distanceKm;
    }

    @Override
    public String vehicleType() {
        return "Taxi";
    }
}