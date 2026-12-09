
package Ticket;

public class Payment {

    private int paymentId;
    private double amount;
    private String paymentStatus;

    // Constructor
    public Payment(int paymentId, double amount, String paymentStatus) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.paymentStatus = paymentStatus;
    }

    // Getters
    public int getPaymentId() {
        return paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    // Setters
    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    // Display payment details
    public void displayPayment() {
        System.out.println("Payment ID: " + paymentId);
        System.out.println("Payment Amount: Rs. " + amount);
        System.out.println("Payment Status: " + paymentStatus);
    }

    // Method Overriding
    @Override
    public String toString() {
        return "Payment ID: " + paymentId
                + "\nAmount: Rs. " + amount
                + "\nPayment Status: " + paymentStatus;
    }
}
