
public class ReclinerTicket extends Ticket {

    public ReclinerTicket(Customer customer, int seatNumber) {
        super(customer, seatNumber);
    }

    @Override
    public double price() {
        return 400.0;
    }

    @Override
    public String type() {
        return "Recliner";
    }
}
