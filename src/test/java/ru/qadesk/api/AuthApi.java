package ru.qadesk.api;

import io.qameta.allure.Step;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import ru.qadesk.model.User;

import java.util.HashMap;
import java.util.Map;

public class AuthApi {

    @Step("API: зарегистрировать пользователя {user}")
    public User register(User user) {
        Map<String, String> body = new HashMap<>();
        body.put("name", user.getName());
        body.put("email", user.getEmail());
        body.put("password", user.getPassword());

        Response response = ApiClient.jsonSpec().body(body).post("/signup");
        response.then().statusCode(201);

        JsonPath json = response.jsonPath();
        return user.setId(json.getInt("user.id"))
                .setToken(json.getString("access_token.access_token"));
    }
}