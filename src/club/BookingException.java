package club;

// Checked exception: must be declared or caught
public class BookingException extends Exception {
    public BookingException(String message) {
        super(message);
    }
}