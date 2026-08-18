package org.example.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ConstructorPage extends BasePage {
    public static final String URL = "https://stellarburgers.education-services.ru/";

    private final By bunsTab = By.xpath("//span[text()='Булки']");
    private final By saucesTab = By.xpath("//span[text()='Соусы']");
    private final By fillingsTab = By.xpath("//span[text()='Начинки']");

    public ConstructorPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу конструктора")
    public void open() {
        driver.get(URL);
    }

    @Step("Кликнуть по вкладке «Булки»")
    public void clickBunsTab() {
        driver.findElement(bunsTab).click();
    }

    @Step("Кликнуть по вкладке «Соусы»")
    public void clickSaucesTab() {
        driver.findElement(saucesTab).click();
    }

    @Step("Кликнуть по вкладке «Начинки»")
    public void clickFillingsTab() {
        driver.findElement(fillingsTab).click();
    }

    private boolean isTabActive(By tabLocator) {
        WebElement tab = driver.findElement(tabLocator);
        WebElement container = tab.findElement(By.xpath("./parent::div"));
        String containerClass = container.getAttribute("class");
        return containerClass != null && containerClass.contains("current");
    }

    @Step("Проверить, что вкладка «Булки» активна")
    public boolean isBunsTabActive() {
        return isTabActive(bunsTab);
    }

    @Step("Проверить, что вкладка «Соусы» активна")
    public boolean isSaucesTabActive() {
        return isTabActive(saucesTab);
    }

    @Step("Проверить, что вкладка «Начинки» активна")
    public boolean isFillingsTabActive() {
        return isTabActive(fillingsTab);
    }
}