package org.example;

import io.qameta.allure.Description;
import org.junit.Before;
import org.junit.Test;

import java.util.UUID;

import static org.junit.Assert.assertTrue;

public class LoginTest extends BaseTest {

    private String testEmail;
    private String testPassword = "123456";

    @Before
    public void createTestUser() throws InterruptedException {
        registerPage.open();
        testEmail = UUID.randomUUID().toString() + "@test.com";
        registerPage.register("Test User", testEmail, testPassword);
        Thread.sleep(2000);
    }

    @Test
    @Description("Вход по кнопке «Войти в аккаунт» на главной")
    public void testLoginFromMainPageButton() {
        mainPage.open();
        mainPage.clickLoginAccountButton();

        loginPage.login(testEmail, testPassword);
        assertTrue("Пользователь должен быть авторизован", loginPage.isUserLoggedIn());
    }

    @Test
    @Description("Вход через кнопку «Личный кабинет»")
    public void testLoginFromPersonalAccountLink() {
        mainPage.open();
        mainPage.clickPersonalAccountLink();

        loginPage.login(testEmail, testPassword);
        assertTrue("Пользователь должен быть авторизован", loginPage.isUserLoggedIn());
    }

    @Test
    @Description("Вход через кнопку в форме регистрации")
    public void testLoginFromRegisterForm() {
        registerPage.open();
        registerPage.clickLoginLink();

        loginPage.login(testEmail, testPassword);
        assertTrue("Пользователь должен быть авторизован", loginPage.isUserLoggedIn());
    }

    @Test
    @Description("Вход через кнопку в форме восстановления пароля")
    public void testLoginFromForgotPasswordForm() {
        forgotPasswordPage.open();
        forgotPasswordPage.clickLoginLink();

        loginPage.login(testEmail, testPassword);
        assertTrue("Пользователь должен быть авторизован", loginPage.isUserLoggedIn());
    }
}