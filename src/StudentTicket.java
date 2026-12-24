
public class StudentTicket extends Ticket implements Discountable {

    public StudentTicket(Customer customer, int seatNumber) {
        super(customer, seatNumber, 150.0);
    }

    @Override
    public double getDiscount() {
        return 0.20;
    }

    @Override
    public double calculatePrice() {
        return price - (price * getDiscount());
    }
}

