package org.example.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegisterPage extends BasePage {
    public static final String URL = "https://stellarburgers.education-services.ru/register";

    private final By nameInputBox = By.xpath(".//label[text()='Имя']/..//input");
    private final By emailInputBox = By.xpath(".//label[text()='Email']/..//input");
    private final By passwordInputBox = By.xpath(".//*[text()='Пароль']/..//input");
    private final By registerButton = By.xpath(".//button[text()='Зарегистрироваться']");
    private final By wrongPasswordMessage = By.xpath(".//p[text()='Некорректный пароль']");
    private final By loginLink = By.xpath(".//a[text()='Войти']");
    private final By registerFormTitle = By.xpath(".//main//h2[text()='Регистрация']");
    private final By loginFormTitle = By.xpath(".//*[text() = 'Вход']");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу регистрации")
    public void open() {
        driver.get(URL);
        waitForRegisterFormLoading();
    }

    @Step("Ожидать загрузку формы регистрации")
    public void waitForRegisterFormLoading() {
        new WebDriverWait(driver, 10).until(
                ExpectedConditions.visibilityOfElementLocated(registerFormTitle)
        );
    }

    @Step("Зарегистрировать пользователя с email: {email}")
    public void register(String name, String email, String password) {
        driver.findElement(nameInputBox).sendKeys(name);
        driver.findElement(emailInputBox).sendKeys(email);
        driver.findElement(passwordInputBox).sendKeys(password);
        driver.findElement(registerButton).click();
    }

    @Step("Кликнуть по ссылке «Войти»")
    public void clickLoginLink() {
        new WebDriverWait(driver, 10).until(
                ExpectedConditions.elementToBeClickable(loginLink)
        ).click();
    }

    @Step("Проверить отображение ошибки некорректного пароля")
    public boolean isWrongPasswordErrorDisplayed() {
        return driver.findElement(wrongPasswordMessage).isDisplayed();
    }

    @Step("Проверить, что открылась форма входа")
    public boolean isLoginFormOpened() {
        try {
            new WebDriverWait(driver, 10).until(
                    ExpectedConditions.visibilityOfElementLocated(loginFormTitle)
            );
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}