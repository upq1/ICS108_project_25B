import java.time.LocalDateTime;

/*
 * event type for religious programs or lectures
 */
public class ReligiousEvent extends Event {
    private String speakerName;
    private String topic;

    // creates a new religious event
    public ReligiousEvent(String name, LocalDateTime startDateTime,
                          LocalDateTime endDateTime, Venue venue,
                          AcademicDepartment sponsor, String speakerName,
                          String topic) {
        super(name, startDateTime, endDateTime, venue, sponsor);
        setSpeakerName(speakerName);
        setTopic(topic);
    }

    // gets the speaker name
    public String getSpeakerName() {
        return speakerName;
    }

    // changes the speaker name after checking it
    public void setSpeakerName(String speakerName) {
        if (speakerName == null || speakerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Speaker name cannot be empty.");
        }
        this.speakerName = speakerName.trim();
    }

    // gets the event topic
    public String getTopic() {
        return topic;
    }

    // changes the topic after checking it
    public void setTopic(String topic) {
        if (topic == null || topic.trim().isEmpty()) {
            throw new IllegalArgumentException("Topic cannot be empty.");
        }
        this.topic = topic.trim();
    }

    // returns the event type
    @Override
    public String getEventType() {
        return "Religious";
    }

    // returns religious event details
    @Override
    protected String getSpecificInfo() {
        return "Speaker: " + speakerName + " | Topic: " + topic;
    }
}