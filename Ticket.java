public abstract class Ticket {
    private String passengerName;
    private double price;
    private String ticketType;

    public Ticket(String passengerName, double price, String ticketType) {
        this.passengerName = passengerName;
        this.price = price;
        this.ticketType = ticketType;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public double getPrice() {
        return price;
    }

    public String getTicketType() {
        return ticketType;
    }

    public abstract void printTicketDetails();
}