import java.time.LocalDateTime;

/*
 * event type for social campus activities
 */
public class SocialEvent extends Event {
    private String theme;
    private String targetAudience;

    // creates a new social event
    public SocialEvent(String name, LocalDateTime startDateTime,
                       LocalDateTime endDateTime, Venue venue,
                       AcademicDepartment sponsor, String theme,
                       String targetAudience) {
        super(name, startDateTime, endDateTime, venue, sponsor);
        setTheme(theme);
        setTargetAudience(targetAudience);
    }

    // gets the event theme
    public String getTheme() {
        return theme;
    }

    // changes the theme after checking it
    public void setTheme(String theme) {
        if (theme == null || theme.trim().isEmpty()) {
            throw new IllegalArgumentException("Theme cannot be empty.");
        }
        this.theme = theme.trim();
    }

    // gets the target audience
    public String getTargetAudience() {
        return targetAudience;
    }

    // changes the target audience after checking it
    public void setTargetAudience(String targetAudience) {
        if (targetAudience == null || targetAudience.trim().isEmpty()) {
            throw new IllegalArgumentException("Target audience cannot be empty.");
        }
        this.targetAudience = targetAudience.trim();
    }

    // returns the event type
    @Override
    public String getEventType() {
        return "Social";
    }

    // returns social event details
    @Override
    protected String getSpecificInfo() {
        return "Theme: " + theme
                + " | Target Audience: " + targetAudience;
    }
}