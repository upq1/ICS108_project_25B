/*
 * venue type for sports events
 */
public class SportsArea extends Venue {
    private String sportSupported;
    private boolean hasLighting;

    // creates a new sports area
    public SportsArea(String name, int capacity, String sportSupported, boolean hasLighting) {
        super(name, capacity);
        setSportSupported(sportSupported);
        this.hasLighting = hasLighting;
    }

    // gets the supported sport
    public String getSportSupported() {
        return sportSupported;
    }

    // changes the supported sport after checking it
    public void setSportSupported(String sportSupported) {
        if (sportSupported == null || sportSupported.trim().isEmpty()) {
            throw new IllegalArgumentException("Sport supported cannot be empty.");
        }
        this.sportSupported = sportSupported.trim();
    }

    // checks if the sports area has lighting
    public boolean hasLighting() {
        return hasLighting;
    }

    // changes the lighting option
    public void setHasLighting(boolean hasLighting) {
        this.hasLighting = hasLighting;
    }

    // returns the venue type
    @Override
    public String getVenueType() {
        return "Sports Area";
    }

    // returns sports area details
    @Override
    protected String getSpecificInfo() {
        return "Sport Supported: " + sportSupported
                + " | Lighting: " + (hasLighting ? "Yes" : "No");
    }
}