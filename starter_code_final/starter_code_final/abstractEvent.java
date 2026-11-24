import java.time.LocalDateTime;

// abstract class which will act as the parent of the other events
public abstract class abstractEvent implements FestivalEvent
{
    //initializing variables which will be used by both classes
    private final String id;
    private final String title;
    private final LocalDateTime startTime;
    private final int durationMinutes;
    private final int expectedAudience;
    private final String venue;

    public abstractEvent(String id, String title, LocalDateTime startTime,
                         int durationMinutes, int expectedAudience,
                         String venue)
    {
        this.id = id;
        this.title = title;
        this.startTime = startTime;
        this.durationMinutes = durationMinutes;
        this.expectedAudience = expectedAudience;
        this.venue = venue;
    }

    //methods will now come from abstract event instead of the subclasses
    @Override public String getId() { return id; }
    @Override public String getTitle() { return title; }
    @Override public LocalDateTime getStartTime() { return startTime; }
    @Override public int getDurationMinutes() { return durationMinutes; }
    @Override public int getExpectedAudience() { return expectedAudience; }
    @Override public String getVenue() { return venue; }
}
