package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;
    Actions actions;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        actions = new Actions(driver);
    }

    // Locators
    By closePopup = By.id("wzrk-cancel");
    By furnitureMenu = By.xpath("//span[text()='Furniture']");

    public void handlePopup() {

        // Close notification popup
        try {
            wait.until(ExpectedConditions.elementToBeClickable(closePopup)).click();
        } catch (Exception e) {}

        // Close login popup (if appears)
        try {
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(@class,'close')]"))).click();
        } catch (Exception e) {}

        // ESC fallback
        try {
            actions.sendKeys(Keys.ESCAPE).perform();
        } catch (Exception e) {}
    }

    public void clickFurniture() {

        WebElement furniture = wait.until(
                ExpectedConditions.visibilityOfElementLocated(furnitureMenu)
        );

        actions.moveToElement(furniture).perform();

        wait.until(ExpectedConditions.elementToBeClickable(furniture)).click();
    }
}