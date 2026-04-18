package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class ProductPage {

    WebDriver driver;
    WebDriverWait wait;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    By productName = By.xpath("//h1");
    By productPrice = By.xpath("//span[contains(@class,'price')]");
    By addToCart = By.xpath("//a[contains(text(),'Add to Cart')]");

    public String getProductName() {
        String name = wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).getText();
        System.out.println("Product Name: " + name);
        return name;
    }

    public String getProductPrice() {
        String price = wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice)).getText();
        System.out.println("Product Price: " + price);
        return price;
    }

    public void addToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCart)).click();
        System.out.println("Clicked Add to Cart");
    }
}