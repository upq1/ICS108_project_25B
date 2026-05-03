import java.time.LocalDateTime;

/*
 * event type for seminars and academic talks
 */
public class AcademicEvent extends Event {
    private String topic;
    private String speakerName;

    // creates a new academic event
    public AcademicEvent(String name, LocalDateTime startDateTime,
                         LocalDateTime endDateTime, Venue venue,
                         AcademicDepartment sponsor, String topic,
                         String speakerName) {
        super(name, startDateTime, endDateTime, venue, sponsor);
        setTopic(topic);
        setSpeakerName(speakerName);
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

    // returns the event type
    @Override
    public String getEventType() {
        return "Academic";
    }

    // returns academic event details
    @Override
    protected String getSpecificInfo() {
        return "Topic: " + topic + " | Speaker: " + speakerName;
    }
}