package data;

import pojo.Booking;
import pojo.BookingDates;
import java.util.UUID;

public final class BookingData {
    private BookingData() {}

    // New data per test avoids sharing mutable objects.
    public static Booking validBooking() {
        return new Booking("Test" + UUID.randomUUID().toString().substring(0, 8),
                "Automation", 2500, true,
                new BookingDates("2027-01-10", "2027-01-12"));
    }
    // Independent test data for TestNG data-driven testing.
    public static Booking bookingWithPrice(int price, boolean depositPaid) {
        Booking booking = validBooking();
        booking.setTotalprice(price);
        booking.setDepositpaid(depositPaid);
        return booking;
    }
}
