package api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

public class UserClient {
    private static final String BASE_URL = "https://qa-stellarburgers.education-services.ru";

    public static Response register(String email, String password, String name) {
        Map<String, String> body = new HashMap<>();
        body.put("email", email);
        body.put("password", password);
        body.put("name", name);

        return RestAssured.given()
                .contentType(ContentType.JSON)
                .body(body)
                .post(BASE_URL + "/api/auth/register");
    }

    public static void delete(String accessToken) {
        if (accessToken == null || accessToken.isBlank()) {
            return;
        }
        RestAssured.given()
                .header("Authorization", accessToken)
                .delete(BASE_URL + "/api/auth/user");
    }
}
