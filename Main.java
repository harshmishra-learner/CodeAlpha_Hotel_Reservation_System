import java.util.*;

public class Main {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            Hotel hotel = new Hotel();

            while (true) {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Search Room by Category");
            System.out.println("3. Book Room");
            System.out.println("4. Cancel Booking");
            System.out.println("5. View Bookings");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1 -> hotel.displayAllRooms();

                case 2 -> {
                    System.out.print("Enter Category (Standard/Deluxe/Suite): ");
                    String category = sc.next();
                    hotel.searchRooms(category);
                }

                case 3 -> {
                    System.out.print("Enter Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();

                    System.out.print("Enter Room Number: ");
                    int roomNo = sc.nextInt();

                    Room room = hotel.getRoom(roomNo);

                    if (room != null && room.isAvailable()) {

                        double price = room.getPrice();

                        System.out.println("Room Price: $" + price);
                        System.out.println("Processing Payment...");

                        System.out.println("Payment Successful!");

                        room.setAvailable(false);

                        Booking booking = new Booking(
                                name,
                                room.getRoomNumber(),
                                room.getCategory(),
                                price
                        );

                        FileManager.saveBooking(booking);

                        System.out.println("Room Booked Successfully!");

                    } else {
                        System.out.println("Room not available!");
                    }
                }

                case 4 -> {
                    System.out.println("Cancellation feature simulated.");
                    System.out.println("Contact hotel desk for cancellation.");
                }

                case 5 -> {
                    System.out.println("\nBooking Details:");

                    List<String> bookings = FileManager.loadBookings();

                    for (String b : bookings) {
                        System.out.println(b);
                    }
                }

                case 6 -> {
                    System.out.println("Thank you!");
                    System.exit(0);
                }
            }
        }
        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
        }
    }
}