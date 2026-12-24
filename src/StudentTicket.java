
public class StudentTicket extends RegularTicket implements Discountable {

    public StudentTicket(Customer customer, int seatNumber) {
        super(customer, seatNumber);
    }

    @Override
    public double discountPercent() {
        return 20.0;
    }

    @Override
    public double price() {
        return applyDiscount(super.price());
    }

    @Override
    public String type() {
        return "Student";
    }
}
