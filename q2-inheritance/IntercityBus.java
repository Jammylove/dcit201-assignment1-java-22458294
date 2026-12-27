public class IntercityBus extends Vehicle {
    private final double farePerKm;
    private final double distanceKm;
    private final double terminalFee;

    public IntercityBus(String registrationNumber, String route, int capacity,
                        double farePerKm, double distanceKm, double terminalFee) {
        super(registrationNumber, route, capacity);
        if (farePerKm < 0 || distanceKm < 0 || terminalFee < 0) {
            throw new IllegalArgumentException("Bus charges cannot be negative");
        }
        this.farePerKm = farePerKm;
        this.distanceKm = distanceKm;
        this.terminalFee = terminalFee;
    }

    @Override
    public double baseFare() {
        return farePerKm * distanceKm + terminalFee;
    }

    @Override
    public String vehicleType() {
        return "Intercity Bus";
    }
}