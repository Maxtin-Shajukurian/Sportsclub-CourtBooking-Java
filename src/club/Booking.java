package club;

import java.time.LocalDateTime;
import java.util.List;

// Record with compact constructor and defensive copying via List.copyOf
public record Booking(
        String bookingId,
        String memberName,
        String courtCode,
        LocalDateTime startTime,
        int durationMinutes,
        double fee,
        BookingStatus status,
        List<String> equipmentList
) {
    public Booking {
        if (durationMinutes <= 0) {
            throw new BookingRuntimeException("Duration must be greater than zero.");
        }
        // Defensive copy creating an unmodifiable list
        equipmentList = (equipmentList == null) ? List.of() : List.copyOf(equipmentList);
    }

    public boolean isConfirmed() {
        return this.status == BookingStatus.CONFIRMED;
    }

    // Records are immutable, so "changing" a booking means building a modified copy.
    public Booking withStatus(BookingStatus newStatus) {
        return new Booking(bookingId, memberName, courtCode, startTime, durationMinutes, fee, newStatus, equipmentList);
    }
}
