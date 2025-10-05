package ru.yandex.practicum.tests;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import ru.yandex.practicum.model.Order;
import ru.yandex.practicum.steps.OrderSteps;

import java.util.List;

import static org.hamcrest.CoreMatchers.notNullValue;

@RunWith(Parameterized.class)
public class CreateOrderTests extends BaseTest {
    private final List<String> color;
    private final OrderSteps orderSteps = new OrderSteps();

    public CreateOrderTests(List<String> color) {
        this.color = color;
    }

    @Parameterized.Parameters
    public static Object[][] getColors() {
        return new Object[][] {
                {List.of("BLACK")},
                {List.of("GREY")},
                {List.of("BLACK", "GREY")},
                {List.of()}
        };
    }

    @Test
    public void shouldCreateOrderWithDifferentColorsTest() {
        Order order = new Order();
        order.setFirstName("Петр");
        order.setLastName("Иванов");
        order.setAddress("Москва, Большая Якиманка, 1");
        order.setMetroStation("Красные ворота");
        order.setPhone("+79999999999");
        order.setRentTime(3);
        order.setDeliveryDate("2025-10-12");
        order.setComment("Позвоните для подтверждения");
        order.setColor(color);

        orderSteps.createOrder(order)
                .statusCode(201)
                .body("track", notNullValue());
    }
}