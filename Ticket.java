public class Ticket {
    private static int idCounter = 1;
    private int ticketId;
    private Concert concert;
    private String status;

    public Ticket(Concert concert) {
        this.ticketId = idCounter++;
        this.concert = concert;
        this.status = "Reserved";
    }

    public int getTicketId() {
        return ticketId;
    }

    public Concert getConcert() {
        return concert;
    }

    public String getStatus() {
        return status;
    }

    public void cancel() {
        status = "Cancelled";
        concert.cancelTicket();
    }

    @Override
    public String toString() {
        return "Ticket ID: " + ticketId + " | " + concert.getEventName() + " | Status: " + status;
    }
}
