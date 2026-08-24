package ru.qadesk.api;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.builder.MultiPartSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import ru.qadesk.config.TestConfig;

import java.nio.charset.StandardCharsets;

public final class ApiClient {

    private ApiClient() {
    }

    public static RequestSpecification spec() {
        return RestAssured.given()
                .baseUri(TestConfig.apiUrl())
                .filter(new AllureRestAssured());
    }

    public static RequestSpecification jsonSpec() {
        return spec().contentType(ContentType.JSON.withCharset(StandardCharsets.UTF_8));
    }

    public static RequestSpecification authorized(String token) {
        return spec().header("Authorization", "Bearer " + token);
    }

    public static RequestSpecification withTextPart(RequestSpecification spec, String name, String value) {
        return spec.multiPart(new MultiPartSpecBuilder(value.getBytes(StandardCharsets.UTF_8))
                .controlName(name)
                .charset(StandardCharsets.UTF_8)
                .mimeType("text/plain")
                .emptyFileName()
                .build());
    }
}
