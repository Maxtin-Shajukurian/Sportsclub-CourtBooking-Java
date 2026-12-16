package club;

public final class PremiumMember extends Member {
    private final int loyaltyPoints;

    public PremiumMember(String memberId, String name, int loyaltyPoints) {
        super(memberId, name);
        this.loyaltyPoints = loyaltyPoints;
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    @Override
    public double getDiscountRate() {
        return 0.20; // 20% discount
    }

    @Override
    public String describe() {
        return "[Premium] " + super.describe() + " | Points: " + loyaltyPoints + " (20% discount)";
    }
}