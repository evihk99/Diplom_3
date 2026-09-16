package clients;

import config.Config;
import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.response.Response;
import models.User;

import static io.restassured.RestAssured.given;

public class UserApiClient {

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
                .baseUri(Config.BASE_URL)
                .contentType("application/json")
                .body(user)
                .post(Config.API_REGISTER_PATH);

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
                .baseUri(Config.BASE_URL)
                .header("Authorization", accessToken)
                .delete(Config.API_USER_PATH)
                .then()
                .statusCode(202);
    }
}