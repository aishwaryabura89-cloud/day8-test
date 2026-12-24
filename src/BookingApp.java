
public class BookingApp {

    public static void main(String[] args) {

        System.out.println("===== MOVIE TICKET BOOKING SYSTEM =====");

        Show show = new Show("Java: The Movie");

        try {

            Customer c1 = new Customer("Aishu", "9876543210");
            Customer c2 = new Customer("Rahul", "9876543211");
            Customer c3 = new Customer("Priya", "9876543212");

            System.out.println("\nMovie: " + show.getMovieName());

            show.displayAvailableSeats();

            // Regular ticket
            Ticket t1 = new RegularTicket(c1, 1);
            show.bookTicket(t1);

            // Premium ticket
            Ticket t2 = new PremiumTicket(c2, 2);
            show.bookTicket(t2);

            // Student ticket
            Ticket t3 = new StudentTicket(c3, 3);
            show.bookTicket(t3);

            System.out.println("\nSuccessful bookings:");

            show.displayBookings();

            System.out.printf(
                    "Total collection: %.2f%n",
                    show.getTotalCollection()
            );

            show.displayAvailableSeats();

            // Attempt to book an already booked seat
            System.out.println("\nTesting unavailable seat:");

            try {
                Ticket duplicate = new RegularTicket(c1, 1);
                show.bookTicket(duplicate);

            } catch (SeatUnavailableException |
                     InvalidSeatException e) {

                System.out.println(e.getMessage());
            }

            // Attempt invalid seat
            System.out.println("\nTesting invalid seat:");

            try {
                Ticket invalid = new RegularTicket(c1, 15);
                show.bookTicket(invalid);

            } catch (SeatUnavailableException |
                     InvalidSeatException e) {

                System.out.println(e.getMessage());
            }

            // Invalid phone number
            System.out.println("\nTesting invalid phone:");

            try {
                Customer invalidCustomer =
                        new Customer("Test", "12345");

            } catch (InvalidPhoneException e) {

                System.out.println(e.getMessage());
            }

        } catch (InvalidPhoneException |
                 InvalidSeatException |
                 SeatUnavailableException e) {

            System.out.println("Booking error: " + e.getMessage());
        }
    }
}
