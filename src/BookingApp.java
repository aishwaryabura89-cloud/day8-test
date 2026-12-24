
public class BookingApp {

    public static void main(String[] args) {

        Customer asha = new Customer("Asha", "9876543210");
        Customer ashaAgain = new Customer("Asha", "9876543210");

        Customer ravi = new Customer("Ravi", "9876543211");
        Customer meena = new Customer("Meena", "9876543212");

        System.out.println("asha == ashaAgain: "
                + (asha == ashaAgain));

        System.out.println("asha.equals(ashaAgain): "
                + asha.equals(ashaAgain));

        Show show = new Show();

        tryBooking(show, new RegularTicket(ravi, 1));
        tryBooking(show, new PremiumTicket(asha, 2));
        tryBooking(show, new ReclinerTicket(asha, 3));
        tryBooking(show, new StudentTicket(meena, 4));

        tryBooking(show, new RegularTicket(ravi, 2));
        tryBooking(show, new RegularTicket(ravi, 15));

        System.out.println("Total collection: Rs "
                + show.totalCollection());

        System.out.println("Asha's tickets: "
                + show.ticketsFor(asha).size());

        try {
            Customer invalid = new Customer("Test", "12345");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid customer: "
                    + e.getMessage());
        }
    }

    static void tryBooking(Show show, Ticket ticket) {

        try {
            show.book(ticket);

        } catch (SeatAlreadyBookedException |
                 InvalidSeatException e) {

            System.out.println("Booking failed: "
                    + e.getMessage());

        } finally {
            System.out.println("Seats left: "
                    + show.availableSeats());
        }
    }
}
