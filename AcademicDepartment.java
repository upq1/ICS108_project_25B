/*
 * represents an academic department that sponsors events
 * each department has one responsible person
 */
public class AcademicDepartment {
    private static int nextId = 1;

    private int id;
    private String name;
    private Person responsiblePerson;

    // creates a new academic department
    public AcademicDepartment(String name, Person responsiblePerson) {
        this.id = nextId++;
        setName(name);
        setResponsiblePerson(responsiblePerson);
    }

    // gets the department id
    public int getId() {
        return id;
    }

    // gets the department name
    public String getName() {
        return name;
    }

    // changes the department name after checking it
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Department name cannot be empty.");
        }
        this.name = name.trim();
    }

    // gets the responsible person
    public Person getResponsiblePerson() {
        return responsiblePerson;
    }

    // changes the responsible person after checking it
    public void setResponsiblePerson(Person responsiblePerson) {
        if (responsiblePerson == null) {
            throw new IllegalArgumentException("Department must have a responsible person.");
        }
        this.responsiblePerson = responsiblePerson;
    }

    // formats the department for printing
    @Override
    public String toString() {
        return "#" + id + " " + name + " | Responsible: " + responsiblePerson.getName();
    }
}