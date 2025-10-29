public class Concert {
    private String eventName;
    private String date;
    private Venue venue;
    private Artist artist;
    private int availableTickets;

    public Concert(String eventName, String date, Venue venue, Artist artist, int availableTickets) {
        this.eventName = eventName;
        this.date = date;
        this.venue = venue;
        this.artist = artist;
        this.availableTickets = availableTickets;
    }

    public String getName() {
        return eventName;
    }

    public String getEventName() {
        return eventName;
    }
    

    public void setName(String eventName) {
        this.eventName = eventName;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public Venue getVenue() {
        return venue;
    }

    public void setVenue(Venue venue) {
        this.venue = venue;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public int getAvailableTickets() {
        return availableTickets;
    }

    public void setAvailableTickets(int availableTickets) {
        this.availableTickets = availableTickets;
    }

    public boolean reserveTicket() {
        if (availableTickets > 0) {
            availableTickets--;
            return true;
        }
        return false;
    }

    public void cancelTicket() {
        availableTickets++;
    }

    @Override
    public String toString() {
        return eventName + " on " + date + "\n" + venue + "\n" + artist + "\nTickets left: " + availableTickets;
    }
}
