package tests;

import api.AuthClient;
import api.BookingClient;
import config.ConfigReader;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import pojo.AuthResponse;
import pojo.Booking;
import pojo.CreateBookingResponse;
import static org.hamcrest.Matchers.*;

public abstract class BaseTest {
    protected BookingClient bookings;
    protected AuthClient auth;
    protected String token;

    @BeforeClass(alwaysRun = true)
    public void setupClients() {
        bookings = new BookingClient();
        auth = new AuthClient();
    }

    // Obtain a token only for tests that need authentication.
    protected String getToken() {
        if (token == null) {
            Response response = auth.createToken(ConfigReader.get("auth.username"),
                    ConfigReader.get("auth.password"));
            response.then().statusCode(200).body("token", not(emptyOrNullString()));
            token = response.as(AuthResponse.class).getToken();
        }
        return token;
    }

    protected int createBooking(Booking booking) {
        Response response = bookings.create(booking);
        response.then().statusCode(200).body("bookingid", greaterThan(0));
        CreateBookingResponse created = response.as(CreateBookingResponse.class);
        return created.getBookingid();
    }

    // Cleanup runs even when an assertion fails. Do not log token values.
    protected void cleanup(int id) {
        if (id > 0) {
            bookings.delete(id, getToken()).then().statusCode(201);
        }
    }
}
