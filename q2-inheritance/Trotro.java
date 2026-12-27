public class Trotro extends Vehicle {
        private final double farePerPassenger;

    public Trotro(String registrationNumber, String route, int capacity,
                  double farePerPassenger) {
        super(registrationNumber, route, capacity);
        if (farePerPassenger < 0) {
            throw new IllegalArgumentException("Fare cannot be negative");
        }
        this.farePerPassenger = farePerPassenger;
    }

    @Override
    public double baseFare() {
        return farePerPassenger;
    }

    @Override
    public String vehicleType() {
        return "Trotro";
    }
}
