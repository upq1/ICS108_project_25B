import java.time.LocalDateTime;

/*
 * event type for sports activities
 */
public class SportsEvent extends Event {
    private String sportType;
    private int numberOfTeams;

    // creates a new sports event
    public SportsEvent(String name, LocalDateTime startDateTime,
                       LocalDateTime endDateTime, Venue venue,
                       AcademicDepartment sponsor, String sportType,
                       int numberOfTeams) {
        super(name, startDateTime, endDateTime, venue, sponsor);
        setSportType(sportType);
        setNumberOfTeams(numberOfTeams);
    }

    // gets the sport type
    public String getSportType() {
        return sportType;
    }

    // changes the sport type after checking it
    public void setSportType(String sportType) {
        if (sportType == null || sportType.trim().isEmpty()) {
            throw new IllegalArgumentException("Sport type cannot be empty.");
        }
        this.sportType = sportType.trim();
    }

    // gets the number of teams
    public int getNumberOfTeams() {
        return numberOfTeams;
    }

    // changes the number of teams after checking it
    public void setNumberOfTeams(int numberOfTeams) {
        if (numberOfTeams <= 0) {
            throw new IllegalArgumentException("Number of teams must be greater than zero.");
        }
        this.numberOfTeams = numberOfTeams;
    }

    // returns the event type
    @Override
    public String getEventType() {
        return "Sports";
    }

    // returns sports event details
    @Override
    protected String getSpecificInfo() {
        return "Sport Type: " + sportType
                + " | Number of Teams: " + numberOfTeams;
    }
}