package tests;

import data.BookingData;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pojo.Booking;
import validation.BookingValidator;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.*;

public class BookingExtendedTest extends BaseTest {

    @DataProvider(name = "bookingPrices")
    public Object[][] bookingPrices() {
        // Each row runs the same test with different input data.
        return new Object[][] {{1, false}, {2500, true}, {9999, false}};
    }

    @Test(dataProvider = "bookingPrices", groups = {"positive", "data-driven"})
    public void createWithDifferentPrices(int price, boolean depositPaid) {
        Booking expected = BookingData.bookingWithPrice(price, depositPaid);
        int id = createBooking(expected);
        try {
            BookingValidator.validateBooking(bookings.get(id), expected);
        } finally {
            cleanup(id);
        }
    }

    @Test(groups = {"positive", "query"})
    public void findBookingByFirstName() {
        Booking expected = BookingData.validBooking();
        int id = createBooking(expected);
        try {
            // Query parameters filter a list; compare IDs rather than list order.
            bookings.findByFirstName(expected.getFirstname()).then()
                    .statusCode(200).body("bookingid", hasItem(id));
        } finally {
            cleanup(id);
        }
    }

    @Test(groups = {"positive", "contract"})
    public void validateCreateResponse() {
        Booking expected = BookingData.validBooking();
        Response response = bookings.create(expected);
        response.then().statusCode(200);
        int id = response.jsonPath().getInt("bookingid");
        try {
            assertTrue(id > 0, "Booking ID must be positive");
            // Creation wraps the booking in a nested object.
            response.then().body("booking.firstname", equalTo(expected.getFirstname()))
                    .body("booking.lastname", equalTo(expected.getLastname()))
                    .body("booking.totalprice", equalTo(expected.getTotalprice()))
                    .body("booking.depositpaid", equalTo(expected.isDepositpaid()))
                    .body("booking.bookingdates.checkin", equalTo(expected.getBookingdates().getCheckin()))
                    .body("booking.bookingdates.checkout", equalTo(expected.getBookingdates().getCheckout()));
        } finally {
            cleanup(id);
        }
    }

    @Test(groups = {"negative", "auth"})
    public void invalidLoginDoesNotReturnToken() {
        // Functional authentication check; invalid credentials return a reason.
        auth.createToken("invalid-user", "invalid-password").then()
                .statusCode(200).body("reason", equalTo("Bad credentials"))
                .body("token", nullValue());
    }

    @Test(groups = {"negative", "auth"})
    public void deleteWithoutToken() {
        Booking expected = BookingData.validBooking();
        int id = createBooking(expected);
        try {
            // An unauthenticated delete must not change the resource.
            bookings.deleteWithoutToken(id).then().statusCode(403);
            BookingValidator.validateBooking(bookings.get(id), expected);
        } finally {
            cleanup(id);
        }
    }

    @Test(groups = {"negative", "auth"})
    public void patchWithoutToken() {
        Booking expected = BookingData.validBooking();
        int id = createBooking(expected);
        try {
            bookings.updatePriceWithoutToken(id, 9999).then().statusCode(403);
            BookingValidator.validateBooking(bookings.get(id), expected);
        } finally {
            cleanup(id);
        }
    }
}
