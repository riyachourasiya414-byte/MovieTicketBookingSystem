
package Ticket;

public class Customer {

    private int customerId;
    private String name;
    private String phone;

    // Constructor
    public Customer(int customerId, String name, String phone) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
    }

    // Getters
    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    // Setters
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Display customer details
    public void displayDetails() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + name);
        System.out.println("Phone Number: " + phone);
    }

    // Method Overriding
    @Override
    public String toString() {
        return "Customer ID: " + customerId
                + "\nCustomer Name: " + name
                + "\nPhone Number: " + phone;
    }
}
