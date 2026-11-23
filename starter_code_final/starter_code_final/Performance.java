import java.time.LocalDateTime;

public class Performance extends abstractEvent {

    private final String artist;

    public Performance(String id, String title, LocalDateTime startTime,
                       int durationMinutes, int expectedAudience,
                       String venue, String artist){

        this.artist = artist;
    }


    public String getArtist() { return artist; }

    @Override
    public String toString() {
        return startTime.toLocalTime() + " " + title + " (performance with " + artist + ", " + venue + ")";
    }
}
