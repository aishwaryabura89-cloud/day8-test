
public abstract class Ticket {

    protected Customer customer;
    protected int seatNumber;
    protected double price;

    public Ticket(
            Customer customer,
            int seatNumber,
            double price) {

        this.customer = customer;
        this.seatNumber = seatNumber;
        this.price = price;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public double getPrice() {
        return price;
    }

    public abstract double calculatePrice();

    public void displayTicket() {

        System.out.println("Customer: " + customer.getName());
        System.out.println("Seat: " + seatNumber);
        System.out.printf(
                "Ticket Price: %.2f%n",
                calculatePrice()
        );
    }
}

