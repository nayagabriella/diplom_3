package org.example;

import io.qameta.allure.Description;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class LoginTest extends BaseTest {

    @Before
    public void createTestUser() {
        createTestUserViaApi();
    }

    @Test
    @Description("Вход по кнопке «Войти в аккаунт» на главной")
    public void testLoginFromMainPageButton() {
        mainPage.open();
        mainPage.clickLoginAccountButton();

        loginPage.login(testUser.getEmail(), testUser.getPassword());
        assertTrue("Пользователь должен быть авторизован", loginPage.isUserLoggedIn());
    }

    @Test
    @Description("Вход через кнопку «Личный кабинет»")
    public void testLoginFromPersonalAccountLink() {
        mainPage.open();
        mainPage.clickPersonalAccountLink();

        loginPage.login(testUser.getEmail(), testUser.getPassword());
        assertTrue("Пользователь должен быть авторизован", loginPage.isUserLoggedIn());
    }

    @Test
    @Description("Вход через кнопку в форме регистрации")
    public void testLoginFromRegisterForm() {
        registerPage.open();
        registerPage.clickLoginLink();

        loginPage.login(testUser.getEmail(), testUser.getPassword());
        assertTrue("Пользователь должен быть авторизован", loginPage.isUserLoggedIn());
    }

    @Test
    @Description("Вход через кнопку в форме восстановления пароля")
    public void testLoginFromForgotPasswordForm() {
        forgotPasswordPage.open();
        forgotPasswordPage.clickLoginLink();

        loginPage.login(testUser.getEmail(), testUser.getPassword());
        assertTrue("Пользователь должен быть авторизован", loginPage.isUserLoggedIn());
    }

    @After
    public void cleanUp() {
        deleteTestUserViaApi();
    }
}