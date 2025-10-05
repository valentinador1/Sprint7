package ru.yandex.practicum.steps;

import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import ru.yandex.practicum.model.Order;

import static io.restassured.RestAssured.given;

public class OrderSteps {

    public static final String ORDER = "/api/v1/orders";

    @Step("Создать заказ")
    public ValidatableResponse createOrder(Order order) {
        return given()
                .body(order)
                .when()
                .post(ORDER)
                .then();
    }

    @Step("Получить список заказов")
    public ValidatableResponse getOrders() {
        return given()
                .when()
                .get(ORDER)
                .then();
    }
}
