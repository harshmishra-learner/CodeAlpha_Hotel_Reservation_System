public class Booking {

    private final String customerName;
    private final int roomNumber;
    private final String category;
    private final double amountPaid;

    public Booking(String customerName, int roomNumber, String category, double amountPaid) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.category = category;
        this.amountPaid = amountPaid;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getCategory() {
        return category;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    @Override
    public String toString() {
        return "Customer: " + customerName +
                " | Room: " + roomNumber +
                " | Category: " + category +
                " | Paid: $" + amountPaid;
    }
}
