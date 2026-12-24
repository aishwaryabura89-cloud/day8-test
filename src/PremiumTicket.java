
public class PremiumTicket extends Ticket {

    public PremiumTicket(Customer customer, int seatNumber) {
        super(customer, seatNumber);
    }

    @Override
    public double price() {
        return 250.0;
    }

    @Override
    public String type() {
        return "Premium";
    }
}

