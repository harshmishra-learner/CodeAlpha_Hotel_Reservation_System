import java.util.*;

public class Hotel {

    private final List<Room> rooms = new ArrayList<>();

    public Hotel() {

        rooms.add(new Room(101, "Standard", 100));
        rooms.add(new Room(102, "Standard", 100));

        rooms.add(new Room(201, "Deluxe", 200));
        rooms.add(new Room(202, "Deluxe", 200));

        rooms.add(new Room(301, "Suite", 350));
    }

    public void searchRooms(String category) {

        System.out.println("\nAvailable " + category + " Rooms:");

        for (Room room : rooms) {
            if (room.getCategory().equalsIgnoreCase(category) && room.isAvailable()) {
                System.out.println(room);
            }
        }
    }

    public Room getRoom(int roomNumber) {

        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }

        return null;
    }

    public void displayAllRooms() {

        System.out.println("\nAll Rooms:");

        for (Room room : rooms) {
            System.out.println(room);
        }
    }
}
