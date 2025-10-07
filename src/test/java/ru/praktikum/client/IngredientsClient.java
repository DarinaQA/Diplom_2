package ru.praktikum.client;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import java.util.List;
import static io.restassured.RestAssured.given;

public class IngredientsClient extends BaseClient {

    private static final String INGREDIENTS_PATH = "/api/ingredients";

    @Step("Получение списка всех ингредиентов")
    public Response getAll() {
        return given()
                .spec(getSpec())
                .when()
                .get(INGREDIENTS_PATH);
    }

    @Step("Получение списка идентификаторов ингредиентов")
    public List<String> getHashes() {
        return getAll().then().extract().path("data._id");
    }
}