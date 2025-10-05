package ru.yandex.practicum.tests;

import io.qameta.allure.Step;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.yandex.practicum.model.Courier;
import ru.yandex.practicum.steps.CourierSteps;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;

public class LoginCourierTests extends BaseTest {

    private CourierSteps courierSteps = new CourierSteps();
    private Courier courier;

    @Before

    public void setUp() {
        courier = new Courier();
        courier.setLogin(RandomStringUtils.randomAlphabetic(12));
        courier.setPassword(RandomStringUtils.randomAlphabetic(12));
        courierSteps.createCourier(courier);
    }

    @Test
    //курьер может авторизоваться
    //успешный запрос возвращает id
    public void shouldLoginCourierTest() {
        courierSteps
                .login(courier)
                .statusCode(200)
                .body("id", notNullValue());

    }

    //нельзя авторизоваться без логина
    @Test
    public void shouldNotLoginWithoutLoginTest() {
        courier.setLogin(null);
        courierSteps.login(courier)
                .statusCode(400)
                .body("message", is("Недостаточно данных для входа"));
    }

    //нельзя авторизоваться без пароля (тест зависает, выдает ошибку 504)
    @Test
    public void shouldNotLoginWithoutPasswordTest() {
        courier.setPassword(null);
        courierSteps.login(courier)
                .statusCode(400)
                .body("message", is("Недостаточно данных для входа"));
    }

    //ошибка при вводе несуществующего пароля
    @Test
    public void shouldNotLoginWithWrongPasswordTest() {
        courier.setPassword("whdehgcgsheg");
        courierSteps.login(courier)
                .statusCode(404)
                .body("message", is("Учетная запись не найдена"));
    }

    //ошибка при вводе несуществующего логина
    @Test
    public void shouldNotLoginWithWrongLoginTest() {
        courier.setLogin("fkjhrigfrgdu");
        courierSteps.login(courier)
                .statusCode(404)
                .body("message", is("Учетная запись не найдена"));
    }

    //если авторизоваться под несуществующим пользователем, запрос возвращает ошибку
    @Test
    public void shouldNotLoginWithNonExistentUserTest() {
        Courier nonExistentUser = new Courier();
        nonExistentUser.setLogin("gtgtggtd");
        nonExistentUser.setPassword("hdsffgx");

        courierSteps.login(nonExistentUser)
                .statusCode(404)
                .body("message", is("Учетная запись не найдена"));
    }

    @After

    public void tearDown() {
        try {
            Integer id = courierSteps.login(courier)
                    .extract().body().path("id");
            courier.setId(id);
            courierSteps.deleteCourier(courier);
        } catch (Exception ignored) {
        }
    }
}



