public class VipBus extends IntercityBus {
    private final double luxurySurcharge;

    public VipBus(String registrationNumber, String route, int capacity,
                  double farePerKm, double distanceKm, double terminalFee,
                  double luxurySurcharge) {
        super(registrationNumber, route, capacity,
              farePerKm, distanceKm, terminalFee);
        if (luxurySurcharge < 0) {
            throw new IllegalArgumentException("Surcharge cannot be negative");
        }
        this.luxurySurcharge = luxurySurcharge;
    }

    @Override
    public double baseFare() {
        return super.baseFare() + luxurySurcharge;
    }

    @Override
    public String vehicleType() {
        return "VIP Bus";
    }
}