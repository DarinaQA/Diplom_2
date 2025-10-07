package ru.praktikum.tests.user;

import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Test;
import ru.praktikum.constants.ResponseMessages;
import ru.praktikum.tests.BaseTest;
import java.util.HashMap;
import java.util.Map;
import static org.hamcrest.CoreMatchers.equalTo;

@DisplayName("Изменение данных пользователя")
public class UserDataUpdateTest extends BaseTest {

    @Test
    @DisplayName("Изменение данных пользователя с авторизацией")
    public void updateUserName() {
        String newName = faker.name().firstName();
        Map<String, String> newUserData = new HashMap<>();
        newUserData.put("name", newName);

        Response updateResponse = userClient.updateUser(accessToken, newUserData);

        updateResponse.then()
                .log().ifValidationFails()
                .statusCode(200)
                .and()
                .body("success", equalTo(true))
                .and()
                .body("user.name", equalTo(newName));
    }

    @Test
    @DisplayName("Изменение данных пользователя без авторизации")
    public void updateUserWithoutAuth() {
        Map<String, String> newUserData = new HashMap<>();
        newUserData.put("name", faker.name().firstName());

        Response updateResponse = userClient.updateUser("", newUserData);

        updateResponse.then()
                .log().ifValidationFails()
                .statusCode(401)
                .and()
                .body("success", equalTo(false))
                .and()
                .body("message", equalTo(ResponseMessages.AUTH_ERROR));
    }
}