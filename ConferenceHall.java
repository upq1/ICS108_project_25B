/*
 * venue type for meetings and conferences
 */
public class ConferenceHall extends Venue {
    private boolean hasProjector;
    private boolean hasSoundSystem;

    // creates a new conference hall
    public ConferenceHall(String name, int capacity,
                          boolean hasProjector, boolean hasSoundSystem) {
        super(name, capacity);
        this.hasProjector = hasProjector;
        this.hasSoundSystem = hasSoundSystem;
    }

    // checks if the hall has a projector
    public boolean hasProjector() {
        return hasProjector;
    }

    // changes the projector option
    public void setHasProjector(boolean hasProjector) {
        this.hasProjector = hasProjector;
    }

    // checks if the hall has a sound system
    public boolean hasSoundSystem() {
        return hasSoundSystem;
    }

    // changes the sound system option
    public void setHasSoundSystem(boolean hasSoundSystem) {
        this.hasSoundSystem = hasSoundSystem;
    }

    // returns the venue type
    @Override
    public String getVenueType() {
        return "Conference Hall";
    }

    // returns conference hall details
    @Override
    protected String getSpecificInfo() {
        return "Projector: " + (hasProjector ? "Yes" : "No")
                + " | Sound System: " + (hasSoundSystem ? "Yes" : "No");
    }
}