package EventAppMain;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Event {
    private int eventId;
    private String name;
    private Date date;
    private String venue;
    private int capacity;
    private List<Attendee> attendees;

    public Event(int eventId, String name, Date date, String venue, int capacity) {
        this.eventId = eventId;
        this.name = name;
        this.date = date;
        this.venue = venue;
        this.capacity = capacity;
        this.attendees = new ArrayList<>();
    }

    // Getters and setters
    public int getEventId() { return eventId; }
    public String getName() { return name; }
    public Date getDate() { return date; }
    public String getVenue() { return venue; }
    public int getCapacity() { return capacity; }
    public List<Attendee> getAttendees() { return attendees; }

    public void addAttendee(Attendee attendee) {
        if (attendees.size() < capacity) {
            attendees.add(attendee);
        } else {
            System.out.println("Event capacity full! Cannot add attendee: " + attendee.getName());
        }
    }

    public void printAttendeeList() {
        System.out.println("Attendee List for Event: " + name);
        for (Attendee a : attendees) {
            System.out.println(a);
        }
    }

    public int getTotalAttendees() {
        return attendees.size();
    }
}
