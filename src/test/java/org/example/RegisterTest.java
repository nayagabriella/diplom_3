package org.example;

import io.qameta.allure.Description;
import org.junit.Test;

import java.util.UUID;

import static org.junit.Assert.assertTrue;

public class RegisterTest extends BaseTest {

    @Test
    @Description("Успешная регистрация")
    public void testSuccessfulRegistration() {
        registerPage.open();
        String randomEmail = UUID.randomUUID().toString() + "@test.com";
        registerPage.register("Test User", randomEmail, "123456");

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
}