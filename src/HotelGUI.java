import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HotelGUI extends JFrame implements ActionListener {

    HotelManagement hotel = new HotelManagement();

    JTextArea displayArea;

    JButton viewRoomsBtn;
    JButton bookRoomBtn;
    JButton cancelBtn;
    JButton reservationsBtn;

    public HotelGUI() {

        setTitle("Hotel Reservation System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // MAIN PANEL
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // TITLE
        JLabel title = new JLabel("HOTEL RESERVATION SYSTEM", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(new Color(25, 42, 86));
        title.setPreferredSize(new Dimension(100, 60));

        panel.add(title, BorderLayout.NORTH);

        // TEXT AREA
        displayArea = new JTextArea();
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
        displayArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(displayArea);

        panel.add(scrollPane, BorderLayout.CENTER);

        // BUTTON PANEL
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(220, 221, 225));

        viewRoomsBtn = new JButton("View Rooms");
        bookRoomBtn = new JButton("Book Room");
        cancelBtn = new JButton("Cancel Reservation");
        reservationsBtn = new JButton("View Reservations");

        JButton[] buttons = {
                viewRoomsBtn,
                bookRoomBtn,
                cancelBtn,
                reservationsBtn
        };

        for (JButton btn : buttons) {
            btn.setFocusPainted(false);
            btn.setFont(new Font("Arial", Font.BOLD, 14));
            btn.setBackground(new Color(39, 60, 117));
            btn.setForeground(Color.WHITE);
            btn.setPreferredSize(new Dimension(170, 40));

            btn.addActionListener(this);

            buttonPanel.add(btn);
        }

        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // VIEW ROOMS
        if (e.getSource() == viewRoomsBtn) {

            StringBuilder sb = new StringBuilder();

            sb.append("ROOM NO | CATEGORY | PRICE | STATUS\n\n");

            for (Room room : hotel.rooms) {

                sb.append(room.roomNumber)
                        .append(" | ")
                        .append(room.category)
                        .append(" | Rs.")
                        .append(room.price)
                        .append(" | ")
                        .append(room.isBooked ? "Booked" : "Available")
                        .append("\n");
            }

            displayArea.setText(sb.toString());
        }

        // BOOK ROOM
        else if (e.getSource() == bookRoomBtn) {

            String name = JOptionPane.showInputDialog(this, "Enter Customer Name:");

            String phone = JOptionPane.showInputDialog(this, "Enter Phone Number:");

            String roomInput = JOptionPane.showInputDialog(this, "Enter Room Number:");

            int roomNumber = Integer.parseInt(roomInput);

            for (Room room : hotel.rooms) {

                if (room.roomNumber == roomNumber && !room.isBooked) {

                    room.isBooked = true;

                    Customer customer = new Customer(name, phone);

                    Reservation reservation = new Reservation(customer, room);

                    hotel.reservations.add(reservation);

                    JOptionPane.showMessageDialog(this,
                            "Room Booked Successfully!\nReservation ID: "
                                    + reservation.reservationId);

                    return;
                }
            }

            JOptionPane.showMessageDialog(this,
                    "Room not available!");
        }

        // CANCEL RESERVATION
        else if (e.getSource() == cancelBtn) {

            String input = JOptionPane.showInputDialog(this,
                    "Enter Reservation ID:");

            int reservationId = Integer.parseInt(input);

            for (Reservation reservation : hotel.reservations) {

                if (reservation.reservationId == reservationId) {

                    reservation.room.isBooked = false;

                    hotel.reservations.remove(reservation);

                    JOptionPane.showMessageDialog(this,
                            "Reservation Cancelled!");

                    return;
                }
            }

            JOptionPane.showMessageDialog(this,
                    "Reservation not found!");
        }

        // VIEW RESERVATIONS
        else if (e.getSource() == reservationsBtn) {

            StringBuilder sb = new StringBuilder();

            if (hotel.reservations.isEmpty()) {

                sb.append("No Reservations Found.");

            } else {

                for (Reservation reservation : hotel.reservations) {

                    sb.append("Reservation ID: ")
                            .append(reservation.reservationId)
                            .append("\nCustomer: ")
                            .append(reservation.customer.name)
                            .append("\nRoom: ")
                            .append(reservation.room.roomNumber)
                            .append("\n----------------------\n");
                }
            }

            displayArea.setText(sb.toString());
        }
    }
}