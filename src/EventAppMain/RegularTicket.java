package EventAppMain;
public class RegularTicket extends Ticket {
    public RegularTicket(int ticketId, int eventId, double price) {
        super(ticketId, eventId, "Regular", price);
    }

    @Override
    public double calculatePrice() {
        return price; // no change
    }

    @Override
    public String printBadge() {
        return "Regular Ticket Badge";
    }
}

