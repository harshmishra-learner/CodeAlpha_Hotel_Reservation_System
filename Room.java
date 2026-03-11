public class Room {

    private final int roomNumber;
    private final String category;
    private boolean isAvailable;
    private final double price;

    public Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.isAvailable = true;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getCategory() {
        return category;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public double getPrice() {
        return price;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    @Override
    public String toString() {
        return "Room No: " + roomNumber +
                " | Category: " + category +
                " | Price: $" + price +
                " | Available: " + isAvailable;
    }
}