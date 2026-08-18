package org.example.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class PersonalAccountPage extends BasePage {
    public PersonalAccountPage(WebDriver driver) {
        super(driver);
    }

    @Step("Проверить, что открыта страница профиля")
    public boolean isProfilePageOpened() {
        return driver.getCurrentUrl().contains("/account/profile");
    }
}