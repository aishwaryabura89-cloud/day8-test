
public class RegularTicket extends Ticket {

    public RegularTicket(Customer customer, int seatNumber) {
        super(customer, seatNumber);
    }

    @Override
    public double price() {
        return 150.0;
    }

    @Override
    public String type() {
        return "Regular";
    }
}
