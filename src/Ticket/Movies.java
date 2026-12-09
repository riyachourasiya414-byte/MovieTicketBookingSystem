
package Ticket;

import java.util.Objects;

public class Movies {

    private int movieId;
    private String movieName;
    private double ticketPrice;
    private int totalSeats;

    // Constructor
    public Movies(int movieId, String movieName,
                  double ticketPrice, int totalSeats) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.ticketPrice = ticketPrice;
        this.totalSeats = totalSeats;
    }

    // Getters
    public int getMovieId() {
        return movieId;
    }

    public String getMovieName() {
        return movieName;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    // Setters
    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    // Display movie details
    public void displayMovie() {
        System.out.println("Movie ID: " + movieId);
        System.out.println("Movie Name: " + movieName);
        System.out.println("Ticket Price: Rs. " + ticketPrice);
        System.out.println("Total Seats: " + totalSeats);
        System.out.println("--------------------------");
    }

    // Method Overriding
    @Override
    public String toString() {
        return "Movie ID: " + movieId
                + "\nMovie Name: " + movieName
                + "\nTicket Price: Rs. " + ticketPrice
                + "\nTotal Seats: " + totalSeats;
    }

    // Compare movies using movieId
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Movies other = (Movies) obj;
        return movieId == other.movieId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(movieId);
    }
}
