/*
 * stores basic information about a person
 * used as the responsible person for a department
 */
public class Person {
    private static int nextId = 1;

    private int id;
    private String name;
    private String email;
    private String phoneNumber;

    // creates a new person
    public Person(String name, String email, String phoneNumber) {
        this.id = nextId++;
        setName(name);
        setEmail(email);
        setPhoneNumber(phoneNumber);
    }

    // gets the person id
    public int getId() {
        return id;
    }

    // gets the person name
    public String getName() {
        return name;
    }

    // changes the person name after checking it
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    // gets the email
    public String getEmail() {
        return email;
    }

    // changes the email after checking it
    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty.");
        }
        this.email = email.trim();
    }

    // gets the phone number
    public String getPhoneNumber() {
        return phoneNumber;
    }

    // changes the phone number after checking it
    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be empty.");
        }
        this.phoneNumber = phoneNumber.trim();
    }

    // formats the person for printing
    @Override
    public String toString() {
        return "#" + id + " " + name + " | Email: " + email + " | Phone: " + phoneNumber;
    }
}