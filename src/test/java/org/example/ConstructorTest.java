package org.example;

import io.qameta.allure.Description;
import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class ConstructorTest extends BaseTest {

    @Test
    @Description("Переход к разделу Булки")
    public void testTransitionToBuns() {
        constructorPage.open();
        constructorPage.clickSaucesTab();
        constructorPage.clickBunsTab();

        assertTrue("Вкладка Булки должна быть активной", constructorPage.isBunsTabActive());
    }

    @Test
    @Description("Переход к разделу Соусы")
    public void testTransitionToSauces() {
        constructorPage.open();
        constructorPage.clickSaucesTab();

        assertTrue("Вкладка Соусы должна быть активной", constructorPage.isSaucesTabActive());
    }

    @Test
    @Description("Переход к разделу Начинки")
    public void testTransitionToFillings() {
        constructorPage.open();
        constructorPage.clickFillingsTab();

        assertTrue("Вкладка Начинки должна быть активной", constructorPage.isFillingsTabActive());
    }
}