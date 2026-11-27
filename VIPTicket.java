public class VIPTicket extends Ticket {
    private String extraPerk;

    public VIPTicket(String passengerName) {
        super(passengerName, 50.00, "VIP");
        this.extraPerk = "Free Meals & Extra Legroom";
    }

    public String getExtraPerk() {
        return extraPerk;
    }

    @Override
    public void printTicketDetails() {
        System.out.println("[VIP] Passenger: " + getPassengerName()
                + " | Price: $" + getPrice()
                + " | Perk: " + extraPerk);
    }
}