import java.util.Objects;

/*
 * parent class for all campus venues
 * common venue data is stored here
 */
public abstract class Venue {
    private static int nextId = 1;

    private int id;
    private String name;
    private int capacity;

    // creates a new venue
    public Venue(String name, int capacity) {
        this.id = nextId++;
        setName(name);
        setCapacity(capacity);
    }

    // gets the venue id
    public int getId() {
        return id;
    }

    // gets the venue name
    public String getName() {
        return name;
    }

    // changes the venue name after checking it
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Venue name cannot be empty.");
        }
        this.name = name.trim();
    }

    // gets the venue capacity
    public int getCapacity() {
        return capacity;
    }

    // changes the capacity after checking it
    public void setCapacity(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Venue capacity must be greater than zero.");
        }
        this.capacity = capacity;
    }

    // returns the venue type name
    public abstract String getVenueType();

    // returns extra venue information
    protected abstract String getSpecificInfo();

    // returns the full venue details
    public String getDetails() {
        return toString() + " | " + getSpecificInfo();
    }

    // formats the venue for printing
    @Override
    public String toString() {
        return "#" + id + " [" + getVenueType() + "] " + name + " | Capacity: " + capacity;
    }

    // compares venues using their ids
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Venue)) {
            return false;
        }

        Venue other = (Venue) obj;
        return id == other.id;
    }

    // creates a hash code using the venue id
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}