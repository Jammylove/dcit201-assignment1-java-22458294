
public abstract class Vehicle {
     private final String registrationNumber;
    private final String route;
    private final int capacity;

    protected Vehicle(String registrationNumber, String route, int capacity) {
        if (registrationNumber == null || registrationNumber.isBlank()) {
            throw new IllegalArgumentException("Registration number is required");
        }
        if (route == null || route.isBlank()) {
            throw new IllegalArgumentException("Route is required");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.registrationNumber = registrationNumber;
        this.route = route;
        this.capacity = capacity;
    }   
        public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getRoute() {
        return route;
    }

    public int getCapacity() {
        return capacity;
    }

    public abstract double baseFare();

    public abstract String vehicleType();

    public double fareFor(int passengers) {
        if (passengers <= 0) {
            throw new IllegalArgumentException("Passengers must be positive");
        }
        return baseFare() * passengers;
    }
       public String describe() {
        return vehicleType() + " " + registrationNumber
                + " | Route: " + route
                + " | Capacity: " + capacity
                + " | Base fare: GHS " + String.format("%.2f", baseFare());
    }

    @Override
    public String toString() {
        return describe();
    } 
}
