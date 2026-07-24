import java.util.ArrayList;
import java.util.Scanner;

class Booking {
    private int bookingId;
    private String customerName;
    private String serviceName;
    private String bookingDate;

    public Booking(int bookingId, String customerName, String serviceName, String bookingDate) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.serviceName = serviceName;
        this.bookingDate = bookingDate;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void displayBooking() {
        System.out.println("--------------------------------");
        System.out.println("Booking ID   : " + bookingId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Service      : " + serviceName);
        System.out.println("Date         : " + bookingDate);
    }
}

public class BookingManagementSystem {

    static ArrayList<Booking> bookings = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== Booking Management System =====");
            System.out.println("1. Add Booking");
            System.out.println("2. View Bookings");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addBooking();
                    break;
                case 2:
                    viewBookings();
                    break;
                case 3:
                    cancelBooking();
                    break;
                case 4:
                    System.out.println("Thank you!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    static void addBooking() {
        System.out.print("Booking ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Customer Name: ");
        String name = scanner.nextLine();

        System.out.print("Service Name: ");
        String service = scanner.nextLine();

        System.out.print("Booking Date: ");
        String date = scanner.nextLine();

        bookings.add(new Booking(id, name, service, date));

        System.out.println("Booking Added Successfully!");
    }

    static void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings available.");
            return;
        }

        for (Booking booking : bookings) {
            booking.displayBooking();
        }
    }

    static void cancelBooking() {
        System.out.print("Enter Booking ID to cancel: ");
        int id = scanner.nextInt();

        boolean found = false;

        for (int i = 0; i < bookings.size(); i++) {
            if (bookings.get(i).getBookingId() == id) {
                bookings.remove(i);
                found = true;
                System.out.println("Booking Cancelled Successfully!");
                break;
            }
        }

        if (!found) {
            System.out.println("Booking ID not found.");
        }
    }
}