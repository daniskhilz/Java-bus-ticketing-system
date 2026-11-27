import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Bus myBus = new Bus(5, 4);
        boolean running = true;

        while (running) {
            myBus.displaySeatingChart();
            System.out.println("\n1. Book VIP Ticket ($50)");
            System.out.println("2. Book Regular Ticket ($20)");
            System.out.println("3. Cancel a Booking");
            System.out.println("4. View Passenger Manifest & Revenue");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Clear newline buffer

                switch (choice) {
                    case 1:
                    case 2:
                        System.out.print("Enter passenger full name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter row (0-4): ");
                        int row = scanner.nextInt();

                        System.out.print("Enter column (0-3): ");
                        int col = scanner.nextInt();

                        Ticket ticket = (choice == 1)
                                ? new VIPTicket(name)
                                : new RegularTicket(name);

                        myBus.reserveSeat(row, col, ticket);
                        break;

                    case 3:
                        System.out.print("Enter row to cancel (0-4): ");
                        int cancelRow = scanner.nextInt();

                        System.out.print("Enter column to cancel (0-3): ");
                        int cancelCol = scanner.nextInt();

                        myBus.cancelSeat(cancelRow, cancelCol);
                        break;

                    case 4:
                        myBus.printManifestAndRevenue();
                        break;

                    case 5:
                        running = false;
                        System.out.println("Exiting system. Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid option. Please choose 1 to 5.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter numbers only for menu and seat coordinates.");
                scanner.nextLine(); // Clear bad input
            }
        }

        scanner.close();
    }

}