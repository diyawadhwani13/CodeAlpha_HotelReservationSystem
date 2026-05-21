import java.util.ArrayList;
import java.util.Scanner;

public class HotelManagement {

    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<Reservation> reservations = new ArrayList<>();

    Scanner sc = new Scanner(System.in);

    public HotelManagement() {

        rooms.add(new Room(101, "Standard", 2000));
        rooms.add(new Room(102, "Deluxe", 4000));
        rooms.add(new Room(103, "Suite", 7000));
    }

    public void viewRooms() {

        System.out.println("\n===== AVAILABLE ROOMS =====");

        for (Room room : rooms) {
            room.displayRoom();
        }
    }

    public void bookRoom() {

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter phone number: ");
        String phone = sc.nextLine();

        System.out.print("Enter room number: ");
        int roomNumber = sc.nextInt();
        sc.nextLine();

        for (Room room : rooms) {

            if (room.roomNumber == roomNumber && !room.isBooked) {

                room.isBooked = true;

                Customer customer = new Customer(name, phone);

                Reservation reservation = new Reservation(customer, room);

                reservations.add(reservation);

                System.out.println("\nRoom booked successfully!");
                reservation.displayReservation();

                return;
            }
        }

        System.out.println("Room not available!");
    }

    public void cancelReservation() {

        System.out.print("Enter Reservation ID: ");
        int id = sc.nextInt();

        for (Reservation reservation : reservations) {

            if (reservation.reservationId == id) {

                reservation.room.isBooked = false;

                reservations.remove(reservation);

                System.out.println("Reservation cancelled successfully!");

                return;
            }
        }

        System.out.println("Reservation not found!");
    }

    public void viewReservations() {

        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }

        for (Reservation reservation : reservations) {
            reservation.displayReservation();
        }
    }
}