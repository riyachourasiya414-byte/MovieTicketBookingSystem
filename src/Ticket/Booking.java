
package Ticket;

public class Booking {

    private int bookingId;
    private Customer customer;
    private Movies movie;
    private Payment payment;
    private int tickets;

    // Constructor
    public Booking(int bookingId, Customer customer,
                   Movies movie, int tickets) {

        this.bookingId = bookingId;
        this.customer = customer;
        this.movie = movie;
        this.tickets = tickets;

        double totalAmount = movie.getTicketPrice() * tickets;

        this.payment = new Payment(
                bookingId, totalAmount, "Successful"
        );
    }

    // Getters
    public int getBookingId() {
        return bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Movies getMovie() {
        return movie;
    }

    public Payment getPayment() {
        return payment;
    }

    public int getTickets() {
        return tickets;
    }

    // Setters
    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setMovie(Movies movie) {
        this.movie = movie;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public void setTickets(int tickets) {
        this.tickets = tickets;
    }

    // Display booking details
    public void displayBooking() {

        System.out.println("\n===== BOOKING DETAILS =====");
        System.out.println("Booking ID: " + bookingId);

        customer.displayDetails();

        System.out.println("Movie Name: " + movie.getMovieName());
        System.out.println("Number of Tickets: " + tickets);

        System.out.println("\n===== PAYMENT DETAILS =====");
        payment.displayPayment();

        System.out.println("===========================");
    }

    // Method Overriding
    @Override
    public String toString() {
        return "Booking ID: " + bookingId
                + "\nCustomer: " + customer.getName()
                + "\nMovie: " + movie.getMovieName()
                + "\nTickets: " + tickets
                + "\nTotal Amount: Rs. " + payment.getAmount()
                + "\nPayment Status: " + payment.getPaymentStatus();
    }
}
