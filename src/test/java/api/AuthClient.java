package api;

import io.restassured.response.Response;
import java.util.Map;

public class AuthClient extends ApiClient {
    public Response createToken(String username, String password) {
        return request().body(Map.of("username", username, "password", password))
                .when().post("/auth");
    }
}
