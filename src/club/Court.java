package club;

// Sealed interface permitting specific court types
public sealed interface Court permits SinglesCourt, DoublesCourt {
    String code();
    String sport();
    double hourlyRate();
}