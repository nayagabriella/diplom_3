package org.example.pages;

import org.openqa.selenium.WebDriver;

public class PersonalAccountPage extends BasePage {
    public PersonalAccountPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProfilePageOpened() {
        return driver.getCurrentUrl().contains("/account/profile");
    }
}