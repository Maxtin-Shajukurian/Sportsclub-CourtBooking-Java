package club;

// Sealed class permitting only StandardMember and PremiumMember
public sealed abstract class Member permits StandardMember, PremiumMember {
    private final String memberId;
    private String name;

    // Constructor chaining with this(...)
    public Member(String memberId) {
        this(memberId, "Guest Member");
    }

    // Using 'this' to distinguish fields from parameters
    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new BookingRuntimeException("Member name cannot be empty.");
        }
        this.name = name;
    }

    public abstract double getDiscountRate();

    public String describe() {
        return memberId + " - " + name;
    }
}