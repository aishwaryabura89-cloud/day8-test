
import java.util.ArrayList;
import java.util.List;

public class Show {

    private final Ticket[] seats = new Ticket[10];

    public void book(Ticket t) throws SeatAlreadyBookedException {

        int seatNumber = t.getSeatNumber();

        if (seatNumber < 1 || seatNumber > seats.length) {
            throw new InvalidSeatException(
                    "Seat " + seatNumber + " does not exist"
            );
        }

        if (seats[seatNumber - 1] != null) {
            throw new SeatAlreadyBookedException(
                    "Seat " + seatNumber + " is already booked"
            );
        }

        seats[seatNumber - 1] = t;

        System.out.println("Booked: " + t);
    }

    public int availableSeats() {

        int count = 0;

        for (Ticket ticket : seats) {
            if (ticket == null) {
                count++;
            }
        }

        return count;
    }

    public double totalCollection() {

        double total = 0;

        for (Ticket ticket : seats) {
            if (ticket != null) {
                total += ticket.price();
            }
        }

        return total;
    }

    public List<Ticket> ticketsFor(Customer customer) {

        List<Ticket> result = new ArrayList<>();

        for (Ticket ticket : seats) {
            if (ticket != null &&
                    ticket.getCustomer().equals(customer)) {
                result.add(ticket);
            }
        }

        return result;
    }
}
