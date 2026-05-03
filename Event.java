import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/*
 * parent class for all event types
 * stores the common event rules and data
 */
public abstract class Event {
    private static int nextId = 1;
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private int id;
    private String name;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;
    private Venue venue;
    private AcademicDepartment sponsor;
    private int registeredAttendees;
    private boolean cancelled;

    // creates a new event
    public Event(String name, LocalDateTime startDateTime, LocalDateTime endDateTime,
                 Venue venue, AcademicDepartment sponsor) {
        this.id = nextId++;
        setName(name);
        setStartAndEndDateTime(startDateTime, endDateTime);
        setVenue(venue);
        setSponsor(sponsor);
        this.registeredAttendees = 0;
        this.cancelled = false;
    }

    // gets the event id
    public int getId() {
        return id;
    }

    // gets the event name
    public String getName() {
        return name;
    }

    // changes the event name after checking it
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Event name cannot be empty.");
        }
        this.name = name.trim();
    }

    // gets the start date and time
    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }

    // gets the end date and time
    public LocalDateTime getEndDateTime() {
        return endDateTime;
    }

    // changes the start and end date after checking them
    public void setStartAndEndDateTime(LocalDateTime startDateTime,
                                       LocalDateTime endDateTime) {
        if (startDateTime == null || endDateTime == null) {
            throw new IllegalArgumentException("Start and end date/time are required.");
        }

        if (!startDateTime.isBefore(endDateTime)) {
            throw new IllegalArgumentException("Event start time must be before end time.");
        }

        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
    }

    // gets the event venue
    public Venue getVenue() {
        return venue;
    }

    // changes the venue after checking it
    public void setVenue(Venue venue) {
        if (venue == null) {
            throw new IllegalArgumentException("Event must have exactly one venue.");
        }
        this.venue = venue;
    }

    // gets the sponsoring department
    public AcademicDepartment getSponsor() {
        return sponsor;
    }

    // changes the sponsoring department after checking it
    public void setSponsor(AcademicDepartment sponsor) {
        if (sponsor == null) {
            throw new IllegalArgumentException("Event must have a sponsoring department.");
        }
        this.sponsor = sponsor;
    }

    // gets the number of registered attendees
    public int getRegisteredAttendees() {
        return registeredAttendees;
    }

    // gets the number of available seats
    public int getAvailableSeats() {
        return venue.getCapacity() - registeredAttendees;
    }

    // checks if the event reached capacity
    public boolean isFull() {
        return registeredAttendees >= venue.getCapacity();
    }

    // checks if the event is cancelled
    public boolean isCancelled() {
        return cancelled;
    }

    // gets the event status
    public String getStatus() {
        return cancelled ? "Cancelled" : "Active";
    }

    // marks the event as cancelled
    public void cancel() {
        this.cancelled = true;
    }

    // registers one attendee if possible
    public boolean registerAttendee() {
        if (cancelled || isFull()) {
            return false;
        }

        registeredAttendees++;
        return true;
    }

    // checks if this event time overlaps another event
    public boolean timeOverlaps(Event other) {
        if (other == null) {
            return false;
        }

        return startDateTime.isBefore(other.endDateTime)
                && endDateTime.isAfter(other.startDateTime);
    }

    // checks if this event conflicts with another event
    public boolean conflictsWith(Event other) {
        if (other == null) {
            return false;
        }

        if (this.cancelled || other.cancelled) {
            return false;
        }

        return this.venue.equals(other.venue) && timeOverlaps(other);
    }

    // returns the event type name
    public abstract String getEventType();

    // returns extra event information
    protected abstract String getSpecificInfo();

    // returns full event details
    public String getDetails() {
        return toString()
                + "\n   Sponsor: " + sponsor.getName()
                + " | Responsible Person: " + sponsor.getResponsiblePerson().getName()
                + "\n   Extra Info: " + getSpecificInfo();
    }

    // formats the event for printing
    @Override
    public String toString() {
        return "#" + id + " [" + getEventType() + "] " + name
                + " | " + startDateTime.format(FORMATTER)
                + " to " + endDateTime.format(FORMATTER)
                + " | Venue: " + venue.getName()
                + " | Attendees: " + registeredAttendees + "/" + venue.getCapacity()
                + " | Status: " + getStatus();
    }
}