# Cinema Ticket Booking System (CLI)

A console-based Cinema Ticket Booking System built in pure Java using Object-Oriented Programming principles, defensive validation, and fixed-size arrays (no Java Collections / `ArrayList`).

## Features

- **Movie & Show Management:** Add movies with genre/rating validation, schedule shows, and enforce referential integrity (shows can only be added for movies registered in the cinema).
- **Seat Management & Pricing:** Supports three seat tiers via `SeatType`:
  - `REGULAR` — ₹150
  - `PREMIUM` — ₹250
  - `RECLINER` — ₹500
- **Atomic Two-Pass Booking:** Validates every requested seat (existence, availability, and duplicate detection) before mutating any seat state, preventing partial bookings.
- **Pluggable Discount Strategy:** Uses a `@FunctionalInterface` (`Discount`) with `PercentageDiscount` and `FlatDiscount` implementations, plus strict bounds validation on discounted totals.
- **Payment Workflow & Rollback:** Simulates payment success/failure. Failed or aborted payments automatically cancel the booking and immediately release all reserved seats.
- **Interactive CLI:** Menu-driven console interface with pre-seeded sample data and safe input parsing.

## Project Architecture

14 files organized around strict encapsulation and fixed-capacity array storage:

| File | Responsibility |
| :--- | :--- |
| `Main.java` | Interactive CLI menu, input validation, and session storage |
| `Cinema.java` | Top-level catalog managing `Movie[]`, `Show[]`, queries, and revenue |
| `Movie.java` | Immutable movie metadata with validated mutable rating (`0–10`) |
| `Genre.java` | Enum (`ACTION`, `COMEDY`, `DRAMA`, `SCI_FI`, `THRILLER`, `ROMANCE`, `ANIMATION`) |
| `Show.java` | Links a `Movie`, showtime, and fixed-capacity `Seat[]` map |
| `Seat.java` | Tracks seat number, `SeatType`, and booking state |
| `SeatType.java` | Enum defining seat tiers and ticket prices |
| `Booking.java` | Atomic multi-seat reservation, discount application, and status transitions |
| `BookingStatus.java` | Enum (`PENDING`, `CONFIRMED`, `CANCELLED`) |
| `Discount.java` | Functional interface for pricing strategies |
| `PercentageDiscount.java` | Applies percentage discounts (`0–100%`) |
| `FlatDiscount.java` | Applies flat amount discounts (floored at `0`) |
| `Payment.java` | Single-use payment processor linked to a `PENDING` booking |
| `PaymentStatus.java` | Enum (`PENDING`, `SUCCESS`, `FAILED`) |

## Getting Started

### Prerequisites
- Java JDK 17 or higher

### Run from Terminal

```bash
git clone [https://github.com/sidddev006/cinema-ticket-booking-system.git](https://github.com/sidddev006/cinema-ticket-booking-system.git)
cd cinema-ticket-booking-system
javac -d out src/*.java
java -cp out Main
```

### Run from IntelliJ IDEA
1. Open the project folder in IntelliJ IDEA.
2. Open `src/Main.java` and click **Run**.

## CLI Menu Options

```text
1.  View All Movies
2.  View All Shows
3.  Find Shows by Movie ID
4.  View Seat Map for a Show
5.  Book Tickets
6.  View All Bookings
7.  Cancel a Booking
8.  [Admin] Add a Movie
9.  [Admin] Add a Show
10. [Admin] View Total Cinema Revenue
0.  Exit
```

## Design Notes & Known Limitations

- **Zero Collections:** All internal storage (`Movie[]`, `Show[]`, `Seat[]`, `Booking[]`, `Payment[]`) uses fixed-size arrays with explicit counter variables and defensive `Arrays.copyOf` getters.
- **Revenue Accounting (v1):** `Show.calculateRevenue()` currently aggregates booked seat face values rather than post-discount `SUCCESS` payment totals.
