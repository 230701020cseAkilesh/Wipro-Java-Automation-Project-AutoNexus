package com.wipro.capstone.api;

import com.wipro.capstone.config.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

/** Single place that builds the common RestAssured request specification. */
public final class ApiClient {

    private ApiClient() {
    }

    public static RequestSpecification requestSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigReader.get("api.base.uri"))
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addHeader("User-Agent", "Mozilla/5.0 (Wipro-Capstone-Framework)")
                .build();
    }
}
