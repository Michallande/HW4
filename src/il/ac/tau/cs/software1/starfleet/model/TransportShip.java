package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

public class TransportShip extends myAbstractSpaceship {
    private static final int BASE_COST = 3000;
    private static final int COST_PER_CARGO_MEGATON = 5;
    private static final int COST_PER_PASSENGER = 3;

    private final int cargoCapacity;
    private final int passengerCapacity;

    public TransportShip(String name, int commissionYear, float maximalSpeed,
                         Set<CrewMember> crewMembers, int cargoCapacity, int passengerCapacity) {
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.cargoCapacity = cargoCapacity;
        this.passengerCapacity = passengerCapacity;
    }

    public int getCargoCapacity() {
        return cargoCapacity;
    }

    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    @Override
    public int getAnnualMaintenanceCost() {
        return BASE_COST
                + COST_PER_CARGO_MEGATON * cargoCapacity
                + COST_PER_PASSENGER * passengerCapacity;
    }

    @Override
    public String toString() {
        return super.toString()
                + "\n\tCargoCapacity=" + cargoCapacity
                + "\n\tPassengerCapacity=" + passengerCapacity;
    }
}
