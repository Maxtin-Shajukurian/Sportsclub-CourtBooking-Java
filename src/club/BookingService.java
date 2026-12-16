package club;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class BookingService implements Billable {
    private final List<Booking> bookings = new ArrayList<>();
    private final BookingPolicy policy;

    public BookingService(BookingPolicy policy) {
        this.policy = policy;
    }

    @Override
    public double calculateRawFee(Court court, int durationMinutes) {
        return (court.hourlyRate() / 60.0) * durationMinutes;
    }

    // Method Overloading #1: standard booking without extra equipment
    public Booking createBooking(Member member, Court court, LocalDateTime start, int durationMinutes)
            throws BookingException {
        return createBooking(member, court, start, durationMinutes, new String[0]);
    }

    // Method Overloading #2 with varargs: booking with optional equipment items
    public Booking createBooking(Member member, Court court, LocalDateTime start, int durationMinutes, String... equipment)
            throws BookingException {
        validateDuration(durationMinutes);
        checkCourtIsFree(court, start, durationMinutes);

        // LVTI (var) used for local variables
        var fee = calculateFinalFee(court, durationMinutes, member);
        var id = "BK-" + (bookings.size() + 101);
        var equipmentList = List.of(equipment);

        var booking = new Booking(
                id,
                member.getName(),
                court.code(),
                start,
                durationMinutes,
                fee,
                BookingStatus.CONFIRMED,
                equipmentList
        );
        bookings.add(booking);
        return booking;
    }

    private void validateDuration(int durationMinutes) throws BookingException {
        for (int allowed : policy.getAllowedDurationsMinutes()) {
            if (allowed == durationMinutes) {
                return;
            }
        }
        // Throws checked BookingException
        throw new BookingException("Invalid duration: " + durationMinutes + " mins. Not allowed by policy.");
    }

    // Date API: reject a booking that overlaps a confirmed booking on the same court
    private void checkCourtIsFree(Court court, LocalDateTime start, int durationMinutes) throws BookingException {
        var end = start.plusMinutes(durationMinutes);
        for (var existing : bookings) {
            var existingEnd = existing.startTime().plusMinutes(existing.durationMinutes());
            boolean overlaps = start.isBefore(existingEnd) && end.isAfter(existing.startTime());
            if (existing.courtCode().equals(court.code()) && existing.isConfirmed() && overlaps) {
                throw new BookingException("Court " + court.code() + " is already booked from "
                        + existing.startTime().toLocalTime() + " to " + existingEnd.toLocalTime() + ".");
            }
        }
    }

    // Booking is an immutable record, so cancelling replaces it with a copy that has a new status
    public void cancelBooking(String bookingId) throws BookingException {
        for (int i = 0; i < bookings.size(); i++) {
            if (bookings.get(i).bookingId().equals(bookingId)) {
                bookings.set(i, bookings.get(i).withStatus(BookingStatus.CANCELLED));
                return;
            }
        }
        throw new BookingException("No booking found with id " + bookingId);
    }

    // Demonstrates Java Call-by-Value semantics
    public void demonstrateCallByValue(int primitiveMinutes, StringBuilder noteBuilder) {
        primitiveMinutes = 999; // Reassigns local copy only; caller's int is unchanged
        noteBuilder.append(" [Verified by Service]"); // Mutates object via copied reference
    }

    // Lambdas (Predicate) + Effectively Final variable
    public List<Booking> filterBookingsByMinFee(double minFeeThreshold) {
        // minFeeThreshold is effectively final: it is never reassigned after the method starts,
        // so the lambda is allowed to capture it. If we added "minFeeThreshold = 25.0;" anywhere
        // in this method, javac would reject the lambda ("local variables referenced from a
        // lambda expression must be final or effectively final").
        Predicate<Booking> highValueFilter = b -> b.fee() >= minFeeThreshold;

        var result = new ArrayList<Booking>();
        for (var b : bookings) {
            if (highValueFilter.test(b)) {
                result.add(b);
            }
        }
        return result;
    }

    // Method reference example (Booking::isConfirmed)
    public long countConfirmedBookings() {
        return bookings.stream()
                .filter(Booking::isConfirmed)
                .count();
    }

    // More method-reference kinds: Booking::fee (instance method of a type) and Billable::formatEuro (static method)
    public List<String> listConfirmedFees() {
        return bookings.stream()
                .filter(Booking::isConfirmed)
                .map(Booking::fee)
                .map(Billable::formatEuro)
                .toList();
    }

    // Switch expression with Pattern Matching over sealed Court interface
    public String getCourtSetupInstructions(Court court) {
        return switch (court) {
            case SinglesCourt(var code, var sport, var rate, var indoor) ->
                    code + " (" + sport + " Singles): Set single-line boundary. Indoor=" + indoor;
            case DoublesCourt(var code, var sport, var rate, var maxPlayers) ->
                    code + " (" + sport + " Doubles): Expand tramlines for " + maxPlayers + " players.";
        };
    }

    // Switch expression with Pattern Matching over sealed Member class
    public String getMemberPerkSummary(Member member) {
        return switch (member) {
            case PremiumMember pm when pm.getLoyaltyPoints() >= 500 ->
                    pm.getName() + " qualifies for VIP lounge + free shuttlecocks!";
            case PremiumMember pm ->
                    pm.getName() + " gets 20% court discount.";
            case StandardMember sm ->
                    sm.getName() + " gets 5% court discount.";
        };
    }

    // Builds formatted summary report using StringBuilder and Date API
    public String buildSummaryReport() {
        var sb = new StringBuilder();
        var fmt = DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm");
        sb.append("=== BOOKING SUMMARY REPORT ===\n");
        for (var b : bookings) {
            sb.append(b.bookingId())
              .append(" | ").append(b.memberName())
              .append(" | Court: ").append(b.courtCode())
              .append(" | Start: ").append(b.startTime().format(fmt))
              .append(" | ").append(b.durationMinutes()).append("m")
              .append(" | Fee: ").append(Billable.formatEuro(b.fee()))
              .append(" | Status: ").append(b.status().getLabel())
              .append(" | Gear: ").append(b.equipmentList())
              .append("\n");
        }
        return sb.toString();
    }
}
