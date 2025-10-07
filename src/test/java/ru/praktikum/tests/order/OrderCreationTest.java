package ru.praktikum.tests.order;

import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Test;
import ru.praktikum.constants.ResponseMessages;
import ru.praktikum.order.Order;
import ru.praktikum.tests.BaseTest;
import java.util.ArrayList;
import java.util.List;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;

@DisplayName("Создание заказа")
public class OrderCreationTest extends BaseTest {

    @Test
    @DisplayName("Создание заказа с авторизацией и ингредиентами")
    public void createOrder() {
        List<String> ingredientHashes = ingredientsClient.getHashes();

        List<String> orderIngredients = new ArrayList<>();
        orderIngredients.add(ingredientHashes.get(0));
        Order order = new Order(orderIngredients);

        Response createOrderResponse = orderClient.createOrder(order, accessToken);

        createOrderResponse.then()
                .log().ifValidationFails()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("order.number", notNullValue());
    }

    @Test
    @DisplayName("Создание заказа без авторизации")
    public void createOrderWithoutAuth() {
        List<String> ingredientHashes = ingredientsClient.getHashes();
        List<String> orderIngredients = new ArrayList<>();
        orderIngredients.add(ingredientHashes.get(0));
        Order order = new Order(orderIngredients);

        Response createOrderResponse = orderClient.createOrder(order, "");

        createOrderResponse.then()
                .log().ifValidationFails()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("order.number", notNullValue());
    }

    @Test
    @DisplayName("Создание заказа без ингредиентов")
    public void createOrderWithoutIngredients() {
        List<String> orderIngredients = new ArrayList<>();
        Order order = new Order(orderIngredients);
        Response createOrderResponse = orderClient.createOrder(order, accessToken);

        createOrderResponse.then()
                .log().ifValidationFails()
                .statusCode(400)
                .body("success", equalTo(false))
                .body("message", equalTo(ResponseMessages.INGREDIENTS_MUST_BE_PROVIDED));
    }

    @Test
    @DisplayName("Создание заказа с неверным хешем ингредиента")
    public void createOrderWithInvalidHash() {
        List<String> orderIngredients = new ArrayList<>();
        orderIngredients.add(faker.lorem().characters(24));
        Order order = new Order(orderIngredients);

        Response createOrderResponse = orderClient.createOrder(order, accessToken);

        createOrderResponse.then()
                .log().ifValidationFails()
                .statusCode(500);
    }
}