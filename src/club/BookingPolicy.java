package club;

import java.time.LocalDate;
import java.util.Arrays;

// Custom immutable class: final class, private final fields, no setters, defensive copies
public final class BookingPolicy {
    private final String policyName;
    private final LocalDate effectiveFrom; // LocalDate is immutable
    private final int[] allowedDurationsMinutes; // Mutable array -> requires defensive copy

    public BookingPolicy(String policyName, LocalDate effectiveFrom, int[] allowedDurationsMinutes) {
        if (policyName == null || policyName.isBlank()) {
            throw new IllegalArgumentException("Policy name cannot be blank");
        }
        this.policyName = policyName;
        this.effectiveFrom = effectiveFrom;
        // Defensive copy on input so external modifications cannot mutate internal state
        this.allowedDurationsMinutes = Arrays.copyOf(allowedDurationsMinutes, allowedDurationsMinutes.length);
    }

    public String getPolicyName() {
        return policyName;
    }

    public LocalDate getEffectiveFrom() {
        return effectiveFrom;
    }

    public int[] getAllowedDurationsMinutes() {
        // Defensive copy on output so callers cannot mutate the internal array
        return Arrays.copyOf(allowedDurationsMinutes, allowedDurationsMinutes.length);
    }

    @Override
    public String toString() {
        return "BookingPolicy{name='" + policyName + "', effectiveFrom=" + effectiveFrom
                + ", durations=" + Arrays.toString(allowedDurationsMinutes) + "}";
    }
}