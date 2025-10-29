import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;


public class ConcertManager {
    private List<Concert> concerts = new ArrayList<>();
    private List<Ticket> tickets = new ArrayList<>();
    private User currentUser;
    private Scanner scanner = new Scanner(System.in);

    public void addSampleData() {
        Artist artist1 = new Artist("Billie Eilish", "Alternative Pop", "7:00 PM");
        Venue venue1 = new Venue("PNC Pavilion", 12000, "Charlotte");
        Concert concert1 = new Concert("HMHAS Tour", "2025-09-16", venue1, artist1, 100);
        concerts.add(concert1);

        Artist artist2 = new Artist("Keshi", "R&B", "8:00 PM");
        Venue venue2 = new Venue("Kia Forum", 8000, "Inglewood");
        Concert concert2 = new Concert("REQUIEM TOUR", "2025-10-26", venue2, artist2, 500);
        concerts.add(concert2);

        Artist artist3 = new Artist("Tate McRae", "Pop", "7:30 PM");
        Venue venue3 = new Venue("Spectrum Center", 8000, "Charlotte");
        Concert concert3 = new Concert("Miss Possessive Tour", "2025-10-24", venue3, artist3, 200);
        concerts.add(concert3);

        Artist artist4 = new Artist("Stray Kids", "K-Pop", "9:00 PM");
        Venue venue4 = new Venue("Inspire Arena", 10000, "South Korea");
        Concert concert4 = new Concert("dominATE Tour", "2025-09-20", venue4, artist4, 20);
        concerts.add(concert4);
    }

    public void run() {
        login();
        addSampleData();
        boolean running = true;

        while (running) {
            System.out.println("\n--- Concert Management ---");
            System.out.println("1. View Concerts");
            System.out.println("2. Reserve Ticket");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. View All Tickets");
            if (isOrganizer()) {
                System.out.println("5. Assign Artist");
                System.out.println("6. Add New Event");
            }
            System.out.println("0. Exit");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    viewConcerts();
                    break;
                case "2":
                    reserveTicket();
                    break;
                case "3":
                    cancelTicket();
                    break;
                case "4":
                    viewAllTickets();
                    break;
                    case "5":
                    if (isOrganizer()) {
                        assignArtist();
                    } else {
                        System.out.println("Access denied. Only organizers can assign artists.");
                    }
                    break;
                    case "6":
                    if (isOrganizer()) {
                        addNewEvent();
                    } else {
                        System.out.println("Access denied. Only organizers can add events.");
                    }
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }

    private boolean isOrganizer() {
        return currentUser != null && currentUser.getRole().equalsIgnoreCase("organizer");
    }
    

    private void login() {
        System.out.println("Welcome to the Concert Management System!");
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
    
        String role;
        while (true) {
            System.out.print("Enter role (organizer or attendee): ");
            role = scanner.nextLine().toLowerCase(); // normalize input
            if (role.equals("organizer") || role.equals("attendee")) {
                break;
            } else {
                System.out.println("Invalid role. Please enter 'organizer' or 'attendee'.");
            }
        }
    
        System.out.print("Enter contact info (email or phone): ");
        String contact = scanner.nextLine();
    
        currentUser = new User(username, role, contact);
        System.out.println("Logged in as: " + currentUser);
    }
    
    private void viewConcerts() {
        for (int i = 0; i < concerts.size(); i++) {
            System.out.println("[" + i + "] " + concerts.get(i));
        }
    }

    private void reserveTicket() {
        try {
            System.out.println("Enter concert index to reserve a ticket:");
            int index = Integer.parseInt(scanner.nextLine());
    
            if (index >= 0 && index < concerts.size()) {
                Concert selectedConcert = concerts.get(index);
    
                if (selectedConcert.reserveTicket()) {
                    Ticket newTicket = new Ticket(selectedConcert);
                    tickets.add(newTicket);
                    System.out.println("Ticket reserved: " + newTicket);
                } else {
                    System.out.println("No tickets available for this concert.");
                }
            } else {
                System.out.println("Invalid concert index.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
    }
    

    private void cancelTicket() {
        try {
            System.out.println("Enter Ticket ID to cancel:");
            int ticketId = Integer.parseInt(scanner.nextLine());
    
            Ticket found = null;
            for (Ticket t : tickets) {
                if (t.getTicketId() == ticketId) {
                    found = t;
                    break;
                }
            }
    
            if (found != null) {
                found.cancel();
                System.out.println("Ticket canceled: " + found);
            } else {
                System.out.println("Ticket not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid ticket ID number.");
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

    private void viewAllTickets() {
        boolean anyReserved = false;
        for (Ticket t : tickets) {
            if (!t.getStatus().equalsIgnoreCase("Cancelled")) {
                System.out.println(t);
                anyReserved = true;
            }
        }
        if (!anyReserved) {
            System.out.println("No active (non-cancelled) tickets found.");
        }
    }

    private void addNewEvent() {
        try {
            System.out.print("Enter concert name: ");
            String concertName = scanner.nextLine();
            String date;
            while (true) {
                System.out.print("Enter concert date (YYYY-MM-DD): ");
                date = scanner.nextLine();
                try {
                    LocalDate.parse(date, DateTimeFormatter.ISO_LOCAL_DATE);
                    break;
                } catch (DateTimeParseException e) {
                    System.out.println("Invalid date format. Please use YYYY-MM-DD.");
                }
            }
    
            System.out.print("Enter venue name: ");
            String venueName = scanner.nextLine();
    
            int capacity = -1;
            while (true) {
                System.out.print("Enter venue capacity: ");
                String input = scanner.nextLine();
                try {
                    capacity = Integer.parseInt(input);
                    if (capacity <= 0) {
                        System.out.println("Capacity must be a positive number.");
                    } else {
                        break; // valid input
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a numeric value.");
                }
            }
            System.out.print("Enter venue location: ");
            String location = scanner.nextLine();
    
            System.out.print("Enter artist name: ");
            String artistName = scanner.nextLine();
    
            System.out.print("Enter artist genre: ");
            String genre = scanner.nextLine();
            String performanceTime;
            Pattern timePattern = Pattern.compile("^(1[0-2]|0?[1-9]):[0-5][0-9]\\s?(AM|PM)$", Pattern.CASE_INSENSITIVE);
            while (true) {
                System.out.print("Enter performance time (e.g., 7:00 PM): ");
                performanceTime = scanner.nextLine().trim();
                if (timePattern.matcher(performanceTime).matches()) {
                    break;
                } else {
                    System.out.println("Invalid time format. Please use format like 7:00 PM.");
                }
            }
    
            int ticketsAvailable = -1;
while (true) {
    System.out.print("Enter number of tickets available: ");
    String input = scanner.nextLine();
    try {
        ticketsAvailable = Integer.parseInt(input);
        if (ticketsAvailable < 0) {
            System.out.println("Number of tickets must be zero or a positive number.");
        } else {
            break; // valid input
        }
    } catch (NumberFormatException e) {
        System.out.println("Invalid input. Please enter a numeric value.");
    }
}
    
            Venue newVenue = new Venue(venueName, capacity, location);
            Artist newArtist = new Artist(artistName, genre, performanceTime);
            Concert newConcert = new Concert(concertName, date, newVenue, newArtist, ticketsAvailable);
    
            concerts.add(newConcert);
            System.out.println("New concert event added successfully!");
    
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number where required.");
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

    private void assignArtist() {
        try {
            viewConcerts();
            System.out.println("Enter concert index to assign new artist:");
            int index = Integer.parseInt(scanner.nextLine());
    
            if (index >= 0 && index < concerts.size()) {
                Concert concert = concerts.get(index);
    
                System.out.print("Enter artist name: ");
                String name = scanner.nextLine();
    
                System.out.print("Enter genre: ");
                String genre = scanner.nextLine();
    
                System.out.print("Enter performance time: ");
                String time = scanner.nextLine();
    
                Artist newArtist = new Artist(name, genre, time);
                concert.setArtist(newArtist);
    
                System.out.println("Artist assigned.");
            } else {
                System.out.println("Invalid concert index.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}

