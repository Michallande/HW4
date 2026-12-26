package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;
import java.util.Set;

public abstract class myAbstractSpaceship implements Spaceship {
    private static final int BASE_FIRE_POWER = 10;

    private final String name;
    private final int commissionYear;
    private final float maximalSpeed;
    private final Set<? extends CrewMember> crewMembers;

    protected myAbstractSpaceship(String name, int commissionYear, float maximalSpeed,
                                  Set<? extends CrewMember> crewMembers) {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
    }

    public String getName() {
        return name;
    }

    public int getCommissionYear() {
        return commissionYear;
    }

    public float getMaximalSpeed() {
        return maximalSpeed;
    }

    public Set<? extends CrewMember> getCrewMembers() {
        return crewMembers;
    }

    public int getFirePower() {
        return BASE_FIRE_POWER;
    }

    public abstract int getAnnualMaintenanceCost();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Spaceship)) {
            return false;
        }
        Spaceship other = (Spaceship) obj;
        return Objects.equals(this.name, other.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.name);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName()
                + "\n\tName=" + name
                + "\n\tCommissionYear=" + commissionYear
                + "\n\tMaximalSpeed=" + maximalSpeed
                + "\n\tFirePower=" + getFirePower()
                + "\n\tCrewMembers=" + crewMembers.size()
                + "\n\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost();
    }
}
