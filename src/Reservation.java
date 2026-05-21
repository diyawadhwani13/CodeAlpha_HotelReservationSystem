public class Reservation {

    static int counter = 1;

    int reservationId;
    Customer customer;
    Room room;

    public Reservation(Customer customer, Room room) {
        this.reservationId = counter++;
        this.customer = customer;
        this.room = room;
    }

    public void displayReservation() {
        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Customer Name: " + customer.name);
        System.out.println("Room Number: " + room.roomNumber);
        System.out.println("---------------------------");
    }
}