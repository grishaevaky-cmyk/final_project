package ru.qadesk.api;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import ru.qadesk.model.Listing;

public class ListingApi {

    @Step("API: создать объявление {listing}")
    public Listing create(String token, Listing listing) {
        RequestSpecification spec = ApiClient.authorized(token);
        spec = ApiClient.withTextPart(spec, "name", listing.getTitle());
        spec = ApiClient.withTextPart(spec, "category", listing.getCategory());
        spec = ApiClient.withTextPart(spec, "condition", listing.getCondition());
        spec = ApiClient.withTextPart(spec, "city", listing.getCity());
        spec = ApiClient.withTextPart(spec, "description", listing.getDescription());
        spec = ApiClient.withTextPart(spec, "price", String.valueOf(listing.getPrice()));

        Response response = spec.post("/create-listing");
        response.then().statusCode(201);
        return listing.setId(response.jsonPath().getInt("id"));
    }

    @Step("API: удалить объявление с id {listingId}")
    public void delete(String token, int listingId) {
        ApiClient.authorized(token).delete("/listings/" + listingId);
    }

    @Step("API: найти объявление по названию {title}")
    public Response findByTitle(String title) {
        return ApiClient.spec().queryParam("name", title).get("/offers/1/");
    }
}
