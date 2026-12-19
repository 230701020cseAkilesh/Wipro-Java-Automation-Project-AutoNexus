package com.wipro.capstone.stepdefinitions;

import com.wipro.capstone.api.BookingApi;
import com.wipro.capstone.config.ConfigReader;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import org.testng.Assert;
import java.util.Map;
import java.util.UUID;

public class BookingSteps {
    private final BookingApi api = new BookingApi();
    private String token;
    private Integer bookingId;
    private final String name = "AutoNexus-" + UUID.randomUUID().toString().substring(0, 8);
    private Response response;

    private Map<String, Object> payload(String first, int price) {
        return Map.of("firstname", first, "lastname", "Demo", "totalprice", price,
                "depositpaid", true, "bookingdates", Map.of("checkin", "2030-01-01", "checkout", "2030-01-02"),
                "additionalneeds", "Breakfast");
    }

    @Given("a valid booking API session")
    public void authenticate() {
        response = api.authenticate(ConfigReader.get("booking.username"), ConfigReader.get("booking.password"));
        response.then().statusCode(200);
        token = response.jsonPath().getString("token");
        Assert.assertTrue(token != null && !token.isBlank(), "Authentication token missing");
    }

    @When("a new unique booking is created")
    public void create() {
        response = api.create(payload(name, 120));
        response.then().statusCode(200);
        bookingId = response.jsonPath().getInt("bookingid");
        Assert.assertTrue(bookingId > 0, "Invalid booking ID");
        Assert.assertEquals(response.jsonPath().getString("booking.firstname"), name);
    }

    @Then("the booking can be retrieved with its original details")
    public void read() {
        response = api.read(bookingId);
        response.then().statusCode(200);
        Assert.assertEquals(response.jsonPath().getString("firstname"), name);
        Assert.assertEquals(response.jsonPath().getInt("totalprice"), 120);
    }

    @When("the booking is fully updated")
    public void update() {
        response = api.update(bookingId, token, payload(name, 180));
        response.then().statusCode(200);
        Assert.assertEquals(response.jsonPath().getInt("totalprice"), 180);
    }

    @When("the booking name is partially updated")
    public void patch() {
        response = api.patch(bookingId, token, name + "-edit");
        response.then().statusCode(200);
        response = api.read(bookingId);
        response.then().statusCode(200);
        Assert.assertEquals(response.jsonPath().getString("firstname"), name + "-edit");
        Assert.assertEquals(response.jsonPath().getInt("totalprice"), 180);
    }

    @Then("deleting the booking makes it unavailable")
    public void delete() {
        api.delete(bookingId, token).then().statusCode(201);
        api.read(bookingId).then().statusCode(404);
        bookingId = null;
    }

    @When("invalid booking API credentials are submitted")
    public void invalidAuth() {
        response = api.authenticate("invalid_autonexus", "invalid_demo_password");
    }

    @Then("the booking API rejects authentication")
    public void rejectAuth() {
        response.then().statusCode(200);
        Assert.assertEquals(response.jsonPath().getString("reason"), "Bad credentials");
        Assert.assertNull(response.jsonPath().getString("token"), "Unexpected authentication token");
    }

    @After("@booking")
    public void cleanup() {
        if (bookingId != null && token != null) {
            int status = api.delete(bookingId, token).getStatusCode();
            Assert.assertTrue(status == 201 || status == 404, "Booking cleanup status: " + status);
        }
    }
}
