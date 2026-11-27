public class Bus {
    private Ticket[][] seats;
    private int rows;
    private int cols;

    public Bus(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.seats = new Ticket[rows][cols];
    }

    public void displaySeatingChart() {
        System.out.println("\n=== Bus Seating Chart ===");
        System.out.print("      ");
        for (int j = 0; j < cols; j++) {
            System.out.print("Col " + j + " ");
        }
        System.out.println();

        for (int i = 0; i < rows; i++) {
            System.out.print("Row " + i + " ");
            for (int j = 0; j < cols; j++) {
                if (seats[i][j] == null) {
                    System.out.print("[ O ] ");
                } else if (seats[i][j] instanceof VIPTicket) {
                    System.out.print("[ V ] ");
                } else {
                    System.out.print("[ R ] ");
                }
            }
            System.out.println();
        }
        System.out.println("Legend: [ O ] = Open, [ V ] = VIP, [ R ] = Regular");
    }

    public boolean reserveSeat(int row, int col, Ticket ticket) {
        if (!isValidSeat(row, col)) {
            System.out.println("Error: Seat [" + row + "][" + col + "] is out of bounds.");
            return false;
        }

        if (seats[row][col] != null) {
            System.out.println("Error: Seat [" + row + "][" + col + "] is already booked.");
            return false;
        }

        seats[row][col] = ticket;
        System.out.println("Success! Seat [" + row + "][" + col + "] reserved.");
        ticket.printTicketDetails();
        return true;
    }

    public boolean cancelSeat(int row, int col) {
        if (!isValidSeat(row, col)) {
            System.out.println("Error: Seat [" + row + "][" + col + "] is out of bounds.");
            return false;
        }

        if (seats[row][col] == null) {
            System.out.println("Error: Seat [" + row + "][" + col + "] is already empty.");
            return false;
        }

        String removedPassenger = seats[row][col].getPassengerName();
        seats[row][col] = null;
        System.out.println("Booking cancelled for " + removedPassenger + " at seat [" + row + "][" + col + "].");
        return true;
    }

    public void printManifestAndRevenue() {
        double totalRevenue = 0;
        int bookedCount = 0;

        System.out.println("\n=== Passenger Manifest ===");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (seats[i][j] != null) {
                    System.out.print("Seat [" + i + "][" + j + "] -> ");
                    seats[i][j].printTicketDetails();
                    totalRevenue += seats[i][j].getPrice();
                    bookedCount++;
                }
            }
        }

        if (bookedCount == 0) {
            System.out.println("No seats have been booked yet.");
        } else {
            System.out.println("Total Booked Seats: " + bookedCount);
            System.out.println("Total Revenue: $" + totalRevenue);
        }
    }

    private boolean isValidSeat(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }

    
    public Ticket getSeat(int row, int col) {
        if (!isValidSeat(row, col)) {
            return null;
        }
        return seats[row][col];
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public String getManifestSummary() {
        StringBuilder sb = new StringBuilder();
        double totalRevenue = 0;
        int bookedCount = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (seats[i][j] != null) {
                    Ticket t = seats[i][j];
                    sb.append("Seat [").append(i).append("][").append(j).append("] - ")
                      .append("[").append(t.getTicketType()).append("] ")
                      .append(t.getPassengerName())
                      .append(" ($").append(t.getPrice()).append(")\n");
                    totalRevenue += t.getPrice();
                    bookedCount++;
                }
            }
        }

        if (bookedCount == 0) {
            return "No seats have been booked yet.";
        }

        sb.append("\nTotal Booked Seats: ").append(bookedCount);
        sb.append("\nTotal Revenue: $").append(totalRevenue);
        return sb.toString();
    }
}