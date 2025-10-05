package ru.yandex.practicum.tests;
import org.apache.commons.lang3.RandomStringUtils;

import ru.yandex.practicum.model.Courier;import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.yandex.practicum.steps.CourierSteps;
import static org.hamcrest.CoreMatchers.*;

public class CreateCourierTests extends BaseTest{

    private CourierSteps courierSteps = new CourierSteps();
    private Courier courier;
    private boolean courierCreated = false;

    @Before
    public void setUp(){
        courier = new Courier();
        courier.setLogin(RandomStringUtils.randomAlphabetic(12));
        courier.setPassword(RandomStringUtils.randomAlphabetic(12));


    }

    @Test
    //курьера можно создать
//    запрос возвращает правильный код ответа;
//    успешный запрос возвращает ok: true;
    public void shouldCreateCourierTest() {
        courierSteps
                    .createCourier(courier)
                .statusCode(201)
                .body("ok", is(true));

    }

    @Test
    //нельзя создать двух одинаковых курьеров,
   // если создать пользователя с логином, который уже есть, возвращается ошибка
    public void shouldNotCreateTwoSameCouriersTest() {
        courierSteps.createCourier(courier)
                .statusCode(201)
                .body("ok", is(true));

        courierSteps.createCourier(courier)
                .statusCode(409)
                .body("message", containsString("Этот логин уже используется"));
    }



    //нельзя создать курьера без логина
        @Test
        public void shouldNotLoginWithoutLoginTest() {
            courier.setLogin(null);
            courierSteps.createCourier(courier)
                    .statusCode(400)
                    .body("message", is("Недостаточно данных для создания учетной записи"));
        }

    //нельзя создать курьера  без пароля
    @Test
    public void shouldNotLoginWithoutPasswordTest() {
        courier.setPassword(null);
        courierSteps.createCourier(courier)
                .statusCode(400)
                .body("message", is("Недостаточно данных для создания учетной записи"));
    }

    @After

    public void tearDown() {
        if (courierCreated) {
            Integer id = courierSteps.login(courier)
                    .extract().body().path("id");
            courier.setId(id);
            courierSteps.deleteCourier(courier);
        }
    }
}
