package club;

public interface Billable {
    double calculateRawFee(Court court, int durationMinutes);

    // Default interface method calling a private helper method
    default double calculateFinalFee(Court court, int durationMinutes, Member member) {
        double raw = calculateRawFee(court, durationMinutes);
        return applyDiscount(raw, member.getDiscountRate());
    }

    // Private interface helper method (encapsulates shared logic inside interface)
    private double applyDiscount(double amount, double discountRate) {
        double discounted = amount * (1.0 - discountRate);
        return Math.round(discounted * 100.0) / 100.0;
    }

    // Static interface utility method
    static String formatEuro(double amount) {
        return String.format("EUR %.2f", amount);
    }
}