package utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class WaitUtils {
    private static final Logger logger = LogManager.getLogger(WaitUtils.class);
    private WebDriver driver;
    private WebDriverWait wait;

    public WaitUtils(WebDriver driver, long timeoutSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    public WebElement waitForElementVisibility(By locator) {
        logger.info("[WaitUtils] Waiting for element visibility: " + locator);
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (Exception e) {
            logger.warn("[WaitUtils] Element not visible within timeout: " + locator);
            throw e;
        }
    }

    public WebElement waitForElementClickable(By locator) {
        logger.info("[WaitUtils] Waiting for element to be clickable: " + locator);
        try {
            return wait.until(ExpectedConditions.elementToBeClickable(locator));
        } catch (Exception e) {
            logger.warn("[WaitUtils] Element not clickable within timeout: " + locator);
            throw e;
        }
    }

    public WebElement waitForElementPresence(By locator) {
        logger.info("[WaitUtils] Waiting for element presence: " + locator);
        try {
            return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        } catch (Exception e) {
            logger.warn("[WaitUtils] Element not present within timeout: " + locator);
            throw e;
        }
    }

    public boolean waitForElementInvisibility(By locator) {
        logger.info("[WaitUtils] Waiting for element invisibility: " + locator);
        try {
            return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
        } catch (Exception e) {
            logger.warn("[WaitUtils] Element still visible after timeout: " + locator);
            return false;
        }
    }

    public boolean waitForTextPresence(By locator, String text) {
        logger.info("[WaitUtils] Waiting for text presence: " + text);
        try {
            return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
        } catch (Exception e) {
            logger.warn("[WaitUtils] Text not found within timeout: " + text);
            return false;
        }
    }
}