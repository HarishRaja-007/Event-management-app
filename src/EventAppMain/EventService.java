package EventAppMain;
import java.util.*;

public class EventService {
    private List<Event> events;
    private List<Ticket> tickets;

    public EventService() {
        events = new ArrayList<>();
        tickets = new ArrayList<>();
    }

    public Event createEvent(int id, String name, Date date, String venue, int capacity) {
        Event event = new Event(id, name, date, venue, capacity);
        events.add(event);
        return event;
    }

    public Ticket sellTicket(Ticket ticket, Attendee attendee, Event event) {
        if (ticket.getState().equals("Available") && event.getTotalAttendees() < event.getCapacity()) {
            ticket.sell();
            tickets.add(ticket);
            event.addAttendee(attendee);
            return ticket;
        }
        System.out.println("Ticket not available for sale.");
        return null;
    }

    // RSVP Overloading
    public void rsvp(int attendeeId) {
        System.out.println("RSVP confirmed for Attendee ID: " + attendeeId);
    }

    public void rsvp(String name, String email) {
        System.out.println("RSVP confirmed for: " + name + " (" + email + ")");
    }

    public void checkIn(Attendee attendee) {
        attendee.checkIn();
        System.out.println("Checked in: " + attendee.getName());
    }

    public void generateReport(Event event) {
        double revenue = 0;
        for (Ticket t : tickets) {
            if (t.getEventId() == event.getEventId() && t.getState().equals("Sold")) {
                revenue += t.calculatePrice();
            }
        }
        System.out.println("Revenue for Event '" + event.getName() + "': " + revenue);
        event.printAttendeeList();
    }
}
