import java.util.ArrayList;
import java.util.List;

/*
 * stores the system data and main operations
 * the menu uses this class to manage the lists
 */
public class EventManager {
    private ArrayList<Person> people;
    private ArrayList<AcademicDepartment> departments;
    private ArrayList<Venue> venues;
    private ArrayList<Event> events;

    // creates an empty event manager
    public EventManager() {
        people = new ArrayList<>();
        departments = new ArrayList<>();
        venues = new ArrayList<>();
        events = new ArrayList<>();
    }

    // adds a person to the system
    public void addPerson(Person person) {
        if (person == null) {
            throw new IllegalArgumentException("Person cannot be null.");
        }
        people.add(person);
    }

    // adds a department to the system
    public void addDepartment(AcademicDepartment department) {
        if (department == null) {
            throw new IllegalArgumentException("Department cannot be null.");
        }
        departments.add(department);
    }

    // adds a venue to the system
    public void addVenue(Venue venue) {
        if (venue == null) {
            throw new IllegalArgumentException("Venue cannot be null.");
        }
        venues.add(venue);
    }

    // adds an event only when there is no conflict
    public boolean addEvent(Event event) {
        if (event == null) {
            return false;
        }

        if (findConflictingEvent(event) != null) {
            return false;
        }

        events.add(event);
        return true;
    }

    // finds the event that conflicts with a new event
    public Event findConflictingEvent(Event newEvent) {
        for (Event existingEvent : events) {
            if (newEvent.conflictsWith(existingEvent)) {
                return existingEvent;
            }
        }

        return null;
    }

    // cancels an active event
    public boolean cancelEvent(Event event) {
        if (event == null || event.isCancelled()) {
            return false;
        }

        event.cancel();
        return true;
    }

    // registers one attendee for an event
    public boolean registerAttendee(Event event) {
        if (event == null) {
            return false;
        }

        return event.registerAttendee();
    }

    // searches events using name type venue department or status
    public List<Event> searchEvents(String keyword) {
        ArrayList<Event> results = new ArrayList<>();

        if (keyword == null) {
            keyword = "";
        }

        String key = keyword.toLowerCase();

        for (Event event : events) {
            String searchableText = (event.getName() + " "
                    + event.getEventType() + " "
                    + event.getVenue().getName() + " "
                    + event.getSponsor().getName() + " "
                    + event.getStatus()).toLowerCase();

            if (searchableText.contains(key)) {
                results.add(event);
            }
        }

        return results;
    }

    // gets all people
    public List<Person> getPeople() {
        return people;
    }

    // gets all departments
    public List<AcademicDepartment> getDepartments() {
        return departments;
    }

    // gets all venues
    public List<Venue> getVenues() {
        return venues;
    }

    // gets all events
    public List<Event> getEvents() {
        return events;
    }
}