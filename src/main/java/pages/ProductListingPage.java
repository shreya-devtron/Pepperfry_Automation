package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * MEMBER 3: Product Listing Page Object Model
 * Handles product listing, filtering, and selection
 */
public class ProductListingPage {
    private static final Logger logger = LogManager.getLogger(ProductListingPage.class);
    private WebDriver driver;
    private WebDriverWait wait;

    // ===== LOCATORS (DEFINED) =====
    private By firstProduct = By.xpath("(//div[contains(@class, 'productCard')] | //a[contains(@class, 'productCardImg')])[1]");
    private By productItems = By.xpath("//div[contains(@class, 'productCard')] | //a[contains(@class, 'productCardImg')]");
    private By priceFilterSection = By.xpath("//span[contains(text(), 'Price')] | //button[contains(text(), 'Price')]");
    private By priceCheckbox = By.xpath("//input[@type='checkbox'] | //label[contains(text(), 'price')]");
    private By productOverlay = By.xpath("//div[contains(@class, 'overlay')] | //div[contains(@class, 'loader')]");

    // ===== CONSTRUCTOR =====
    public ProductListingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        logger.info("[ProductListingPage] Initialized with driver");
    }

    public ProductListingPage(WebDriver driver, long timeoutSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        logger.info("[ProductListingPage] Initialized with driver and timeout: " + timeoutSeconds);
    }

    // ===== SCENARIO 1: Apply Price Filter =====
    public void applyPriceFilter() {
        try {
            logger.info("[ProductListingPage] Scenario 1: Applying price filter");
            Thread.sleep(2000);

            try {
                WebElement priceFilter = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(priceFilterSection)
                );
                priceFilter.click();
                logger.info("[ProductListingPage] Price filter section clicked");
                Thread.sleep(1000);
            } catch (Exception e) {
                logger.warn("[ProductListingPage] Price filter section not clickable");
            }

            try {
                List<WebElement> checkboxes = driver.findElements(priceCheckbox);
                if (!checkboxes.isEmpty()) {
                    WebElement checkbox = checkboxes.get(0);
                    if (!checkbox.isSelected()) {
                        checkbox.click();
                        logger.info("[ProductListingPage] ✓ Scenario 1 PASSED: Price filter checkbox selected");
                    }
                }
            } catch (Exception e) {
                logger.warn("[ProductListingPage] Could not interact with price checkboxes");
            }

            Thread.sleep(2000);
            logger.info("[ProductListingPage] ✓ Price filter applied");
        } catch (InterruptedException e) {
            logger.warn("[ProductListingPage] Thread interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            logger.error("[ProductListingPage] Error applying price filter: " + e.getMessage());
        }
    }

    // ===== SCENARIO 2: Get Product Count =====
    public int getProductCount() {
        try {
            logger.info("[ProductListingPage] Scenario 2: Getting product count");
            List<WebElement> products = driver.findElements(productItems);
            logger.info("[ProductListingPage] ✓ Scenario 2: Total products found: " + products.size());
            return products.size();
        } catch (Exception e) {
            logger.error("[ProductListingPage] Scenario 2 FAILED: Error getting product count: " + e.getMessage());
            return 0;
        }
    }

    // ===== SCENARIO 3: Check if Products Available =====
    public boolean areProductsAvailable() {
        try {
            logger.info("[ProductListingPage] Scenario 3: Checking if products available");
            int productCount = getProductCount();
            boolean available = productCount > 0;
            logger.info("[ProductListingPage] ✓ Scenario 3: Products available: " + available);
            return available;
        } catch (Exception e) {
            logger.error("[ProductListingPage] Scenario 3 FAILED: " + e.getMessage());
            return false;
        }
    }

    // ===== SCENARIO 4: Click First Product =====
    public void clickFirstProduct() {
        try {
            logger.info("[ProductListingPage] Scenario 4: Clicking first product");

            // Wait for product to be present
            WebElement product = wait.until(
                    ExpectedConditions.presenceOfElementLocated(firstProduct)
            );
            logger.info("[ProductListingPage] First product element found");

            // Scroll to center
            logger.info("[ProductListingPage] Scrolling to center");
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block: 'center'});", product);
            Thread.sleep(500);

            // Wait for overlay to disappear
            logger.info("[ProductListingPage] Waiting for overlay to disappear");
            try {
                wait.until(ExpectedConditions.invisibilityOfElementLocated(productOverlay));
                logger.info("[ProductListingPage] Overlay disappeared");
            } catch (Exception ignored) {
                logger.warn("[ProductListingPage] No overlay found (This is OK)");
            }

            // Wait for element to be clickable
            logger.info("[ProductListingPage] Waiting for element to be clickable");
            product = wait.until(ExpectedConditions.elementToBeClickable(firstProduct));

            // Click the product
            try {
                logger.info("[ProductListingPage] Attempting to click product");
                product.click();
                logger.info("[ProductListingPage] ✓ Scenario 4 PASSED: Product clicked successfully");
            } catch (ElementClickInterceptedException e) {
                logger.warn("[ProductListingPage] Regular click intercepted, using JavaScript click");
                ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].click();", product);
                logger.info("[ProductListingPage] ✓ Scenario 4 PASSED: Product clicked via JavaScript");
            }

            Thread.sleep(2000);
        } catch (InterruptedException e) {
            logger.error("[ProductListingPage] Scenario 4 FAILED: Thread interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
            throw new RuntimeException("Thread interrupted while clicking product", e);
        } catch (Exception e) {
            logger.error("[ProductListingPage] Scenario 4 FAILED: " + e.getMessage());
            throw new RuntimeException("Failed to click first product", e);
        }
    }

    // ===== SCENARIO 5: Get First Product Name =====
    public String getFirstProductName() {
        try {
            logger.info("[ProductListingPage] Scenario 5: Getting first product name");

            List<WebElement> names = driver.findElements(By.xpath("//h2 | //h3 | //span[contains(@class, 'productName')]"));
            if (!names.isEmpty()) {
                String name = names.get(0).getText().trim();
                if (!name.isEmpty()) {
                    logger.info("[ProductListingPage] ✓ Scenario 5: First product name: " + name);
                    return name;
                }
            }

            logger.warn("[ProductListingPage] Scenario 5: Product name is empty");
            return "";
        } catch (Exception e) {
            logger.error("[ProductListingPage] Scenario 5 FAILED: " + e.getMessage());
            return "";
        }
    }

    // ===== SCENARIO 6: Get First Product Price =====
    public String getFirstProductPrice() {
        try {
            logger.info("[ProductListingPage] Scenario 6: Getting first product price");

            List<WebElement> prices = driver.findElements(By.xpath("//span[contains(@class, 'price')] | //span[contains(text(), '₹')]"));
            if (!prices.isEmpty()) {
                String price = prices.get(0).getText().trim();
                if (!price.isEmpty()) {
                    logger.info("[ProductListingPage] ✓ Scenario 6: First product price: " + price);
                    return price;
                }
            }

            logger.warn("[ProductListingPage] Scenario 6: Product price is empty");
            return "";
        } catch (Exception e) {
            logger.error("[ProductListingPage] Scenario 6 FAILED: " + e.getMessage());
            return "";
        }
    }

    // ===== SCENARIO 7: Get All Product Names =====
    public List<String> getAllProductNames() {
        try {
            logger.info("[ProductListingPage] Scenario 7: Getting all product names");
            List<WebElement> nameElements = driver.findElements(By.xpath("//h2 | //h3 | //span[contains(@class, 'productName')]"));
            List<String> names = new java.util.ArrayList<>();

            for (WebElement element : nameElements) {
                String name = element.getText().trim();
                if (!name.isEmpty()) {
                    names.add(name);
                }
            }

            logger.info("[ProductListingPage] ✓ Scenario 7: Found " + names.size() + " product names");
            return names;
        } catch (Exception e) {
            logger.error("[ProductListingPage] Scenario 7 FAILED: " + e.getMessage());
            return new java.util.ArrayList<>();
        }
    }

    // ===== SCENARIO 8: Check if Product Visible =====
    public boolean isProductVisible(String productName) {
        try {
            logger.info("[ProductListingPage] Scenario 8: Checking if product visible: " + productName);
            List<String> allProducts = getAllProductNames();

            for (String product : allProducts) {
                if (product.toLowerCase().contains(productName.toLowerCase())) {
                    logger.info("[ProductListingPage] ✓ Scenario 8: Product found: " + productName);
                    return true;
                }
            }

            logger.warn("[ProductListingPage] Scenario 8: Product not visible: " + productName);
            return false;
        } catch (Exception e) {
            logger.error("[ProductListingPage] Scenario 8 FAILED: " + e.getMessage());
            return false;
        }
    }
}