package club;

/**
 * Showcases Java 26 (JEP 530 - 4th Preview) / Java 27 (JEP 532 - 5th Preview):
 * Primitive Types in Patterns, instanceof, and switch.
 *
 * Requires compiling and running with: --enable-preview
 */
public class Java27FeatureShowcase {

    // Primitive type pattern in instanceof: safely checks if an int fits into a byte without data loss
    public static String checkBayNumberFitsByte(int rawBayId) {
        if (rawBayId instanceof byte compactBayId) {
            return "Bay ID " + rawBayId + " fits safely in a byte (" + compactBayId + ").";
        }
        return "Bay ID " + rawBayId + " exceeds byte range (-128..127); keeping as int.";
    }

    // Primitive type pattern with switch expression and guarded patterns
    public static String classifyDurationTier(int minutes) {
        return switch (minutes) {
            case 30 -> "Express Sprint Session (30 mins)";
            case 60 -> "Standard Match Session (60 mins)";
            case int m when m > 60 && m <= 120 -> "Extended Training Session (" + m + " mins)";
            case int m -> "Custom/Unsupported Duration (" + m + " mins)";
        };
    }
}