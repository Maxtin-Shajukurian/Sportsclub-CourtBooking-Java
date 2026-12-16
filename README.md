# TUS Sports Club & Court Booking System

A Java console application that manages court bookings, member discount tiers, booking policies,
equipment add-ons and fee calculation. Built for OOP1 Assignment 2026_27.

## Requirements

- **JDK 27** (Java 27, released 15 Sept 2026). `javac -version` and `java -version` must both report 27.
- The Java 26/27 feature used here, **primitive types in patterns, `instanceof` and `switch`
  (JEP 530 / JEP 532)**, is a *preview* feature. It is switched off by default, so both the compiler
  and the runtime need `--enable-preview`.

## Build and run

Windows (PowerShell), from this folder:

    .\build-and-run.ps1

macOS / Linux:

    ./build-and-run.sh

Or by hand:

    javac --enable-preview --release 27 -d out src/club/*.java
    java --enable-preview -cp out club.Main

(On Windows use `src\club\*.java`.) `javac` prints a note that the code uses preview features; that is expected.
The classes in `out/` are compiled for Java 27 with preview features, so they only run on JDK 27
with `--enable-preview`.

## Where each required feature lives

| Story | Feature | File(s) |
| --- | --- | --- |
| US-01 | Classes, `this()` / `this`, overloading, varargs, `var` | `Member`, `BookingService` |
| US-02 | Encapsulation, interfaces, inheritance, overriding, polymorphism, `super()` / `super` | `Member`, `StandardMember`, `PremiumMember`, `Billable` |
| US-03 | Checked and unchecked exceptions | `BookingException`, `BookingRuntimeException`, `BookingService` |
| US-04 | Enums, arrays, `String` / `StringBuilder` / `ArrayList`, Date API | `BookingStatus`, `Main`, `BookingService` |
| US-05 | Call-by-value, defensive copying | `BookingService`, `BookingPolicy`, `Booking` |
| US-06 | `private`, `default`, `static` interface methods | `Billable` |
| US-07 | Records, custom immutable type | `Booking`, `SinglesCourt`, `DoublesCourt`, `BookingPolicy` |
| US-08 | Lambdas (`Predicate`), effectively final, method references | `BookingService` |
| US-09 | `switch` expressions, pattern matching | `BookingService` |
| US-10 | Sealed classes and interfaces | `Member`, `Court` |
| US-11 | Java 26/27: primitive type patterns (JEP 530 / 532) | `Java27FeatureShowcase` |

Each section of the program output is tagged with the story numbers it demonstrates.
