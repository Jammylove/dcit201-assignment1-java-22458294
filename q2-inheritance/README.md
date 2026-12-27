# Q2 - Inheritance

## Design
- `Vehicle` is an abstract parent class with registration number, route, and capacity.
- `Trotro`, `Taxi`, and `IntercityBus` extend `Vehicle`.
- `VipBus` extends `IntercityBus`, showing multi-level inheritance.
- Each subclass overrides `baseFare()` and `vehicleType()`.

## Fare formulas
- Trotro: fare per passenger
- Taxi: flag fall + rate per km x distance
- Intercity Bus: fare per km x distance + terminal fee
- VIP Bus: intercity fare + luxury surcharge

## How to run
javac -d bin q2-inheritance/*.java
java -cp bin VehicleTest