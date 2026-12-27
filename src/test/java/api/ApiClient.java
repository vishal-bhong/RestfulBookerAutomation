package api;

import config.ConfigReader;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public abstract class ApiClient {

    // Create a fresh request specification for each API call.
    protected RequestSpecification request() {
        return given()
                .baseUri(ConfigReader.get("base.url"))
                .filter(new ShortApiLogFilter())
                .contentType(ContentType.JSON)
                .header("Accept", "application/json");
    }
}