package org.example;

import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Test;

import java.util.UUID;

import static org.junit.Assert.assertTrue;

public class RegisterTest extends BaseTest {
    private String registeredEmail;
    private String registeredPassword;

    @Test
    @Description("Успешная регистрация")
    public void testSuccessfulRegistration() {
        registerPage.open();
        registeredEmail = UUID.randomUUID().toString() + "@test.com";
        registeredPassword = "123456";
        registerPage.register("Test User", registeredEmail, registeredPassword);

        assertTrue("Должно было перенаправить на страницу логина",
                registerPage.isLoginFormOpened());
    }

    @Test
    @Description("Ошибка для некорректного пароля (менее 6 символов)")
    public void testIncorrectPasswordError() {
        registerPage.open();
        registerPage.register("Test User", "test@test.com", "123");

        assertTrue("Должно появиться сообщение 'Некорректный пароль'",
                registerPage.isWrongPasswordErrorDisplayed());
    }

    @After
    public void cleanUpRegisteredUser() {
        if (registeredEmail != null && registeredPassword != null) {
            User user = new User(registeredEmail, registeredPassword, "Test User");
            Response loginResponse = userClient.login(user);
            String token = loginResponse.jsonPath().getString("accessToken");
            if (token != null) {
                userClient.deleteUser(token);
            }
        }
    }
}