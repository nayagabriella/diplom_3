package org.example.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ForgotPasswordPage extends BasePage {
    public static final String URL = "https://stellarburgers.education-services.ru/forgot-password";

    private final By loginLink = By.xpath(".//a[text()='Войти']");
    private final By forgotPasswordTitle = By.xpath(".//h2[text()='Восстановление пароля']");

    public ForgotPasswordPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу восстановления пароля")
    public void open() {
        driver.get(URL);
        new WebDriverWait(driver, 10).until(
                ExpectedConditions.visibilityOfElementLocated(forgotPasswordTitle)
        );
    }

    @Step("Кликнуть по ссылке «Войти»")
    public void clickLoginLink() {
        new WebDriverWait(driver, 10).until(
                ExpectedConditions.elementToBeClickable(loginLink)
        ).click();
    }
}