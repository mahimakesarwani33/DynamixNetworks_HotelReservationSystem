import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

// ---------- DATA CLASSES ----------
class Room {
    int roomNumber;
    String type;
    double pricePerNight;
    boolean isAvailable;

    Room(int roomNumber, String type, double pricePerNight) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.pricePerNight = pricePerNight;
        this.isAvailable = true;
    }

    @Override
    public String toString() {
        return String.format("Room %d | %-8s | $%.2f/night | %s",
                roomNumber, type, pricePerNight,
                isAvailable ? "Available" : "Booked");
    }
}

class Customer {
    int id;
    String name;
    String phone;

    Customer(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    @Override
    public String toString() {
        return String.format("Customer ID: %d | Name: %s | Phone: %s",
                id, name, phone);
    }
}

class Reservation {
    int reservationId;
    Room room;
    Customer customer;
    LocalDate checkIn;
    LocalDate checkOut;

    Reservation(int reservationId, Room room, Customer customer,
                LocalDate checkIn, LocalDate checkOut) {
        this.reservationId = reservationId;
        this.room = room;
        this.customer = customer;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    @Override
    public String toString() {
        return String.format("Reservation ID: %d | Room: %d | Customer: %s | %s to %s",
                reservationId, room.roomNumber, customer.name,
                checkIn, checkOut);
    }
}

// ---------- MAIN SYSTEM ----------
public class HotelReservationSystem {

    private List<Room> rooms = new ArrayList<Room>();
    private List<Customer> customers = new ArrayList<Customer>();
    private List<Reservation> reservations = new ArrayList<Reservation>();

    private int nextCustomerId = 1;
    private int nextReservationId = 1;

    private Scanner scanner = new Scanner(System.in);
    private final String ADMIN_PASSWORD = "admin123"; // simple demo password

    public static void main(String[] args) {
        HotelReservationSystem system = new HotelReservationSystem();
        system.seedSampleData();
        system.run();
    }

    private void run() {
        while (true) {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View available rooms");
            System.out.println("2. Book a room");
            System.out.println("3. Cancel reservation");
            System.out.println("4. Manage customers");
            System.out.println("5. Admin panel (rooms management)");
            System.out.println("6. Generate booking reports");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    viewAvailableRooms();
                    break;
                case 2:
                    bookRoom();
                    break;
                case 3:
                    cancelReservation();
                    break;
                case 4:
                    manageCustomers();
                    break;
                case 5:
                    adminPanel();
                    break;
                case 6:
                    generateReports();
                    break;
                case 7:
                    System.out.println("Exiting system. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // ---------- INITIAL DATA ----------
    private void seedSampleData() {
        rooms.add(new Room(101, "Single", 50.0));
        rooms.add(new Room(102, "Single", 55.0));
        rooms.add(new Room(201, "Double", 80.0));
        rooms.add(new Room(202, "Double", 85.0));
        rooms.add(new Room(301, "Suite", 150.0));
    }

    // ---------- USER FEATURES ----------
    private void viewAvailableRooms() {
        System.out.println("\n--- AVAILABLE ROOMS ---");
        boolean any = false;
        for (Room room : rooms) {
            if (room.isAvailable) {
                System.out.println(room);
                any = true;
            }
        }
        if (!any) {
            System.out.println("No rooms available at the moment.");
        }
    }

    private void bookRoom() {
        System.out.println("\n--- BOOK A ROOM ---");
        viewAvailableRooms();

        System.out.print("Enter room number to book: ");
        int roomNumber = readInt();

        Room room = findRoomByNumber(roomNumber);
        if (room == null) {
            System.out.println("Room not found.");
            return;
        }
        if (!room.isAvailable) {
            System.out.println("Room is already booked.");
            return;
        }

        System.out.print("Enter customer name: ");
        String name = scanner.nextLine();
        System.out.print("Enter customer phone: ");
        String phone = scanner.nextLine();

        LocalDate checkIn = readDate("Enter check-in date (YYYY-MM-DD): ");
        LocalDate checkOut = readDate("Enter check-out date (YYYY-MM-DD): ");

        if (checkOut.isBefore(checkIn) || checkOut.isEqual(checkIn)) {
            System.out.println("Check-out date must be after check-in date.");
            return;
        }

        Customer customer = new Customer(nextCustomerId++, name, phone);
        customers.add(customer);

        Reservation reservation = new Reservation(
                nextReservationId++, room, customer, checkIn, checkOut);
        reservations.add(reservation);

        room.isAvailable = false;

        System.out.println("Room booked successfully!");
        System.out.println(reservation);
    }

    private void cancelReservation() {
        System.out.println("\n--- CANCEL RESERVATION ---");
        if (reservations.isEmpty()) {
            System.out.println("No reservations to cancel.");
            return;
        }

        listReservations();
        System.out.print("Enter Reservation ID to cancel: ");
        int id = readInt();

        Reservation toRemove = null;
        for (Reservation r : reservations) {
            if (r.reservationId == id) {
                toRemove = r;
                break;
            }
        }

        if (toRemove == null) {
            System.out.println("Reservation not found.");
            return;
        }

        toRemove.room.isAvailable = true; // free the room
        reservations.remove(toRemove);

        System.out.println("Reservation cancelled successfully.");
    }

    // ---------- CUSTOMER MANAGEMENT ----------
    private void manageCustomers() {
        while (true) {
            System.out.println("\n--- CUSTOMER MANAGEMENT ---");
            System.out.println("1. View all customers");
            System.out.println("2. Update customer phone");
            System.out.println("3. Back to main menu");
            System.out.print("Choose an option: ");

            int choice = readInt();
            switch (choice) {
                case 1:
                    viewAllCustomers();
                    break;
                case 2:
                    updateCustomerPhone();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void viewAllCustomers() {
        System.out.println("\n--- CUSTOMERS ---");
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }
        for (Customer c : customers) {
            System.out.println(c);
        }
    }

    private void updateCustomerPhone() {
        if (customers.isEmpty()) {
            System.out.println("No customers to update.");
            return;
        }

        viewAllCustomers();
        System.out.print("Enter Customer ID to update: ");
        int id = readInt();

        Customer found = null;
        for (Customer c : customers) {
            if (c.id == id) {
                found = c;
                break;
            }
        }

        if (found == null) {
            System.out.println("Customer not found.");
            return;
        }

        System.out.print("Enter new phone number: ");
        String phone = scanner.nextLine();
        found.phone = phone;
        System.out.println("Customer phone updated.");
    }

    // ---------- ADMIN PANEL ----------
    private void adminPanel() {
        System.out.print("\nEnter admin password: ");
        String pass = scanner.nextLine();
        if (!ADMIN_PASSWORD.equals(pass)) {
            System.out.println("Incorrect password.");
            return;
        }

        while (true) {
            System.out.println("\n--- ADMIN PANEL ---");
            System.out.println("1. Add room");
            System.out.println("2. Remove room");
            System.out.println("3. View all rooms");
            System.out.println("4. Back to main menu");
            System.out.print("Choose an option: ");

            int choice = readInt();
            switch (choice) {
                case 1:
                    addRoom();
                    break;
                case 2:
                    removeRoom();
                    break;
                case 3:
                    viewAllRooms();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void addRoom() {
        System.out.print("Enter new room number: ");
        int number = readInt();

        if (findRoomByNumber(number) != null) {
            System.out.println("Room with this number already exists.");
            return;
        }

        System.out.print("Enter room type (Single/Double/Suite): ");
        String type = scanner.nextLine();
        System.out.print("Enter price per night: ");
        double price = readDouble();

        rooms.add(new Room(number, type, price));
        System.out.println("Room added successfully.");
    }

    private void removeRoom() {
        System.out.print("Enter room number to remove: ");
        int number = readInt();

        Room room = findRoomByNumber(number);
        if (room == null) {
            System.out.println("Room not found.");
            return;
        }

        if (!room.isAvailable) {
            System.out.println("Room is currently booked. Cannot remove.");
            return;
        }

        rooms.remove(room);
        System.out.println("Room removed successfully.");
    }

    private void viewAllRooms() {
        System.out.println("\n--- ALL ROOMS ---");
        if (rooms.isEmpty()) {
            System.out.println("No rooms defined.");
            return;
        }
        for (Room r : rooms) {
            System.out.println(r);
        }
    }

    // ---------- REPORTS ----------
    private void generateReports() {
        System.out.println("\n--- BOOKING REPORT ---");
        int totalRooms = rooms.size();
        int available = 0;
        for (Room r : rooms) {
            if (r.isAvailable) {
                available++;
            }
        }
        int booked = totalRooms - available;

        System.out.println("Total rooms: " + totalRooms);
        System.out.println("Available rooms: " + available);
        System.out.println("Booked rooms: " + booked);
        System.out.println("Total reservations: " + reservations.size());

        if (!reservations.isEmpty()) {
            System.out.println("\nCurrent reservations:");
            listReservations();
        }
    }

    private void listReservations() {
        for (Reservation r : reservations) {
            System.out.println(r);
        }
    }

    // ---------- HELPER METHODS ----------
    private Room findRoomByNumber(int roomNumber) {
        for (Room r : rooms) {
            if (r.roomNumber == roomNumber) return r;
        }
        return null;
    }

    private int readInt() {
        while (true) {
            try {
                String line = scanner.nextLine().trim();
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid integer: ");
            }
        }
    }

    private double readDouble() {
        while (true) {
            try {
                String line = scanner.nextLine().trim();
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    private LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return LocalDate.parse(input); // expects YYYY-MM-DD
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Try again (YYYY-MM-DD).");
            }
        }
    }
}