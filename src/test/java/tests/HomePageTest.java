package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class HomePageTest extends BaseTest {

    @Test(priority = 1)
    public void verifyHomePageLoads() {

        HomePage home = new HomePage(driver);
        home.handlePopup();

        Assert.assertTrue(driver.findElement(By.tagName("body")).isDisplayed(),
                "Page not loaded");

    }

    @Test(priority = 2)
    public void verifyFurnitureNavigation() {

        HomePage home = new HomePage(driver);
        home.handlePopup();
        home.clickFurniture();

        Assert.assertTrue(driver.getCurrentUrl().contains("furniture"),
                "Navigation failed");
    }
}