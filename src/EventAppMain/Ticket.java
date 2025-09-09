package EventAppMain;
public class Ticket {
    protected int ticketId;
    protected int eventId;
    protected String type;
    protected double price;
    protected String state; // Available, Sold

    public Ticket(int ticketId, int eventId, String type, double price) {
        this.ticketId = ticketId;
        this.eventId = eventId;
        this.type = type;
        this.price = price;
        this.state = "Available";
    }

    public int getTicketId() { return ticketId; }
    public int getEventId() { return eventId; }
    public String getType() { return type; }
    public double getPrice() { return price; }
    public String getState() { return state; }

    public void sell() {
        if (state.equals("Available")) {
            state = "Sold";
        }
    }

    public double calculatePrice() {
        return price;
    }

    public String printBadge() {
        return "General Ticket Badge";
    }

    @Override
    public String toString() {
        return "Ticket ID: " + ticketId + ", Type: " + type + ", Price: " + price + ", State: " + state;
    }
}
