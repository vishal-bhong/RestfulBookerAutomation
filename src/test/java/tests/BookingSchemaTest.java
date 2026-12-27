package tests;

import data.BookingData;
import org.testng.annotations.Test;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class BookingSchemaTest extends BaseTest {
    @Test(groups = "positive")
    public void validateBookingSchema() {
        int id = createBooking(BookingData.validBooking());
        try {
            bookings.get(id).then().statusCode(200)
                    .body(matchesJsonSchemaInClasspath("schemas/booking-schema.json"));
        } finally {
            cleanup(id);
        }
    }
}
