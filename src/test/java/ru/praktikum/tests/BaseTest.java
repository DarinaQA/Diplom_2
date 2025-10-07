package ru.praktikum.tests;

import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import ru.praktikum.client.IngredientsClient;
import ru.praktikum.client.OrderClient;
import ru.praktikum.client.UserClient;
import ru.praktikum.user.User;

public abstract class BaseTest {
    protected UserClient userClient;
    protected OrderClient orderClient;
    protected IngredientsClient ingredientsClient;
    protected User user;
    protected String accessToken;
    protected Faker faker;

    @Before
    public void setUp() {
        userClient = new UserClient();
        orderClient = new OrderClient();
        ingredientsClient = new IngredientsClient();
        faker = new Faker();

        user = new User(
                faker.internet().emailAddress(),
                faker.internet().password(8, 16),
                faker.name().name());
        Response createResponse = userClient.create(user);
        accessToken = createResponse.then().extract().path("accessToken");
    }

    @After
    public void tearDown() {
        if (accessToken != null) {
            userClient.delete(accessToken);
        }
    }
}