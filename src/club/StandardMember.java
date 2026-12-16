package club;

public final class StandardMember extends Member {
    public StandardMember(String memberId, String name) {
        super(memberId, name); // Calls superclass constructor
    }

    // One-argument constructor for walk-in guests.
    // super(memberId) calls Member(String), which then chains to this(memberId, "Guest Member").
    public StandardMember(String memberId) {
        super(memberId);
    }

    @Override
    public double getDiscountRate() {
        return 0.05; // 5% discount
    }

    @Override
    public String describe() {
        // Calls superclass method via super.describe()
        return "[Standard] " + super.describe() + " (5% discount)";
    }
}
