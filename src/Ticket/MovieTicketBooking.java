
package Ticket;

import java.util.Set;
import java.util.LinkedHashSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MovieTicketBooking {

    static Scanner sc = new Scanner(System.in);

    // Set to store movies
    static Set<Movies> movies = new LinkedHashSet<>();

    // ArrayList to store bookings
    static ArrayList<Booking> bookings = new ArrayList<>();

    // HashMap to store available seats
    static HashMap<Integer, Integer> availableSeats = new HashMap<>();

    static int nextMovieId = 4;
    static int nextBookingId = 1001;
    static int nextCustomerId = 501;

    public static void main(String[] args) {

        // Add default movies
        movies.add(new Movies(1, "Pushpa 2", 200, 50));
        movies.add(new Movies(2, "Stree 2", 150, 40));
        movies.add(new Movies(3, "Jawan", 180, 30));

        // Initialize available seats
        for (Movies m : movies) {
            availableSeats.put(m.getMovieId(), m.getTotalSeats());
        }

        while (true) {

            System.out.println("\n===== MOVIE TICKET BOOKING SYSTEM =====");
            System.out.println("1. Display Movies");
            System.out.println("2. Add Movie");
            System.out.println("3. Check Available Seats");
            System.out.println("4. Book Tickets");
            System.out.println("5. View All Bookings");
            System.out.println("6. Search Booking");
            System.out.println("7. Cancel Booking");
            System.out.println("8. Exit");

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    displayMovies();
                    break;

                case 2:
                    addMovie();
                    break;

                case 3:
                    checkAvailableSeats();
                    break;

                case 4:
                    if (bookTickets()) {
                        System.out.println("\nThank you for booking!");
                        sc.close();
                        return;
                    }
                    break;

                case 5:
                    viewAllBookings();
                    break;

                case 6:
                    searchBooking();
                    break;

                case 7:
                    cancelBooking();
                    break;

                case 8:
                    System.out.println("Thank you for using our system!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // Display all movies
    public static void displayMovies() {

        System.out.println("\n===== AVAILABLE MOVIES =====");

        if (movies.isEmpty()) {
            System.out.println("No movies available.");
            return;
        }

        for (Movies m : movies) {
            m.displayMovie();
        }
    }

    // Add a new movie
    public static void addMovie() {

        System.out.println("\n===== ADD MOVIE =====");

        int movieId = nextMovieId++;

        String name;

        while (true) {
            System.out.print("Enter Movie Name: ");
            name = sc.nextLine().trim();

            if (name.matches("[a-zA-Z0-9 ]+")
                    && name.matches(".*[a-zA-Z].*")) {
                break;
            }

            System.out.println("Invalid movie name! Try again.");
        }

        double price = readDouble("Enter Ticket Price: ");

        while (price <= 0) {
            System.out.println("Price must be greater than zero.");
            price = readDouble("Enter Ticket Price: ");
        }

        int seats = readInt("Enter Total Seats: ");

        while (seats <= 0) {
            System.out.println("Seats must be greater than zero.");
            seats = readInt("Enter Total Seats: ");
        }

        Movies m = new Movies(movieId, name, price, seats);

        if (movies.add(m)) {
            availableSeats.put(movieId, seats);

            System.out.println("Movie added successfully!");
            System.out.println("Movie ID: " + movieId);
        } else {
            System.out.println("Movie already exists.");
        }
    }

    // Find movie using movie ID
    public static Movies findMovie(int id) {

        for (Movies m : movies) {
            if (m.getMovieId() == id) {
                return m;
            }
        }

        return null;
    }

    // Check available seats
    public static void checkAvailableSeats() {

        displayMovies();

        int id = readInt("Enter Movie ID: ");

        Movies m = findMovie(id);

        if (m == null) {
            System.out.println("Movie not found!");
            return;
        }

        System.out.println("Movie Name: " + m.getMovieName());
        System.out.println("Available Seats: "
                + availableSeats.get(id));
    }

    // Book tickets
    public static boolean bookTickets() {

        displayMovies();

        int movieId = readInt("Enter Movie ID: ");

        Movies movie = findMovie(movieId);

        if (movie == null) {
            System.out.println("Movie not found!");
            return false;
        }

        int seats = availableSeats.get(movieId);

        System.out.println("Available Seats: " + seats);

        int tickets = readInt("Enter Number of Tickets: ");

        if (tickets <= 0) {
            System.out.println("Please enter a valid ticket quantity.");
            return false;
        }

        if (tickets > seats) {
            System.out.println("Not enough seats available!");
            return false;
        }

        // Get customer name
        String name;

        while (true) {

            System.out.print("Enter Customer Name: ");
            name = sc.nextLine().trim();

            if (name.matches("[a-zA-Z]+(?: [a-zA-Z]+)*")) {
                break;
            }

            System.out.println("Invalid name! Enter letters only.");
        }

        // Get phone number
        String phone;

        while (true) {

            System.out.print("Enter Contact Number: ");
            phone = sc.nextLine().trim();

            if (phone.matches("[0-9]{10}")) {
                break;
            }

            System.out.println("Enter exactly 10 digits!");
        }

        // Create customer
        Customer customer = new Customer(
                nextCustomerId++, name, phone
        );

        // Create booking
        Booking booking = new Booking(
                nextBookingId++, customer, movie, tickets
        );

        // Update available seats
        availableSeats.put(movieId, seats - tickets);

        // Store booking
        bookings.add(booking);

        System.out.println("\nTicket booked successfully!");

        booking.displayBooking();

        System.out.println("Remaining Seats: "
                + availableSeats.get(movieId));

        return true;
    }

    // View all bookings
    public static void viewAllBookings() {

        System.out.println("\n===== ALL BOOKINGS =====");

        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Booking b : bookings) {
            b.displayBooking();
        }
    }

    // Find booking using booking ID
    public static Booking findBooking(int id) {

        for (Booking b : bookings) {
            if (b.getBookingId() == id) {
                return b;
            }
        }

        return null;
    }

    // Search booking
    public static void searchBooking() {

        int id = readInt("Enter Booking ID: ");

        Booking booking = findBooking(id);

        if (booking == null) {
            System.out.println("Booking not found!");
        } else {
            booking.displayBooking();
        }
    }

    // Cancel booking
    public static void cancelBooking() {

        int id = readInt("Enter Booking ID to Cancel: ");

        Booking booking = findBooking(id);

        if (booking == null) {
            System.out.println("Booking not found!");
            return;
        }

        int movieId = booking.getMovie().getMovieId();

        int currentSeats = availableSeats.get(movieId);

        // Restore seats
        availableSeats.put(
                movieId, currentSeats + booking.getTickets()
        );

        // Remove booking
        bookings.remove(booking);

        System.out.println("Booking cancelled successfully!");
        System.out.println("Seats restored successfully.");
    }

    // Read integer safely
    public static int readInt(String message) {

        while (true) {

            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    // Read decimal safely
    public static double readDouble(String message) {

        while (true) {

            System.out.print(message);

            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount!");
            }
        }
    }
}
