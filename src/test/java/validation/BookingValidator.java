package validation;

import io.restassured.response.Response;
import pojo.Booking;
import static org.hamcrest.Matchers.equalTo;

public final class BookingValidator {
    private BookingValidator() {}

    // GET and update responses contain booking fields directly.
    public static void validateBooking(Response response, Booking expected) {
        response.then().statusCode(200)
                .body("firstname", equalTo(expected.getFirstname()))
                .body("lastname", equalTo(expected.getLastname()))
                .body("totalprice", equalTo(expected.getTotalprice()))
                .body("depositpaid", equalTo(expected.isDepositpaid()))
                .body("bookingdates.checkin", equalTo(expected.getBookingdates().getCheckin()))
                .body("bookingdates.checkout", equalTo(expected.getBookingdates().getCheckout()));
    }
}
