public class RegularTicket extends Ticket {
    public RegularTicket(String passengerName) {
        super(passengerName, 20.00, "Regular");
    }

    @Override
    public void printTicketDetails() {
        System.out.println("[Regular] Passenger: " + getPassengerName()
                + " | Price: $" + getPrice());
    }
}