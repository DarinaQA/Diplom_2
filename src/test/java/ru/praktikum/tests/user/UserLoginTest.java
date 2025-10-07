package ru.praktikum.tests.user;

import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Test;
import ru.praktikum.constants.ResponseMessages;
import ru.praktikum.tests.BaseTest;
import ru.praktikum.user.UserCredentials;
import static org.hamcrest.CoreMatchers.equalTo;

@DisplayName("Логин пользователя")
public class UserLoginTest extends BaseTest {

    @Test
    @DisplayName("Логин под существующим пользователем")
    public void loginWithValidCredentials() {
        UserCredentials credentials = new UserCredentials(user.getEmail(), user.getPassword());
        Response response = userClient.login(credentials);
        response.then()
                .log().ifValidationFails()
                .statusCode(200)
                .and()
                .body("success", equalTo(true));
    }

    @Test
    @DisplayName("Логин с неверным логином/паролем")
    public void loginWithWrongPassword() {
        UserCredentials credentials = new UserCredentials(user.getEmail(), faker.internet().password());
        Response response = userClient.login(credentials);
        response.then()
                .log().ifValidationFails()
                .statusCode(401)
                .and()
                .body("success", equalTo(false))
                .and()
                .body("message", equalTo(ResponseMessages.INVALID_CREDENTIALS));
    }
}