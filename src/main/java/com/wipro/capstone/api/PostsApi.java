package com.wipro.capstone.api;

import com.wipro.capstone.api.models.Post;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/** API object for the /posts resource (like a Page Object, but for an endpoint). */
public class PostsApi {

    private static final Logger LOG = LogManager.getLogger(PostsApi.class);
    private static final String POSTS = "/posts";

    public Response getAllPosts() {
        LOG.info("GET {}", POSTS);
        return RestAssured.given().spec(ApiClient.requestSpec())
                .log().ifValidationFails()
                .when().get(POSTS);
    }

    public Response getPostById(int id) {
        LOG.info("GET {}/{}", POSTS, id);
        return RestAssured.given().spec(ApiClient.requestSpec())
                .log().ifValidationFails()
                .when().get(POSTS + "/" + id);
    }

    public Response createPost(Post post) {
        LOG.info("POST {} title='{}'", POSTS, post.getTitle());
        return RestAssured.given().spec(ApiClient.requestSpec())
                .body(post)
                .log().ifValidationFails()
                .when().post(POSTS);
    }

    public Response updatePost(int id, Post post) {
        LOG.info("PUT {}/{}", POSTS, id);
        return RestAssured.given().spec(ApiClient.requestSpec())
                .body(post)
                .log().ifValidationFails()
                .when().put(POSTS + "/" + id);
    }

    public Response patchTitle(int id, String title) {
        LOG.info("PATCH {}/{}", POSTS, id);
        return RestAssured.given().spec(ApiClient.requestSpec())
                .body(java.util.Map.of("title", title))
                .when().patch(POSTS + "/" + id);
    }

    public Response deletePost(int id) {
        LOG.info("DELETE {}/{}", POSTS, id);
        return RestAssured.given().spec(ApiClient.requestSpec())
                .log().ifValidationFails()
                .when().delete(POSTS + "/" + id);
    }
}
