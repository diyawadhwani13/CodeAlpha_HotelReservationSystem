import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.border.EmptyBorder;
import javax.swing.table.JTableHeader;

public class HotelGUI extends JFrame implements ActionListener {

    HotelManagement hotel = new HotelManagement();

    JPanel contentPanel;

    JButton viewRoomsBtn;
    JButton cancelBtn;
    JButton reservationsBtn;

    public HotelGUI() {

        setTitle("Hotel Reservation System");

        setSize(900, 600);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        panel.setLayout(new BorderLayout());

        // TITLE
        JLabel title = new JLabel(
                "HOTEL RESERVATION SYSTEM",
                JLabel.CENTER);

        title.setFont(
                new Font("Segoe UI", Font.BOLD, 28));

        title.setForeground(Color.WHITE);

        title.setOpaque(true);

        title.setBackground(
                new Color(15, 23, 42));

        title.setPreferredSize(
                new Dimension(100, 60));

        panel.add(title, BorderLayout.NORTH);

        // BUTTON PANEL
        JPanel buttonPanel = new JPanel();

        buttonPanel.setBackground(
                new Color(30, 41, 59));

        buttonPanel.setLayout(
                new FlowLayout(
                        FlowLayout.CENTER,
                        20,
                        20));

        viewRoomsBtn =
                new JButton("View Rooms");

        cancelBtn =
                new JButton("Cancel Reservation");

        reservationsBtn =
                new JButton("View Reservations");

        JButton[] buttons = {
                viewRoomsBtn,
                cancelBtn,
                reservationsBtn
        };

        for (JButton btn : buttons) {

            btn.setFocusPainted(false);

            btn.setFont(
                    new Font("Segoe UI", Font.BOLD, 15));

            btn.setBackground(
                    new Color(37, 99, 235));

            btn.setForeground(Color.WHITE);

            btn.setPreferredSize(
                    new Dimension(190, 45));

            btn.addActionListener(this);

            buttonPanel.add(btn);
        }

        panel.add(buttonPanel, BorderLayout.SOUTH);

        // CONTENT PANEL
        contentPanel = new JPanel();

        contentPanel.setLayout(new BorderLayout());

        contentPanel.setBackground(
                new Color(15, 23, 42));

        panel.add(contentPanel, BorderLayout.CENTER);

        add(panel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // VIEW ROOMS
        if (e.getSource() == viewRoomsBtn) {

            contentPanel.removeAll();

            JPanel roomsPanel = new JPanel();

            roomsPanel.setLayout(
                    new GridLayout(1, 3, 25, 25));

            roomsPanel.setBackground(
                    new Color(15, 23, 42));

            roomsPanel.setBorder(
                    new EmptyBorder(30, 30, 30, 30));

            String[] categories = {
                    "Standard",
                    "Deluxe",
                    "Suite"
            };

            int[] prices = {
                    2000,
                    4000,
                    7000
            };

            for (int i = 0; i < categories.length; i++) {

                String categoryName = categories[i];

                int availableCount = 0;

                for (Room room : hotel.rooms) {

                    if (room.category.equals(categoryName)
                            && !room.isBooked) {

                        availableCount++;
                    }
                }

                JPanel card = new JPanel();

                card.setBackground(
                        new Color(30, 41, 59));

                card.setLayout(
                        new BoxLayout(card, BoxLayout.Y_AXIS));

                card.setBorder(
                        new EmptyBorder(25, 25, 25, 25));

                JLabel category = new JLabel(
                        categoryName + " Room");

                category.setForeground(Color.WHITE);

                category.setFont(
                        new Font("Segoe UI", Font.BOLD, 24));

                category.setAlignmentX(
                        Component.CENTER_ALIGNMENT);

                JLabel price = new JLabel(
                        "Rs." + prices[i]);

                price.setForeground(Color.WHITE);

                price.setFont(
                        new Font("Segoe UI", Font.BOLD, 18));

                price.setAlignmentX(
                        Component.CENTER_ALIGNMENT);

                JLabel available = new JLabel(
                        availableCount + " Rooms Available");

                available.setForeground(Color.GREEN);

                available.setFont(
                        new Font("Segoe UI", Font.BOLD, 16));

                available.setAlignmentX(
                        Component.CENTER_ALIGNMENT);

                JButton selectBtn =
                        new JButton("Book Room");

                selectBtn.setBackground(
                        new Color(37, 99, 235));

                selectBtn.setForeground(Color.WHITE);

                selectBtn.setFocusPainted(false);

                selectBtn.setAlignmentX(
                        Component.CENTER_ALIGNMENT);

                String selectedCategory = categoryName;

                selectBtn.addActionListener(ev -> {

                    showBookingForm(selectedCategory);
                });

                card.add(Box.createVerticalGlue());

                card.add(category);

                card.add(Box.createVerticalStrut(20));

                card.add(price);

                card.add(Box.createVerticalStrut(15));

                card.add(available);

                card.add(Box.createVerticalStrut(30));

                card.add(selectBtn);

                card.add(Box.createVerticalGlue());

                roomsPanel.add(card);
            }

            contentPanel.add(
                    roomsPanel,
                    BorderLayout.CENTER);

            contentPanel.revalidate();

            contentPanel.repaint();
        }

        // CANCEL RESERVATION
        else if (e.getSource() == cancelBtn) {

            contentPanel.removeAll();

            JPanel cancelPanel = new JPanel();

            cancelPanel.setBackground(
                    new Color(15, 23, 42));

            JPanel box = new JPanel();

            box.setPreferredSize(
                    new Dimension(400, 250));

            box.setBackground(
                    new Color(30, 41, 59));

            box.setLayout(
                    new BoxLayout(box, BoxLayout.Y_AXIS));

            box.setBorder(
                    new EmptyBorder(30, 30, 30, 30));

            JLabel title = new JLabel(
                    "Cancel Reservation");

            title.setForeground(Color.WHITE);

            title.setFont(
                    new Font("Segoe UI", Font.BOLD, 24));

            title.setAlignmentX(
                    Component.CENTER_ALIGNMENT);

            JLabel idLabel =
                    new JLabel("Reservation ID");

            idLabel.setForeground(Color.WHITE);

            idLabel.setFont(
                    new Font("Segoe UI", Font.BOLD, 14));

            idLabel.setAlignmentX(
                    Component.LEFT_ALIGNMENT);

            JTextField idField =
                    new JTextField();

            idField.setBackground(
                    new Color(51, 65, 85));

            idField.setForeground(Color.WHITE);

            idField.setCaretColor(Color.WHITE);

            idField.setBorder(
                    BorderFactory.createEmptyBorder(
                            5, 10, 5, 10));

            idField.setMaximumSize(
                    new Dimension(Integer.MAX_VALUE, 40));

            JButton cancelBookingBtn =
                    new JButton("Cancel Booking");

            cancelBookingBtn.setBackground(
                    new Color(220, 38, 38));

            cancelBookingBtn.setForeground(Color.WHITE);

            cancelBookingBtn.setAlignmentX(
                    Component.CENTER_ALIGNMENT);

            cancelBookingBtn.addActionListener(ev -> {

                int id =
                        Integer.parseInt(idField.getText());

                for (Reservation r : hotel.reservations) {

                    if (r.reservationId == id) {

                        r.room.isBooked = false;

                        hotel.reservations.remove(r);

                        contentPanel.removeAll();

                        JPanel successPanel =
                                new JPanel();

                        successPanel.setBackground(
                                new Color(15, 23, 42));

                        successPanel.setLayout(
                                new GridBagLayout());

                        JLabel successLabel =
                                new JLabel(
                                        "Reservation Cancelled Successfully");

                        successLabel.setForeground(
                                Color.WHITE);

                        successLabel.setFont(
                                new Font("Segoe UI", Font.BOLD, 22));

                        successPanel.add(successLabel);

                        contentPanel.add(
                                successPanel,
                                BorderLayout.CENTER);

                        contentPanel.revalidate();

                        contentPanel.repaint();

                        return;
                    }
                }
            });

            box.add(title);

            box.add(Box.createVerticalStrut(30));

            box.add(idLabel);

            box.add(Box.createVerticalStrut(10));

            box.add(idField);

            box.add(Box.createVerticalStrut(30));

            box.add(cancelBookingBtn);

            cancelPanel.add(box);

            contentPanel.add(
                    cancelPanel,
                    BorderLayout.CENTER);

            contentPanel.revalidate();

            contentPanel.repaint();
        }

        // VIEW RESERVATIONS
        else if (e.getSource() == reservationsBtn) {

            contentPanel.removeAll();

            String[] columns = {
                    "Reservation ID",
                    "Customer Name",
                    "Phone",
                    "Room No",
                    "Room Type"
            };

            String[][] data =
                    new String[hotel.reservations.size()][5];

            for (int i = 0;
                 i < hotel.reservations.size();
                 i++) {

                Reservation r =
                        hotel.reservations.get(i);

                data[i][0] =
                        String.valueOf(r.reservationId);

                data[i][1] =
                        r.customer.name;

                data[i][2] =
                        r.customer.phone;

                data[i][3] =
                        String.valueOf(r.room.roomNumber);

                data[i][4] =
                        r.room.category;
            }

            JTable table =
                    new JTable(data, columns);

            table.setBackground(
                    new Color(51, 65, 85));

            table.setForeground(Color.WHITE);

            table.setGridColor(
                    new Color(15, 23, 42));

            table.setRowHeight(35);

            table.setFont(
                    new Font("Segoe UI", Font.PLAIN, 14));

            JTableHeader header =
                    table.getTableHeader();

            header.setBackground(
                    new Color(30, 41, 59));

            header.setForeground(Color.WHITE);

            header.setFont(
                    new Font("Segoe UI", Font.BOLD, 14));

            JScrollPane pane =
                    new JScrollPane(table);

            pane.getViewport().setBackground(
                    new Color(51, 65, 85));

            pane.setPreferredSize(
                    new Dimension(700, 250));

            JPanel wrapper = new JPanel();

            wrapper.setBackground(
                    new Color(15, 23, 42));

            wrapper.add(pane);

            contentPanel.add(
                    wrapper,
                    BorderLayout.CENTER);

            contentPanel.revalidate();

            contentPanel.repaint();
        }
    }

    public void showBookingForm(String category) {

        contentPanel.removeAll();

        JPanel formPanel = new JPanel();

        formPanel.setBackground(
                new Color(15, 23, 42));

        JPanel formBox = new JPanel();

        formBox.setPreferredSize(
                new Dimension(400, 350));

        formBox.setBackground(
                new Color(30, 41, 59));

        formBox.setLayout(
                new BoxLayout(formBox, BoxLayout.Y_AXIS));

        formBox.setBorder(
                new EmptyBorder(30, 30, 30, 30));

        JLabel heading = new JLabel(
                "Book " + category + " Room");

        heading.setForeground(Color.WHITE);

        heading.setFont(
                new Font("Segoe UI", Font.BOLD, 24));

        heading.setAlignmentX(
                Component.CENTER_ALIGNMENT);

        JLabel nameLabel =
                new JLabel("Customer Name");

        nameLabel.setForeground(Color.WHITE);

        nameLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 14));

        nameLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT);

        JTextField nameField =
                new JTextField();

        nameField.setBackground(
                new Color(51, 65, 85));

        nameField.setForeground(Color.WHITE);

        nameField.setCaretColor(Color.WHITE);

        nameField.setBorder(
                BorderFactory.createEmptyBorder(
                        5, 10, 5, 10));

        nameField.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 40));

        JLabel phoneLabel =
                new JLabel("Phone Number");

        phoneLabel.setForeground(Color.WHITE);

        phoneLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 14));

        phoneLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT);

        JTextField phoneField =
                new JTextField();

        phoneField.setBackground(
                new Color(51, 65, 85));

        phoneField.setForeground(Color.WHITE);

        phoneField.setCaretColor(Color.WHITE);

        phoneField.setBorder(
                BorderFactory.createEmptyBorder(
                        5, 10, 5, 10));

        phoneField.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 40));

        JButton confirmBtn =
                new JButton("Confirm Booking");

        confirmBtn.setBackground(
                new Color(37, 99, 235));

        confirmBtn.setForeground(Color.WHITE);

        confirmBtn.setAlignmentX(
                Component.CENTER_ALIGNMENT);

        confirmBtn.addActionListener(e -> {

            String name =
                    nameField.getText();

            String phone =
                    phoneField.getText();

            Room selectedRoom = null;

            for (Room room : hotel.rooms) {

                if (room.category.equals(category)
                        && !room.isBooked) {

                    selectedRoom = room;

                    break;
                }
            }

            if (selectedRoom == null) {

                return;
            }

            selectedRoom.isBooked = true;

            Customer customer =
                    new Customer(name, phone);

            Reservation reservation =
                    new Reservation(customer, selectedRoom);

            hotel.reservations.add(reservation);

            hotel.saveBookingToFile(reservation);

            contentPanel.removeAll();

            JPanel successPanel =
                    new JPanel();

            successPanel.setBackground(
                    new Color(15, 23, 42));

            successPanel.setLayout(
                    new GridBagLayout());

            JLabel successLabel =
                    new JLabel(
                            "<html><center>"
                                    + "<h1 style='color:white'>BOOKING CONFIRMED</h1>"
                                    + "<br>"
                                    + "<p style='color:white;font-size:18px'>"
                                    + "Reservation ID: "
                                    + reservation.reservationId
                                    + "<br><br>"
                                    + "Room Number: "
                                    + selectedRoom.roomNumber
                                    + "</p></center></html>");

            successPanel.add(successLabel);

            contentPanel.add(
                    successPanel,
                    BorderLayout.CENTER);

            contentPanel.revalidate();

            contentPanel.repaint();
        });

        formBox.add(heading);

        formBox.add(Box.createVerticalStrut(30));

        formBox.add(nameLabel);

        formBox.add(Box.createVerticalStrut(10));

        formBox.add(nameField);

        formBox.add(Box.createVerticalStrut(20));

        formBox.add(phoneLabel);

        formBox.add(Box.createVerticalStrut(10));

        formBox.add(phoneField);

        formBox.add(Box.createVerticalStrut(30));

        formBox.add(confirmBtn);

        formPanel.add(formBox);

        contentPanel.add(
                formPanel,
                BorderLayout.CENTER);

        contentPanel.revalidate();

        contentPanel.repaint();
    }
}