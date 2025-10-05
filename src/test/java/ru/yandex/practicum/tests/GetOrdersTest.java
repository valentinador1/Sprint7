package ru.yandex.practicum.tests;

import org.junit.Test;
import ru.yandex.practicum.steps.OrderSteps;
import static org.hamcrest.CoreMatchers.notNullValue;

public class GetOrdersTest extends BaseTest {
    private final OrderSteps orderSteps = new OrderSteps();

    @Test
    public void shouldReturnListOfOrdersTest() {
        orderSteps.getOrders()
                .statusCode(200)
                .body("orders", notNullValue());
    }
}