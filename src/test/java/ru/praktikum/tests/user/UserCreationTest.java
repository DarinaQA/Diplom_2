package ru.praktikum.tests.user;

import com.github.javafaker.Faker;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Test;
import ru.praktikum.client.UserClient;
import ru.praktikum.constants.ResponseMessages;
import ru.praktikum.user.User;
import static org.hamcrest.Matchers.equalTo;

@DisplayName("Создание пользователя")
public class UserCreationTest {

    private final UserClient userClient = new UserClient();

    private final Faker faker = new Faker();

    @Test
    @DisplayName("Успешное создание уникального пользователя")
    public void createdUser() {
        User user = new User(
                faker.internet().emailAddress(),
                faker.internet().password(8, 16),
                faker.name().name());

        Response response = userClient.create(user);

        response.then()
                .log().ifValidationFails()
                .statusCode(200)
                .and()
                .body("success", equalTo(true));
    }

    @Test
    @DisplayName("Создание дубликата пользователя, который уже есть в системе")
    public void createDuplicateUser() {
        User user = new User(
                faker.internet().emailAddress(),
                faker.internet().password(8, 16),
                faker.name().name());

        userClient.create(user);

        Response duplicateResponse = userClient.create(user);

        duplicateResponse.then()
                .log().ifValidationFails()
                .statusCode(403)
                .and()
                .body("success", equalTo(false))
                .and()
                .body("message", equalTo(ResponseMessages.USER_ALREADY_EXISTS));
    }

    @Test
    @DisplayName("Создание пользователя без обязательного поля (email)")
    public void createUserWithoutEmail() {
        User user = new User(
                faker.internet().emailAddress(),
                faker.internet().password(8, 16),
                faker.name().name());

        user.setEmail(null);

        Response response = userClient.create(user);

        response.then()
                .log().ifValidationFails()
                .statusCode(403)
                .and()
                .body("success", equalTo(false))
                .and()
                .body("message", equalTo(ResponseMessages.REQUIRED_FIELDS_MISSING));
    }
}