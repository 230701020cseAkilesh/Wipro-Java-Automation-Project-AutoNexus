package com.wipro.capstone.api;

import com.wipro.capstone.config.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import java.util.Map;

/** Restful Booker client. Authentication tokens and passwords are never logged. */
public final class BookingApi {
    private RequestSpecification request() {
        return RestAssured.given().baseUri(ConfigReader.get("booking.base.uri"))
                .contentType(ContentType.JSON).accept(ContentType.JSON)
                .header("User-Agent", "Mozilla/5.0 (AutoNexus-Framework)");
    }

    public Response authenticate(String username, String password) {
        return request().body(Map.of("username", username, "password", password)).post("/auth");
    }
    public Response create(Map<String, Object> booking) {
        return request().body(booking).post("/booking");
    }
    public Response read(int id) {
        return request().get("/booking/" + id);
    }
    public Response update(int id, String token, Map<String, Object> booking) {
        return request().cookie("token", token).body(booking).put("/booking/" + id);
    }
    public Response patch(int id, String token, String firstName) {
        return request().cookie("token", token).body(Map.of("firstname", firstName)).patch("/booking/" + id);
    }
    public Response delete(int id, String token) {
        return request().cookie("token", token).delete("/booking/" + id);
    }
}
