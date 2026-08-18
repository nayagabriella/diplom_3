package org.example.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage extends BasePage {
    public static final String URL = "https://stellarburgers.education-services.ru/login";

    private final By emailInputBox = By.xpath(".//label[text()='Email']/..//input");
    private final By passwordInputBox = By.xpath(".//label[text()='Пароль']/..//input");
    private final By loginButton = By.xpath(".//button[text()='Войти']");
    private final By loginFormTitle = By.xpath("//h2[text()='Вход']");
    private final By loginAccountButton = By.xpath("//button[text()='Войти в аккаунт']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу входа")
    public void open() {
        driver.get(URL);
        waitForLoginFormLoading();
    }

    @Step("Ожидать загрузку формы входа")
    public void waitForLoginFormLoading() {
        WebDriverWait wait = new WebDriverWait(driver, 15);
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(loginFormTitle),
                ExpectedConditions.urlContains("/login")
        ));
        wait.until(ExpectedConditions.elementToBeClickable(emailInputBox));
    }

    @Step("Выполнить вход с логином: {email}")
    public void login(String email, String password) {
        waitForLoginFormLoading();
        driver.findElement(emailInputBox).sendKeys(email);
        driver.findElement(passwordInputBox).sendKeys(password);
        driver.findElement(loginButton).click();
    }

    @Step("Проверить, что пользователь авторизован")
    public boolean isUserLoggedIn() {
        try {
            new WebDriverWait(driver, 15).until(
                    ExpectedConditions.not(ExpectedConditions.urlContains("/login"))
            );
            new WebDriverWait(driver, 10).until(
                    ExpectedConditions.invisibilityOfElementLocated(loginAccountButton)
            );
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}