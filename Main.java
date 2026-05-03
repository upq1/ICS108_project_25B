import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*
 * console user interface for the campus event system
 * handles menus and user input
 */
public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final EventManager manager = new EventManager();
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private static final String RESET = "\u001B[0m";
    private static final String BOLD = "\u001B[1m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BLUE = "\u001B[34m";
    private static final String PURPLE = "\u001B[35m";
    private static final String CYAN = "\u001B[36m";
    private static final String WHITE = "\u001B[37m";
    private static final String GRAY = "\u001B[90m";

    // starts the program and controls the main loop
    public static void main(String[] args) {
        printTitle("KFUPM campus event management system");

        boolean running = true;

        while (running) {
            printMainMenu();
            int choice = readIntInRange("Enter your choice: ", 0, 6);

            if (choice == 1) {
                peopleMenu();
            } else if (choice == 2) {
                departmentsMenu();
            } else if (choice == 3) {
                venuesMenu();
            } else if (choice == 4) {
                eventsMenu();
            } else if (choice == 5) {
                registerAttendee();
            } else if (choice == 6) {
                viewAllData();
            } else if (choice == 0) {
                running = false;
            } else {
                printError("Invalid choice.");
            }
        }

        printInfo("Thank you for using the system. Goodbye!");
    }

    // prints the main menu options
    private static void printMainMenu() {
        printMenuHeader("main menu");
        printMenuOption(1, "Manage People");
        printMenuOption(2, "Manage Departments");
        printMenuOption(3, "Manage Venues");
        printMenuOption(4, "Manage Events");
        printMenuOption(5, "Register Attendee");
        printMenuOption(6, "View All Data");
        printMenuOption(0, "Exit");
    }

    // controls the people submenu
    private static void peopleMenu() {
        boolean back = false;

        while (!back) {
            printMenuHeader("people menu");
            printMenuOption(1, "Add Person");
            printMenuOption(2, "View People");
            printMenuOption(0, "Back");

            int choice = readIntInRange("Enter your choice: ", 0, 2);

            if (choice == 1) {
                addPerson();
            } else if (choice == 2) {
                viewPeople();
            } else if (choice == 0) {
                back = true;
            } else {
                printError("Invalid choice.");
            }
        }
    }

    // gets person information and adds it
    private static void addPerson() {
        printSection("add person");

        try {
            String name = readNonEmptyString("Enter person name: ");
            String email = readNonEmptyString("Enter email: ");
            String phone = readNonEmptyString("Enter phone number: ");

            Person person = new Person(name, email, phone);
            manager.addPerson(person);

            printSuccess("Person added successfully.");
        } catch (IllegalArgumentException ex) {
            printError("Error: " + ex.getMessage());
        }
    }

    // prints all people
    private static void viewPeople() {
        List<Person> people = manager.getPeople();

        if (people.isEmpty()) {
            printError("No people have been added yet.");
            return;
        }

        printListHeader("people");
        for (Person person : people) {
            printItem(person.toString());
        }
    }

    // controls the departments submenu
    private static void departmentsMenu() {
        boolean back = false;

        while (!back) {
            printMenuHeader("departments menu");
            printMenuOption(1, "Add Department");
            printMenuOption(2, "View Departments");
            printMenuOption(0, "Back");

            int choice = readIntInRange("Enter your choice: ", 0, 2);

            if (choice == 1) {
                addDepartment();
            } else if (choice == 2) {
                viewDepartments();
            } else if (choice == 0) {
                back = true;
            } else {
                printError("Invalid choice.");
            }
        }
    }

    // gets department information and adds it
    private static void addDepartment() {
        printSection("add department");

        if (manager.getPeople().isEmpty()) {
            printError("You must add a responsible person before adding a department.");
            return;
        }

        try {
            String name = readNonEmptyString("Enter department name: ");
            Person responsiblePerson = selectPerson();

            if (responsiblePerson == null) {
                printError("Department creation cancelled.");
                return;
            }

            AcademicDepartment department =
                    new AcademicDepartment(name, responsiblePerson);

            manager.addDepartment(department);

            printSuccess("Department added successfully.");
        } catch (IllegalArgumentException ex) {
            printError("Error: " + ex.getMessage());
        }
    }

    // prints all departments
    private static void viewDepartments() {
        List<AcademicDepartment> departments = manager.getDepartments();

        if (departments.isEmpty()) {
            printError("No departments have been added yet.");
            return;
        }

        printListHeader("departments");
        for (AcademicDepartment department : departments) {
            printItem(department.toString());
        }
    }

    // controls the venues submenu
    private static void venuesMenu() {
        boolean back = false;

        while (!back) {
            printMenuHeader("venues menu");
            printMenuOption(1, "Add Sports Area");
            printMenuOption(2, "Add Lecture Hall");
            printMenuOption(3, "Add Conference Hall");
            printMenuOption(4, "Add Public Space");
            printMenuOption(5, "View Venues");
            printMenuOption(0, "Back");

            int choice = readIntInRange("Enter your choice: ", 0, 5);

            if (choice == 1) {
                addSportsArea();
            } else if (choice == 2) {
                addLectureHall();
            } else if (choice == 3) {
                addConferenceHall();
            } else if (choice == 4) {
                addPublicSpace();
            } else if (choice == 5) {
                viewVenues();
            } else if (choice == 0) {
                back = true;
            } else {
                printError("Invalid choice.");
            }
        }
    }

    // gets sports area information and adds it
    private static void addSportsArea() {
        printSection("add sports area");

        try {
            String name = readNonEmptyString("Enter sports area name: ");
            int capacity = readPositiveInt("Enter maximum capacity: ");
            String sportSupported = readNonEmptyString("Enter sport supported: ");
            boolean hasLighting = readYesNo("Does it have lighting? (yes/no): ");

            manager.addVenue(new SportsArea(name, capacity, sportSupported, hasLighting));

            printSuccess("Sports area added successfully.");
        } catch (IllegalArgumentException ex) {
            printError("Error: " + ex.getMessage());
        }
    }

    // gets lecture hall information and adds it
    private static void addLectureHall() {
        printSection("add lecture hall");

        try {
            String name = readNonEmptyString("Enter lecture hall name: ");
            int capacity = readPositiveInt("Enter maximum capacity: ");
            String buildingName = readNonEmptyString("Enter building name: ");
            String roomNumber = readNonEmptyString("Enter room number: ");
            boolean hasSmartBoard = readYesNo("Does it have a smart board? (yes/no): ");

            manager.addVenue(new LectureHall(name, capacity, buildingName,
                    roomNumber, hasSmartBoard));

            printSuccess("Lecture hall added successfully.");
        } catch (IllegalArgumentException ex) {
            printError("Error: " + ex.getMessage());
        }
    }

    // gets conference hall information and adds it
    private static void addConferenceHall() {
        printSection("add conference hall");

        try {
            String name = readNonEmptyString("Enter conference hall name: ");
            int capacity = readPositiveInt("Enter maximum capacity: ");
            boolean hasProjector = readYesNo("Does it have a projector? (yes/no): ");
            boolean hasSoundSystem = readYesNo("Does it have a sound system? (yes/no): ");

            manager.addVenue(new ConferenceHall(name, capacity,
                    hasProjector, hasSoundSystem));

            printSuccess("Conference hall added successfully.");
        } catch (IllegalArgumentException ex) {
            printError("Error: " + ex.getMessage());
        }
    }

    // gets public space information and adds it
    private static void addPublicSpace() {
        printSection("add public space");

        try {
            String name = readNonEmptyString("Enter public space name: ");
            int capacity = readPositiveInt("Enter maximum capacity: ");
            boolean outdoor = readYesNo("Is it outdoor? (yes/no): ");
            String locationDescription = readNonEmptyString("Enter location description: ");

            manager.addVenue(new PublicSpace(name, capacity, outdoor,
                    locationDescription));

            printSuccess("Public space added successfully.");
        } catch (IllegalArgumentException ex) {
            printError("Error: " + ex.getMessage());
        }
    }

    // prints all venues
    private static void viewVenues() {
        List<Venue> venues = manager.getVenues();

        if (venues.isEmpty()) {
            printError("No venues have been added yet.");
            return;
        }

        printListHeader("venues");
        for (Venue venue : venues) {
            printItem(venue.getDetails());
        }
    }

    // controls the events submenu
    private static void eventsMenu() {
        boolean back = false;

        while (!back) {
            printMenuHeader("events menu");
            printMenuOption(1, "Add Event");
            printMenuOption(2, "Search Event");
            printMenuOption(3, "Cancel Event");
            printMenuOption(4, "View Events");
            printMenuOption(0, "Back");

            int choice = readIntInRange("Enter your choice: ", 0, 4);

            if (choice == 1) {
                addEvent();
            } else if (choice == 2) {
                searchEvent();
            } else if (choice == 3) {
                cancelEvent();
            } else if (choice == 4) {
                viewEvents();
            } else if (choice == 0) {
                back = true;
            } else {
                printError("Invalid choice.");
            }
        }
    }

    // gets event information and adds it
    private static void addEvent() {
        printSection("add event");

        if (manager.getVenues().isEmpty()) {
            printError("You must add a venue before adding an event.");
            return;
        }

        if (manager.getDepartments().isEmpty()) {
            printError("You must add a department before adding an event.");
            return;
        }

        try {
            printListHeader("choose event type");
            printMenuOption(1, "Sports Event");
            printMenuOption(2, "Social Event");
            printMenuOption(3, "Religious Event");
            printMenuOption(4, "Academic Event");

            int type = readIntInRange("Enter event type: ", 1, 4);

            String name = readNonEmptyString("Enter event name: ");
            LocalDateTime start =
                    readDateTime("Enter start date/time (yyyy-MM-dd HH:mm): ");
            LocalDateTime end =
                    readDateTime("Enter end date/time (yyyy-MM-dd HH:mm): ");

            if (!start.isBefore(end)) {
                printError("Error: event start time must be before end time.");
                return;
            }

            Venue venue = selectVenue();

            if (venue == null) {
                printError("Event creation cancelled.");
                return;
            }

            AcademicDepartment department = selectDepartment();

            if (department == null) {
                printError("Event creation cancelled.");
                return;
            }

            Event event = createEventByType(type, name, start, end,
                    venue, department);

            Event conflict = manager.findConflictingEvent(event);

            if (conflict != null) {
                printError("Event was not added.");
                printError("Reason: venue conflict and time conflict.");
                printError("The selected venue is already booked during that time.");
                printInfo("Conflicting event: " + conflict);
                return;
            }

            manager.addEvent(event);

            printSuccess("Event added successfully.");
        } catch (IllegalArgumentException ex) {
            printError("Error: " + ex.getMessage());
        }
    }

    // creates the correct event subclass
    private static Event createEventByType(int type, String name,
                                           LocalDateTime start,
                                           LocalDateTime end,
                                           Venue venue,
                                           AcademicDepartment department) {
        if (type == 1) {
            String sportType = readNonEmptyString("Enter sport type: ");
            int teams = readPositiveInt("Enter number of teams: ");
            return new SportsEvent(name, start, end, venue,
                    department, sportType, teams);
        }

        if (type == 2) {
            String theme = readNonEmptyString("Enter social event theme: ");
            String audience = readNonEmptyString("Enter target audience: ");
            return new SocialEvent(name, start, end, venue,
                    department, theme, audience);
        }

        if (type == 3) {
            String religiousSpeaker = readNonEmptyString("Enter speaker name: ");
            String religiousTopic = readNonEmptyString("Enter religious topic: ");
            return new ReligiousEvent(name, start, end, venue,
                    department, religiousSpeaker, religiousTopic);
        }

        if (type == 4) {
            String academicTopic = readNonEmptyString("Enter academic topic: ");
            String academicSpeaker = readNonEmptyString("Enter speaker name: ");
            return new AcademicEvent(name, start, end, venue,
                    department, academicTopic, academicSpeaker);
        }

        throw new IllegalArgumentException("Invalid event type.");
    }

    // searches and prints matching events
    private static void searchEvent() {
        printSection("search event");
        String keyword =
                readNonEmptyString("Enter search keyword, event type, venue, or department: ");

        List<Event> results = manager.searchEvents(keyword);

        if (results.isEmpty()) {
            printError("No matching events found.");
            return;
        }

        printListHeader("search results");
        for (Event event : results) {
            printItem(event.getDetails());
        }
    }

    // lets the user cancel an active event
    private static void cancelEvent() {
        printSection("cancel event");
        Event event = selectEvent(true);

        if (event == null) {
            printError("Cancel operation stopped.");
            return;
        }

        boolean confirm =
                readYesNo("Are you sure you want to cancel this event? (yes/no): ");

        if (!confirm) {
            printError("Cancel operation stopped.");
            return;
        }

        if (manager.cancelEvent(event)) {
            printSuccess("Event cancelled successfully.");
        } else {
            printError("Event could not be cancelled.");
        }
    }

    // prints all events
    private static void viewEvents() {
        List<Event> events = manager.getEvents();

        if (events.isEmpty()) {
            printError("No events have been added yet.");
            return;
        }

        printListHeader("events");
        for (Event event : events) {
            printItem(event.getDetails());
        }
    }

    // registers one attendee for an active event
    private static void registerAttendee() {
        printSection("register attendee");
        Event event = selectEvent(true);

        if (event == null) {
            printError("Registration cancelled.");
            return;
        }

        if (event.isFull()) {
            printError("Registration rejected. This event is already full.");
            return;
        }

        if (manager.registerAttendee(event)) {
            printSuccess("Attendee registered successfully.");
            printInfo("Current attendees: "
                    + event.getRegisteredAttendees()
                    + "/" + event.getVenue().getCapacity());
        } else {
            printError("Registration rejected.");
        }
    }

    // prints all stored data
    private static void viewAllData() {
        printSection("all stored data");
        viewPeople();
        viewDepartments();
        viewVenues();
        viewEvents();
    }

    // lets the user choose a person
    private static Person selectPerson() {
        List<Person> people = manager.getPeople();

        if (people.isEmpty()) {
            printError("No people available.");
            return null;
        }

        printListHeader("select a person");

        for (int i = 0; i < people.size(); i++) {
            printMenuOption(i + 1, people.get(i).toString());
        }

        printMenuOption(0, "Cancel");

        int choice = readIntInRange("Enter choice: ", 0, people.size());

        if (choice == 0) {
            return null;
        }

        return people.get(choice - 1);
    }

    // lets the user choose a department
    private static AcademicDepartment selectDepartment() {
        List<AcademicDepartment> departments = manager.getDepartments();

        if (departments.isEmpty()) {
            printError("No departments available.");
            return null;
        }

        printListHeader("select a department");

        for (int i = 0; i < departments.size(); i++) {
            printMenuOption(i + 1, departments.get(i).toString());
        }

        printMenuOption(0, "Cancel");

        int choice = readIntInRange("Enter choice: ", 0, departments.size());

        if (choice == 0) {
            return null;
        }

        return departments.get(choice - 1);
    }

    // lets the user choose a venue
    private static Venue selectVenue() {
        List<Venue> venues = manager.getVenues();

        if (venues.isEmpty()) {
            printError("No venues available.");
            return null;
        }

        printListHeader("select a venue");

        for (int i = 0; i < venues.size(); i++) {
            printMenuOption(i + 1, venues.get(i).getDetails());
        }

        printMenuOption(0, "Cancel");

        int choice = readIntInRange("Enter choice: ", 0, venues.size());

        if (choice == 0) {
            return null;
        }

        return venues.get(choice - 1);
    }

    // lets the user choose an event
    private static Event selectEvent(boolean activeOnly) {
        ArrayList<Event> options = new ArrayList<>();

        for (Event event : manager.getEvents()) {
            if (!activeOnly || !event.isCancelled()) {
                options.add(event);
            }
        }

        if (options.isEmpty()) {
            if (activeOnly) {
                printError("No active events available.");
            } else {
                printError("No events available.");
            }
            return null;
        }

        printListHeader("select an event");

        for (int i = 0; i < options.size(); i++) {
            printMenuOption(i + 1, options.get(i).toString());
        }

        printMenuOption(0, "Cancel");

        int choice = readIntInRange("Enter choice: ", 0, options.size());

        if (choice == 0) {
            return null;
        }

        return options.get(choice - 1);
    }

    // reads text that cannot be empty
    private static String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(BLUE + prompt + RESET);
            String value = input.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            printError("Input cannot be empty. Please try again.");
        }
    }

    // reads an integer from the user
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(BLUE + prompt + RESET);
            String value = input.nextLine().trim();

            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException ex) {
                printError("Please enter a valid integer.");
            }
        }
    }

    // reads an integer inside a range
    private static int readIntInRange(String prompt, int min, int max) {
        while (true) {
            int value = readInt(prompt);

            if (value >= min && value <= max) {
                return value;
            }

            printError("Please enter a number from "
                    + min + " to " + max + ".");
        }
    }

    // reads a positive integer
    private static int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);

            if (value > 0) {
                return value;
            }

            printError("Please enter a number greater than zero.");
        }
    }

    // reads date and time in the required format
    private static LocalDateTime readDateTime(String prompt) {
        while (true) {
            String value = readNonEmptyString(prompt);

            try {
                return LocalDateTime.parse(value, FORMATTER);
            } catch (DateTimeParseException ex) {
                printError("Invalid date/time format. Example: 2025-05-04 13:30");
            }
        }
    }

    // reads yes or no from the user
    private static boolean readYesNo(String prompt) {
        while (true) {
            String value = readNonEmptyString(prompt).toLowerCase();

            if (value.equals("yes") || value.equals("y")) {
                return true;
            }

            if (value.equals("no") || value.equals("n")) {
                return false;
            }

            printError("Please answer yes or no.");
        }
    }

    // prints the program title
    private static void printTitle(String title) {
        String line = repeat("=", 52);
        System.out.println(CYAN + BOLD + line + RESET);
        System.out.println(CYAN + BOLD + center(title.toUpperCase(), 52) + RESET);
        System.out.println(CYAN + BOLD + line + RESET);
    }

    // prints a menu header
    private static void printMenuHeader(String title) {
        System.out.println();
        System.out.println(CYAN + BOLD + repeat("=", 52) + RESET);
        System.out.println(CYAN + BOLD + center(title.toUpperCase(), 52) + RESET);
        System.out.println(CYAN + BOLD + repeat("=", 52) + RESET);
    }

    // prints a smaller section title
    private static void printSection(String title) {
        System.out.println();
        System.out.println(PURPLE + BOLD + "--- " + title.toUpperCase() + " ---" + RESET);
    }

    // prints a list header
    private static void printListHeader(String title) {
        System.out.println();
        System.out.println(YELLOW + BOLD + "[ " + title.toUpperCase() + " ]" + RESET);
    }

    // prints one menu option
    private static void printMenuOption(int number, String text) {
        System.out.println(YELLOW + "  " + number + RESET + GRAY + "  |  " + RESET + WHITE + text + RESET);
    }

    // prints one list item
    private static void printItem(String text) {
        System.out.println(WHITE + "  - " + text + RESET);
    }

    // prints success messages in green
    private static void printSuccess(String message) {
        System.out.println(GREEN + BOLD + "[success] " + RESET + GREEN + message + RESET);
    }

    // prints error messages in red
    private static void printError(String message) {
        System.out.println(RED + BOLD + "[error] " + RESET + RED + message + RESET);
    }

    // prints information messages in cyan
    private static void printInfo(String message) {
        System.out.println(CYAN + BOLD + "[info] " + RESET + CYAN + message + RESET);
    }

    // repeats text a number of times
    private static String repeat(String text, int times) {
        String result = "";

        for (int i = 0; i < times; i++) {
            result += text;
        }

        return result;
    }

    // centers text inside a fixed width
    private static String center(String text, int width) {
        if (text.length() >= width) {
            return text;
        }

        int leftPadding = (width - text.length()) / 2;
        int rightPadding = width - text.length() - leftPadding;

        return repeat(" ", leftPadding) + text + repeat(" ", rightPadding);
    }
}
