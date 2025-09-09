package EventAppMain;
public class VIPTicket extends Ticket {
    public VIPTicket(int ticketId, int eventId, double price) {
        super(ticketId, eventId, "VIP", price);
    }

    @Override
    public double calculatePrice() {
        return price * 1.2; // VIP surcharge
    }

    @Override
    public String printBadge() {
        return "VIP Ticket Badge with Lounge Access";
    }
}
