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
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.hasSize;

@DisplayName("Получение заказов пользователя")
public class GetUserOrdersTest extends BaseTest {

    @Test
    @DisplayName("Получение заказов авторизованного пользователя")
    public void getOrdersForAuth() {
        List<String> ingredientHashes = ingredientsClient.getHashes();
        List<String> orderIngredients = new ArrayList<>();
        orderIngredients.add(ingredientHashes.get(0));
        Order order = new Order(orderIngredients);
        orderClient.createOrder(order, accessToken);

        Response getUserOrdersResponse = orderClient.getUserOrders(accessToken);

        getUserOrdersResponse.then()
                .log().ifValidationFails()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("orders", hasSize(greaterThan(0)));
    }

    @Test
    @DisplayName("Получение заказов неавторизованного пользователя")
    public void getOrdersWithoutAuth() {
        Response getUserOrdersResponse = orderClient.getUserOrders("");
        getUserOrdersResponse.then()
                .log().ifValidationFails()
                .statusCode(401)
                .body("success", equalTo(false))
                .body("message", equalTo(ResponseMessages.AUTH_ERROR));
    }
}