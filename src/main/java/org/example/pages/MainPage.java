package org.example.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MainPage extends BasePage {
    public static final String URL = "https://stellarburgers.education-services.ru/";

    private final By loginAccountButton = By.xpath("//button[text()='Войти в аккаунт']");
    private final By personalAccountLink = By.xpath("//p[contains(text(), 'Личный Кабинет')]/parent::a");
    private final By mainPageTitle = By.xpath("//h1[text()='Соберите бургер']");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть главную страницу")
    public void open() {
        driver.get(URL);
        new WebDriverWait(driver, 10).until(
                ExpectedConditions.visibilityOfElementLocated(mainPageTitle)
        );
    }

    @Step("Кликнуть по кнопке «Войти в аккаунт»")
    public void clickLoginAccountButton() {
        new WebDriverWait(driver, 10).until(
                ExpectedConditions.elementToBeClickable(loginAccountButton)
        ).click();
    }

    @Step("Кликнуть по кнопке «Личный Кабинет»")
    public void clickPersonalAccountLink() {
        new WebDriverWait(driver, 10).until(
                ExpectedConditions.elementToBeClickable(personalAccountLink)
        ).click();
        new WebDriverWait(driver, 10).until(
                ExpectedConditions.urlContains("/login")
        );
    }

    @Step("Проверить, видна ли кнопка «Войти в аккаунт»")
    public boolean isLoginButtonVisible() {
        try {
            return driver.findElement(loginAccountButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}