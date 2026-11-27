import javax.swing.*;
import java.awt.*;

public class BusGUI extends JFrame {
    private Bus bus;
    private JButton[][] seatButtons;
    private JLabel statusLabel;

    public BusGUI(int rows, int cols) {
        this.bus = new Bus(rows, cols);
        this.seatButtons = new JButton[rows][cols];

        setTitle("Bus Ticketing & Seat Reservation System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLayout(new BorderLayout(10, 10));

        // Top Header & Legend
        JPanel topPanel = new JPanel(new GridLayout(2, 1));
        JLabel titleLabel = new JLabel("Bus Seat Reservation System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        
        JLabel legendLabel = new JLabel("Green = Open  |  Gold = VIP ($50)  |  Blue = Regular ($20)", SwingConstants.CENTER);
        topPanel.add(titleLabel);
        topPanel.add(legendLabel);
        add(topPanel, BorderLayout.NORTH);

        // Center 2D Seat Grid
        JPanel gridPanel = new JPanel(new GridLayout(rows, cols, 10, 10));
        gridPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                JButton btn = new JButton("Seat [" + i + "][" + j + "]");
                btn.setFont(new Font("Arial", Font.BOLD, 12));
                btn.setOpaque(true);
                btn.setFocusPainted(false);

                final int row = i;
                final int col = j;

                btn.addActionListener(e -> handleSeatClick(row, col));

                seatButtons[i][j] = btn;
                gridPanel.add(btn);
            }
        }
        add(gridPanel, BorderLayout.CENTER);

        // Bottom Controls & Status
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 15, 15));

        statusLabel = new JLabel("Click any green seat to book, or a booked seat to view/cancel.");
        JButton manifestButton = new JButton("View Manifest & Revenue");
        manifestButton.addActionListener(e -> showManifest());

        bottomPanel.add(statusLabel, BorderLayout.CENTER);
        bottomPanel.add(manifestButton, BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);

        refreshSeatColors();
        setLocationRelativeTo(null); // Center window on screen
        setVisible(true);
    }

    private void handleSeatClick(int row, int col) {
        Ticket existingTicket = bus.getSeat(row, col);

        if (existingTicket == null) {
            // Seat is open -> Book it
            String name = JOptionPane.showInputDialog(this, "Enter Passenger Full Name:", "Book Seat [" + row + "][" + col + "]", JOptionPane.PLAIN_MESSAGE);
            if (name == null || name.trim().isEmpty()) {
                return; // User cancelled or left blank
            }

            String[] options = {"VIP ($50)", "Regular ($20)"};
            int choice = JOptionPane.showOptionDialog(
                this,
                "Select Ticket Type for " + name + ":",
                "Ticket Type",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
            );

            if (choice == -1) {
                return; // User closed dialog
            }

            Ticket newTicket = (choice == 0) ? new VIPTicket(name.trim()) : new RegularTicket(name.trim());
            boolean success = bus.reserveSeat(row, col, newTicket);

            if (success) {
                statusLabel.setText("Booked Seat [" + row + "][" + col + "] for " + name.trim() + " (" + newTicket.getTicketType() + ")");
                refreshSeatColors();
            }
        } else {
            // Seat is already booked -> Show details and allow cancellation
            String info = "Seat [" + row + "][" + col + "] is currently booked.\n"
                        + "Passenger: " + existingTicket.getPassengerName() + "\n"
                        + "Type: " + existingTicket.getTicketType() + "\n"
                        + "Price: $" + existingTicket.getPrice() + "\n\n"
                        + "Do you want to cancel this booking?";

            int confirm = JOptionPane.showConfirmDialog(this, info, "Seat Details", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                bus.cancelSeat(row, col);
                statusLabel.setText("Cancelled booking at Seat [" + row + "][" + col + "].");
                refreshSeatColors();
            }
        }
    }

    private void refreshSeatColors() {
        for (int i = 0; i < bus.getRows(); i++) {
            for (int j = 0; j < bus.getCols(); j++) {
                Ticket t = bus.getSeat(i, j);
                JButton btn = seatButtons[i][j];

                if (t == null) {
                    btn.setText("<html><center>Seat [" + i + "][" + j + "]<br>Open</center></html>");
                    btn.setBackground(new Color(144, 238, 144)); // Light Green
                    btn.setForeground(Color.BLACK);
                } else if (t instanceof VIPTicket) {
                    btn.setText("<html><center>Seat [" + i + "][" + j + "]<br>VIP</center></html>");
                    btn.setBackground(new Color(255, 215, 0)); // Gold
                    btn.setForeground(Color.BLACK);
                } else {
                    btn.setText("<html><center>Seat [" + i + "][" + j + "]<br>Regular</center></html>");
                    btn.setBackground(new Color(100, 149, 237)); // Cornflower Blue
                    btn.setForeground(Color.WHITE);
                }
            }
        }
    }

    private void showManifest() {
        JTextArea textArea = new JTextArea(bus.getManifestSummary());
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(400, 250));

        JOptionPane.showMessageDialog(this, scrollPane, "Passenger Manifest & Revenue", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BusGUI(5, 4));
    }
}