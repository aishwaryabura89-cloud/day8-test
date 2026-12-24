
public class PremiumTicket extends Ticket {

    public PremiumTicket(Customer customer, int seatNumber) {
        super(customer, seatNumber, 300.0);
    }

    @Override
    public double calculatePrice() {
        return price;
    }
}
