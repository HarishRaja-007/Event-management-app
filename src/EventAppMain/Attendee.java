package EventAppMain;
public class Attendee {
    private int attendeeId;
    private String name;
    private String email;
    private String ticketType;
    private boolean checkInStatus;

    public Attendee(int attendeeId, String name, String email, String ticketType) {
        this.attendeeId = attendeeId;
        this.name = name;
        this.email = email;
        this.ticketType = ticketType;
        this.checkInStatus = false;
    }

    // Getters and setters
    public int getAttendeeId() { return attendeeId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getTicketType() { return ticketType; }
    public boolean isCheckInStatus() { return checkInStatus; }

    public void checkIn() {
        this.checkInStatus = true;
    }

    @Override
    public String toString() {
        return "Attendee ID: " + attendeeId + ", Name: " + name + ", Email: " + email +
               ", TicketType: " + ticketType + ", CheckedIn: " + checkInStatus;
    }
}

