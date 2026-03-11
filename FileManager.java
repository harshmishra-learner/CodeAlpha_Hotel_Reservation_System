import java.io.*;
import java.util.*;

public class FileManager {

    private static final String FILE_NAME = "bookings.txt";

    public static void saveBooking(Booking booking) {

        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(fw)) {

            bw.write(booking.getCustomerName() + "," +
                    booking.getRoomNumber() + "," +
                    booking.getCategory() + "," +
                    booking.getAmountPaid());
            bw.newLine();

        } catch (IOException e) {
            System.out.println("Error saving booking.");
        }
    }

    public static List<String> loadBookings() {

        List<String> bookings = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;
            while ((line = br.readLine()) != null) {
                bookings.add(line);
            }

        } catch (IOException e) {
            System.out.println("No bookings found.");
        }

        return bookings;
    }
}