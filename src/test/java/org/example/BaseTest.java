package org.example;

import org.example.pages.*;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import io.restassured.response.Response;

import java.util.concurrent.TimeUnit;

public class BaseTest {
    protected WebDriver driver;
    protected MainPage mainPage;
    protected LoginPage loginPage;
    protected RegisterPage registerPage;
    protected ForgotPasswordPage forgotPasswordPage;
    protected ConstructorPage constructorPage;
    protected PersonalAccountPage personalAccountPage;

    protected UserClient userClient;
    protected User testUser;
    protected String accessToken;

    @Before
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");
        driver = WebDriverFactory.getDriver(browser);
        driver.manage().window().maximize();
        // Неявное ожидание задается один раз для всего проекта
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
        forgotPasswordPage = new ForgotPasswordPage(driver);
        constructorPage = new ConstructorPage(driver);
        personalAccountPage = new PersonalAccountPage(driver);

        userClient = new UserClient();
    }

    // Создание уникального пользователя через API перед тестом
    protected void createTestUserViaApi() {
        String email = java.util.UUID.randomUUID().toString() + "@test.com";
        testUser = new User(email, "123456", "Test User");
        userClient.register(testUser);
        Response loginResponse = userClient.login(testUser);
        accessToken = loginResponse.jsonPath().getString("accessToken");
    }

    // Удаление пользователя через API после теста
    protected void deleteTestUserViaApi() {
        if (accessToken != null) {
            userClient.deleteUser(accessToken);
        }
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}