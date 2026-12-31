package com.sidddev.cinema;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    private static final int MAX_BOOKINGS = 100;
    private static final int MAX_PAYMENTS = 100;

    private static final Booking[] bookings = new Booking[MAX_BOOKINGS];
    private static int bookingCount = 0;

    private static final Payment[] payments = new Payment[MAX_PAYMENTS];
    private static int paymentCount = 0;

    private static int nextMovieId = 1;
    private static int nextShowId = 101;
    private static int nextBookingId = 1001;
    private static int nextPaymentId = 5001;

    public static void main(String[] args) {
        Cinema cinema = new Cinema("Grand Cineplex", 20, 50);
        seedSampleData(cinema);

        System.out.println("=========================================");
        System.out.println("   Welcome to " + cinema.getName() + " CLI");
        System.out.println("=========================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> {
                    System.out.println("\n--- Movies ---");
                    cinema.displayMovies();
                }
                case 2 -> {
                    System.out.println("\n--- All Shows ---");
                    cinema.displayShows();
                }
                case 3 -> viewShowsForMovie(cinema);
                case 4 -> viewSeatMap(cinema);
                case 5 -> bookTickets(cinema);
                case 6 -> viewBookings();
                case 7 -> cancelBooking();
                case 8 -> addNewMovie(cinema);
                case 9 -> addNewShow(cinema);
                case 10 -> System.out.printf("%nTotal Cinema Revenue: Rs. %.2f%n", cinema.calculateTotalRevenue());
                case 0 -> {
                    System.out.println("Thank you for using " + cinema.getName() + ". Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please select a valid option.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n---------------- MENU ----------------");
        System.out.println("1.  View All Movies");
        System.out.println("2.  View All Shows");
        System.out.println("3.  Find Shows by Movie ID");
        System.out.println("4.  View Seat Map for a Show");
        System.out.println("5.  Book Tickets");
        System.out.println("6.  View All Bookings");
        System.out.println("7.  Cancel a Booking");
        System.out.println("8.  [Admin] Add a Movie");
        System.out.println("9.  [Admin] Add a Show");
        System.out.println("10. [Admin] View Total Cinema Revenue");
        System.out.println("0.  Exit");
        System.out.println("--------------------------------------");
    }

    private static void seedSampleData(Cinema cinema) {
        Movie m1 = new Movie(nextMovieId++, "Dune: Part Two", 166, Genre.SCI_FI, 8.6);
        Movie m2 = new Movie(nextMovieId++, "Prisoners", 153, Genre.THRILLER, 8.2);
        cinema.addMovie(m1);
        cinema.addMovie(m2);

        Show s1 = new Show(nextShowId++, m1, "18:30", 6);
        s1.addSeat(new Seat("A1", SeatType.REGULAR));
        s1.addSeat(new Seat("A2", SeatType.REGULAR));
        s1.addSeat(new Seat("B1", SeatType.PREMIUM));
        s1.addSeat(new Seat("B2", SeatType.PREMIUM));
        s1.addSeat(new Seat("C1", SeatType.RECLINER));
        s1.addSeat(new Seat("C2", SeatType.RECLINER));

        Show s2 = new Show(nextShowId++, m2, "21:00", 4);
        s2.addSeat(new Seat("A1", SeatType.REGULAR));
        s2.addSeat(new Seat("A2", SeatType.REGULAR));
        s2.addSeat(new Seat("B1", SeatType.PREMIUM));
        s2.addSeat(new Seat("C1", SeatType.RECLINER));

        cinema.addShow(s1);
        cinema.addShow(s2);
    }

    private static void viewShowsForMovie(Cinema cinema) {
        cinema.displayMovies();
        int movieId = readInt("Enter Movie ID: ");
        Show[] matchingShows = cinema.getShowsForMovie(movieId);

        if (matchingShows.length == 0) {
            System.out.println("No shows found for Movie ID " + movieId + ".");
            return;
        }
        System.out.println("\n--- Matching Shows ---");
        for (int i = 0; i < matchingShows.length; i++) {
            System.out.println(matchingShows[i]);
        }
    }

    private static void viewSeatMap(Cinema cinema) {
        cinema.displayShows();
        int showId = readInt("Enter Show ID: ");
        Show show = cinema.findShow(showId);

        if (show == null) {
            System.out.println("Show not found.");
            return;
        }
        System.out.println();
        show.displaySeats();
    }

    private static void bookTickets(Cinema cinema) {
        if (bookingCount == bookings.length || paymentCount == payments.length) {
            System.out.println("Booking/payment storage is full.");
            return;
        }

        System.out.println("\n--- Available Shows ---");
        cinema.displayShows();
        if (cinema.getShowCount() == 0) {
            return;
        }

        int showId = readInt("Enter Show ID to book: ");
        Show show = cinema.findShow(showId);
        if (show == null) {
            System.out.println("Show not found.");
            return;
        }

        if (show.getAvailableSeatCount() == 0) {
            System.out.println("This show is sold out.");
            return;
        }

        System.out.println();
        show.displaySeats();

        String customerName = readNonBlankString("Enter customer name: ");
        String seatInput = readNonBlankString("Enter seat numbers separated by commas (e.g., A1, B1): ");

        String[] rawSeats = seatInput.split(",");
        String[] seatNumbers = new String[rawSeats.length];
        for (int i = 0; i < rawSeats.length; i++) {
            seatNumbers[i] = rawSeats[i].trim().toUpperCase();
        }

        Booking booking;
        try {
            booking = new Booking(nextBookingId, customerName, show, seatNumbers);
            nextBookingId++;
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Booking failed: " + e.getMessage());
            return;
        }

        System.out.println("\nSeats reserved (PENDING): " + booking);

        applyOptionalDiscount(booking);

        System.out.printf("%nAmount Payable: Rs. %.2f%n", booking.getTotalAmount());
        System.out.println("1. Complete Payment (Success)");
        System.out.println("2. Simulate Payment Failure");
        System.out.println("3. Cancel Booking Now");

        int payChoice;
        while (true) {
            payChoice = readInt("Select payment option (1-3): ");
            if (payChoice >= 1 && payChoice <= 3) {
                break;
            }
            System.out.println("Please enter 1, 2, or 3.");
        }

        if (payChoice == 3) {
            booking.cancelBooking();
            bookings[bookingCount++] = booking;
            System.out.println("Booking cancelled and seats released.");
            return;
        }

        try {
            Payment payment = new Payment(nextPaymentId++, booking, booking.getTotalAmount());
            boolean succeeded = payment.processPayment(payChoice == 1);
            bookings[bookingCount++] = booking;
            payments[paymentCount++] = payment;

            if (succeeded) {
                System.out.println("\nPayment successful! Booking CONFIRMED.");
            } else {
                System.out.println("\nPayment failed. Booking CANCELLED and seats released.");
            }
            System.out.println(booking);
            System.out.println(payment);
        } catch (IllegalArgumentException | IllegalStateException e) {
            booking.cancelBooking();
            bookings[bookingCount++] = booking;
            System.out.println("Payment error (" + e.getMessage() + "). Booking cancelled and seats released.");
        }
    }

    private static void applyOptionalDiscount(Booking booking) {
        while (true) {
            System.out.println("\nApply a discount?");
            System.out.println("1. No Discount");
            System.out.println("2. Percentage Discount");
            System.out.println("3. Flat Discount");
            int choice = readInt("Choose option (1-3): ");

            if (choice == 1) {
                return;
            } else if (choice == 2) {
                double pct = readDouble("Enter discount percentage (0-100): ");
                try {
                    booking.applyDiscount(new PercentageDiscount(pct));
                    System.out.printf("Discount applied. New total: Rs. %.2f%n", booking.getTotalAmount());
                    return;
                } catch (IllegalArgumentException | IllegalStateException e) {
                    System.out.println("Discount rejected: " + e.getMessage());
                }
            } else if (choice == 3) {
                double flat = readDouble("Enter flat discount amount (Rs.): ");
                try {
                    booking.applyDiscount(new FlatDiscount(flat));
                    System.out.printf("Discount applied. New total: Rs. %.2f%n", booking.getTotalAmount());
                    return;
                } catch (IllegalArgumentException | IllegalStateException e) {
                    System.out.println("Discount rejected: " + e.getMessage());
                }
            } else {
                System.out.println("Please enter 1, 2, or 3.");
            }
        }
    }

    private static void viewBookings() {
        if (bookingCount == 0) {
            System.out.println("\nNo bookings recorded yet.");
            return;
        }
        System.out.println("\n--- All Bookings ---");
        for (int i = 0; i < bookingCount; i++) {
            System.out.println(bookings[i]);
        }
    }

    private static void cancelBooking() {
        if (bookingCount == 0) {
            System.out.println("\nNo bookings to cancel.");
            return;
        }
        viewBookings();
        int bookingId = readInt("Enter Booking ID to cancel: ");

        for (int i = 0; i < bookingCount; i++) {
            if (bookings[i].getBookingId() == bookingId) {
                if (bookings[i].cancelBooking()) {
                    System.out.println("Booking " + bookingId + " cancelled and seats released.");
                } else {
                    System.out.println("Booking " + bookingId + " is already cancelled.");
                }
                return;
            }
        }
        System.out.println("Booking ID " + bookingId + " not found.");
    }

    private static void addNewMovie(Cinema cinema) {
        System.out.println("\n--- Add New Movie ---");
        String title = readNonBlankString("Title: ");
        int duration = readInt("Duration (minutes, 1-600): ");
        Genre genre = readGenre();
        double rating = readDouble("Rating (0.0-10.0): ");

        try {
            Movie movie = new Movie(nextMovieId, title, duration, genre, rating);
            if (cinema.addMovie(movie)) {
                nextMovieId++;
                System.out.println("Movie added: " + movie);
            } else {
                System.out.println("Could not add movie (cinema movie catalog may be full).");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Failed to create movie: " + e.getMessage());
        }
    }

    private static void addNewShow(Cinema cinema) {
        System.out.println("\n--- Add New Show ---");
        cinema.displayMovies();
        if (cinema.getMovieCount() == 0) {
            return;
        }

        int movieId = readInt("Enter Movie ID for this show: ");
        Movie movie = cinema.findMovie(movieId);
        if (movie == null) {
            System.out.println("Movie not found.");
            return;
        }

        String showTime = readNonBlankString("Show time (e.g., 19:45): ");
        int seatCount = readInt("Number of seats to add: ");
        if (seatCount <= 0) {
            System.out.println("Seat count must be positive.");
            return;
        }

        try {
            Show show = new Show(nextShowId, movie, showTime, seatCount);
            for (int i = 0; i < seatCount; i++) {
                System.out.println("Seat " + (i + 1) + " of " + seatCount + ":");
                String seatNum = readNonBlankString("  Seat number (e.g., A1): ").toUpperCase();
                SeatType seatType = readSeatType();
                if (!show.addSeat(new Seat(seatNum, seatType))) {
                    System.out.println("  Duplicate or invalid seat. Try again.");
                    i--;
                }
            }

            if (cinema.addShow(show)) {
                nextShowId++;
                System.out.println("Show added: " + show);
            } else {
                System.out.println("Could not add show (cinema show schedule may be full).");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Failed to create show: " + e.getMessage());
        }
    }

    private static Genre readGenre() {
        Genre[] genres = Genre.values();
        while (true) {
            System.out.println("Available Genres:");
            for (int i = 0; i < genres.length; i++) {
                System.out.println("  " + (i + 1) + ". " + genres[i]);
            }
            int idx = readInt("Choose genre (1-" + genres.length + "): ");
            if (idx >= 1 && idx <= genres.length) {
                return genres[idx - 1];
            }
            System.out.println("Invalid genre selection.");
        }
    }

    private static SeatType readSeatType() {
        SeatType[] types = SeatType.values();
        while (true) {
            for (int i = 0; i < types.length; i++) {
                System.out.printf("  %d. %s (Rs. %.2f)%n", i + 1, types[i], types[i].getPrice());
            }
            int idx = readInt("  Choose seat type (1-" + types.length + "): ");
            if (idx >= 1 && idx <= types.length) {
                return types[idx - 1];
            }
            System.out.println("  Invalid seat type selection.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readNonBlankString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isBlank()) {
                return line;
            }
            System.out.println("Input cannot be blank.");
        }
    }
}
