package EventAppMain;
import java.util.*;

public class EventAppMain {
    public static void main(String[] args) {
        EventService service = new EventService();

        // Create Event
        Event concert = service.createEvent(1, "Music Concert", new Date(), "City Hall", 3);

        // Create Tickets
        Ticket t1 = new RegularTicket(101, concert.getEventId(), 1000);
        Ticket t2 = new VIPTicket(102, concert.getEventId(), 2000);
        Ticket t3 = new RegularTicket(103, concert.getEventId(), 1000);

        // Create Attendees
        Attendee a1 = new Attendee(1, "Alice", "alice@example.com", "Regular");
        Attendee a2 = new Attendee(2, "Bob", "bob@example.com", "VIP");
        Attendee a3 = new Attendee(3, "Charlie", "charlie@example.com", "Regular");

        // Sell Tickets
        service.sellTicket(t1, a1, concert);
        service.sellTicket(t2, a2, concert);
        service.sellTicket(t3, a3, concert);

        // RSVP (Overloading)
        service.rsvp(1);
        service.rsvp("Bob", "bob@example.com");

        // Check-in
        service.checkIn(a1);
        service.checkIn(a2);

        // Report
        service.generateReport(concert);
    }
}
