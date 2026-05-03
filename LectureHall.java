/*
 * venue type for lectures and academic talks
 */
public class LectureHall extends Venue {
    private String buildingName;
    private String roomNumber;
    private boolean hasSmartBoard;

    // creates a new lecture hall
    public LectureHall(String name, int capacity, String buildingName,
                       String roomNumber, boolean hasSmartBoard) {
        super(name, capacity);
        setBuildingName(buildingName);
        setRoomNumber(roomNumber);
        this.hasSmartBoard = hasSmartBoard;
    }

    // gets the building name
    public String getBuildingName() {
        return buildingName;
    }

    // changes the building name after checking it
    public void setBuildingName(String buildingName) {
        if (buildingName == null || buildingName.trim().isEmpty()) {
            throw new IllegalArgumentException("Building name cannot be empty.");
        }
        this.buildingName = buildingName.trim();
    }

    // gets the room number
    public String getRoomNumber() {
        return roomNumber;
    }

    // changes the room number after checking it
    public void setRoomNumber(String roomNumber) {
        if (roomNumber == null || roomNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Room number cannot be empty.");
        }
        this.roomNumber = roomNumber.trim();
    }

    // checks if the hall has a smart board
    public boolean hasSmartBoard() {
        return hasSmartBoard;
    }

    // changes the smart board option
    public void setHasSmartBoard(boolean hasSmartBoard) {
        this.hasSmartBoard = hasSmartBoard;
    }

    // returns the venue type
    @Override
    public String getVenueType() {
        return "Lecture Hall";
    }

    // returns lecture hall details
    @Override
    protected String getSpecificInfo() {
        return "Building: " + buildingName
                + " | Room: " + roomNumber
                + " | Smart Board: " + (hasSmartBoard ? "Yes" : "No");
    }
}