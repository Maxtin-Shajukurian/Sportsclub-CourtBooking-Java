package club;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TUS SPORTS CLUB & COURT BOOKING SYSTEM ===\n");

        // US-05 / US-07: Custom immutable class + defensive copying
        int[] durations = {30, 60, 90};
        var policy = new BookingPolicy("Autumn-Winter 2026", LocalDate.of(2026, 9, 1), durations);
        durations[0] = 999; // Mutating the original array does NOT affect the policy!
        System.out.println("[US-05, US-07] Immutable policy + defensive copy:");
        System.out.println("   " + policy);
        System.out.println("   Original array mutated to: " + Arrays.toString(durations));

        // US-01 / US-02 / US-04: this()/super() chaining, inheritance, polymorphism, arrays
        Member m1 = new StandardMember("M01", "Alex Murphy");
        Member m2 = new PremiumMember("M02", "Maxtin Kurian", 650);
        Member guest = new StandardMember("M03"); // StandardMember -> super(id) -> Member -> this(id, "Guest Member")
        Member[] members = {m1, m2, guest}; // Array usage
        System.out.println("\n[US-01, US-02, US-04] Members (this()/super() chain, polymorphism, array):");
        for (Member m : members) {
            System.out.println("   " + m.describe());
        }

        // US-09 / US-10: Sealed interface + records + pattern matching switch
        Court c1 = new SinglesCourt("C-BAD1", "Badminton", 20.0, true);
        Court c2 = new DoublesCourt("C-TEN2", "Tennis", 32.0, 4);
        var service = new BookingService(policy);

        System.out.println("\n[US-09, US-10] Sealed types + pattern-matching switch:");
        System.out.println("   " + service.getCourtSetupInstructions(c1));
        System.out.println("   " + service.getCourtSetupInstructions(c2));
        System.out.println("   " + service.getMemberPerkSummary(m2));
        System.out.println("   " + service.getMemberPerkSummary(m1));

        // US-06: private / default / static interface methods
        System.out.println("\n[US-06] Billable interface (default + private + static methods):");
        System.out.println("   Raw fee, C-BAD1 60 mins:           " + Billable.formatEuro(service.calculateRawFee(c1, 60)));
        System.out.println("   Final fee for Alex (default):      " + Billable.formatEuro(service.calculateFinalFee(c1, 60, m1)));
        System.out.println("   Final fee for Maxtin (default):    " + Billable.formatEuro(service.calculateFinalFee(c2, 90, m2)));

        // US-01 / US-03 / US-04: Overloading, varargs, Date API, checked & unchecked exceptions
        System.out.println("\n[US-01, US-03, US-04] Overloading, varargs, Date API + exceptions:");
        try {
            service.createBooking(m1, c1, LocalDateTime.of(2026, 11, 28, 18, 0), 60);
            service.createBooking(m2, c2, LocalDateTime.of(2026, 11, 29, 10, 30), 90, "2 Rackets", "Shuttle Tube");
            System.out.println("   Two valid bookings created successfully.");

            // Checked exception #1: duration not allowed by the policy
            service.createBooking(m1, c1, LocalDateTime.of(2026, 11, 30, 14, 0), 45);
        } catch (BookingException e) {
            System.out.println("   Caught Checked Exception -> " + e.getMessage());
        }

        try {
            // Checked exception #2: overlaps BK-101 on the same court (18:30 is inside 18:00-19:00)
            service.createBooking(m2, c1, LocalDateTime.of(2026, 11, 28, 18, 30), 60);
        } catch (BookingException e) {
            System.out.println("   Caught Checked Exception -> " + e.getMessage());
        }

        try {
            // Unchecked exception (BookingRuntimeException)
            m1.setName("");
        } catch (BookingRuntimeException e) {
            System.out.println("   Caught Unchecked Exception -> " + e.getMessage());
        }

        // US-05: Call-by-value
        int mins = 60;
        var note = new StringBuilder("Booking #101");
        service.demonstrateCallByValue(mins, note);
        System.out.println("\n[US-05] Call-by-value:");
        System.out.println("   Primitive int after method call (unchanged): " + mins);
        System.out.println("   StringBuilder after method call (mutated): " + note);

        // US-08: Lambdas (Predicate), effectively final & method references
        System.out.println("\n[US-08] Lambdas & method references:");
        var expensiveBookings = service.filterBookingsByMinFee(20.0);
        System.out.println("   Bookings >= EUR 20.00 (Predicate lambda): " + expensiveBookings.size());
        System.out.println("   Confirmed bookings (Booking::isConfirmed): " + service.countConfirmedBookings());
        System.out.println("   Confirmed fees (Booking::fee, Billable::formatEuro): " + service.listConfirmedFees());

        // US-04 / US-07: Enum status + immutable record (cancelling builds a new Booking)
        System.out.println("\n[US-04, US-07] Enum status + immutable record:");
        try {
            service.cancelBooking("BK-101");
            System.out.println("   BK-101 cancelled. Confirmed bookings now: " + service.countConfirmedBookings());
        } catch (BookingException e) {
            System.out.println("   Caught Checked Exception -> " + e.getMessage());
        }

        // US-11: Java 26/27 feature showcase (JEP 530 / JEP 532: Primitive Patterns)
        System.out.println("\n[US-11] Java 26/27 primitive patterns (JEP 530/532):");
        System.out.println("   " + Java27FeatureShowcase.checkBayNumberFitsByte(12));
        System.out.println("   " + Java27FeatureShowcase.checkBayNumberFitsByte(250));
        System.out.println("   " + Java27FeatureShowcase.classifyDurationTier(90));

        // Final formatted summary report
        System.out.println("\n" + service.buildSummaryReport());
    }
}
