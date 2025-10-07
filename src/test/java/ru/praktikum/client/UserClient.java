package ru.praktikum.client;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import ru.praktikum.user.User;
import ru.praktikum.user.UserCredentials;
import java.util.Map;
import static io.restassured.RestAssured.given;

public class UserClient extends BaseClient {
    private static final String AUTH_PATH = "/api/auth";

    @Step("Создание пользователя")
    public Response create(User user) {
        return given()
                .spec(getSpec())
                .body(user)
                .when()
                .post(AUTH_PATH + "/register");

    }

    @Step("Авторизация пользователя")
    public Response login(UserCredentials credentials) {
        return given()
                .spec(getSpec())
                .body(credentials)
                .when()
                .post(AUTH_PATH + "/login");
    }

    @Step("Изменение данных пользователя")
    public Response updateUser(String accessToken, Map<String, String> newUserData) {
        return given()
                .spec(getSpec())
                .header("Authorization", accessToken)
                .body(newUserData)
                .when()
                .patch(AUTH_PATH + "/user");
    }

    @Step("Удаление пользователя")
    public Response delete(String accessToken) {
        return given()
                .spec(getSpec())
                .header("Authorization", accessToken)
                .when()
                .delete(AUTH_PATH + "/user");
    }
}
