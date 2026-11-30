import java.time.LocalDate;

/** One event in the college calendar. */
public class Event {
    private final String name;
    private final LocalDate date;
    private final String venue;

    public Event(String name, LocalDate date, String venue) {
        this.name = name;
        this.date = date;
        this.venue = venue;
    }

    public String getName() { return name; }
    public LocalDate getDate() { return date; }
    public String getVenue() { return venue; }

    // JComboBox uses this method to display an Event object.
    @Override
    public String toString() { return name; }
}