package api;

import io.restassured.response.Response;
import pojo.Booking;
import java.util.Map;

public class BookingClient extends ApiClient {
    public Response create(Booking booking) {
        return request().body(booking).when().post("/booking");
    }
    public Response get(int id) {
        return request().pathParam("id", id).when().get("/booking/{id}");
    }
    // List endpoint returns booking IDs, not full booking objects.
    public Response list() {
        return request().when().get("/booking");
    }
    public Response findByFirstName(String firstName) {
        return request().queryParam("firstname", firstName).when().get("/booking");
    }
    public Response update(int id, String token, Booking booking) {
        return request().pathParam("id", id).cookie("token", token)
                .body(booking).when().put("/booking/{id}");
    }
    public Response updatePrice(int id, String token, int price) {
        return request().pathParam("id", id).cookie("token", token)
                .body(Map.of("totalprice", price)).when().patch("/booking/{id}");
    }
    public Response delete(int id, String token) {
        return request().pathParam("id", id).cookie("token", token)
                .when().delete("/booking/{id}");
    }
    public Response deleteWithoutToken(int id) {
        return request().pathParam("id", id).when().delete("/booking/{id}");
    }
    public Response updatePriceWithoutToken(int id, int price) {
        return request().pathParam("id", id).body(Map.of("totalprice", price))
                .when().patch("/booking/{id}");
    }
    // Explicitly omit authentication for a negative test.
    public Response updateWithoutToken(int id, Booking booking) {
        return request().pathParam("id", id).body(booking)
                .when().put("/booking/{id}");
    }
}
