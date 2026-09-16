package clients;

import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.response.Response;
import models.User;

import static io.restassured.RestAssured.given;

public class UserApiClient {

    private static final String BASE_URL = "https://stellarburgers.education-services.ru";
    private static final String REGISTER_PATH = "/api/auth/register";
    private static final String USER_PATH = "/api/auth/user";

    private String accessToken;

    @Step("Передаём accessToken в API клиент")
    public UserApiClient withToken(String accessToken) {
        this.accessToken = accessToken;
        return this;
    }

    @Step("Создание пользователя через API")
    public UserApiClient create(User user) {
        Response response = given()
                .filter(new AllureRestAssured())
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body(user)
                .post(REGISTER_PATH);

        response.then().statusCode(200);

        this.accessToken = response.jsonPath().getString("accessToken");
        return this;
    }

    @Step("Удаление пользователя через API")
    public void delete() {
        if (accessToken == null || accessToken.isEmpty()) {
            return;
        }

        given()
                .filter(new AllureRestAssured())
                .baseUri(BASE_URL)
                .header("Authorization", accessToken)
                .delete(USER_PATH)
                .then()
                .statusCode(202);
    }
}