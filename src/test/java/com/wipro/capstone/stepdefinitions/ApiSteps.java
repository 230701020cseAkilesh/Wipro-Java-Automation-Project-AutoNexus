package com.wipro.capstone.stepdefinitions;

import com.wipro.capstone.api.models.Post;
import com.wipro.capstone.context.TestContext;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.testng.Assert;

import java.util.Map;

public class ApiSteps {

    private final TestContext ctx;

    public ApiSteps(TestContext ctx) {
        this.ctx = ctx;
    }

    @When("the user sends a GET request to fetch all posts")
    public void getAllPosts() {
        ctx.setResponse(ctx.postsApi().getAllPosts());
    }

    @When("the user sends a GET request to fetch post with id {int}")
    public void getPostById(int id) {
        ctx.setResponse(ctx.postsApi().getPostById(id));
    }

    @When("the user creates a post with the following details")
    public void createPost(DataTable table) {
        ctx.setResponse(ctx.postsApi().createPost(toPost(table)));
    }

    @When("the user updates post {int} with the following details")
    public void updatePost(int id, DataTable table) {
        ctx.setResponse(ctx.postsApi().updatePost(id, toPost(table)));
    }

    @When("the user patches post {int} with title {string}")
    public void patchTitle(int id, String title) {
        ctx.setResponse(ctx.postsApi().patchTitle(id, title));
    }

    @When("the user deletes post with id {int}")
    public void deletePost(int id) {
        ctx.setResponse(ctx.postsApi().deletePost(id));
    }

    @Then("the response status code should be {int}")
    public void verifyStatusCode(int expected) {
        Assert.assertEquals(ctx.getResponse().getStatusCode(), expected, "Unexpected status code");
    }

    @Then("the response should contain {int} posts")
    public void verifyPostCount(int expected) {
        Assert.assertEquals(ctx.getResponse().jsonPath().getList("$").size(), expected);
    }

    @Then("the response field {string} should be {string}")
    public void verifyField(String field, String expected) {
        Assert.assertEquals(ctx.getResponse().jsonPath().getString(field), expected);
    }

    @Then("the response should match the post JSON schema")
    public void verifySchema() {
        ctx.getResponse().then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/post-schema.json"));
    }

    @Then("the response time should be less than {int} ms")
    public void verifyResponseTime(int maxMillis) {
        long actual = ctx.getResponse().getTime();
        Assert.assertTrue(actual < maxMillis, "Response took " + actual + " ms");
    }

    private Post toPost(DataTable table) {
        Map<String, String> row = table.asMaps().get(0);
        return new Post(Integer.parseInt(row.get("userId")), row.get("title"), row.get("body"));
    }
}
