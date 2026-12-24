
public class RegularTicket extends Ticket {

    public RegularTicket(Customer customer, int seatNumber) {
        super(customer, seatNumber, 150.0);
    }

    @Override
    public double calculatePrice() {
        return price;
    }
}
