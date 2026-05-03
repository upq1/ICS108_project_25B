/*
 * venue type for open campus areas
 */
public class PublicSpace extends Venue {
    private boolean outdoor;
    private String locationDescription;

    // creates a new public space
    public PublicSpace(String name, int capacity,
                       boolean outdoor, String locationDescription) {
        super(name, capacity);
        this.outdoor = outdoor;
        setLocationDescription(locationDescription);
    }

    // checks if the space is outdoor
    public boolean isOutdoor() {
        return outdoor;
    }

    // changes the outdoor option
    public void setOutdoor(boolean outdoor) {
        this.outdoor = outdoor;
    }

    // gets the location description
    public String getLocationDescription() {
        return locationDescription;
    }

    // changes the location description after checking it
    public void setLocationDescription(String locationDescription) {
        if (locationDescription == null || locationDescription.trim().isEmpty()) {
            throw new IllegalArgumentException("Location description cannot be empty.");
        }
        this.locationDescription = locationDescription.trim();
    }

    // returns the venue type
    @Override
    public String getVenueType() {
        return "Public Space";
    }

    // returns public space details
    @Override
    protected String getSpecificInfo() {
        return "Outdoor: " + (outdoor ? "Yes" : "No")
                + " | Location: " + locationDescription;
    }
}