package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

    private WebDriver driver;

    private By productName = By.cssSelector("div.product-name h1");
    private By price = By.cssSelector("div[class='prices'] span");
    private By addToCartButton = By.cssSelector("input[value='Add to cart']");
    private By cartQty = By.cssSelector("a.ico-cart span.cart-qty");
    private By successOverlay = By.cssSelector(".bar-notification.success");
    private By continueShoppingButton = By.cssSelector(".bar-notification .close"); // Close overlay to continue shopping

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getProductName() {
        String name = driver.findElement(productName).getText().trim();
        System.out.println("Product Name: " + name);
        return name;
    }

    public String getPrice() {
        String p = driver.findElement(price).getText().trim();
        System.out.println("Product Price: " + p);
        return p;
    }

    public String getCurrentURL() {
        String url = driver.getCurrentUrl();
        System.out.println("Product URL: " + url);
        return url;
    }

    public int getCartCount() {
        String text = driver.findElement(cartQty).getText();  // e.g., "(2)"
        int count = Integer.parseInt(text.replace("(", "").replace(")", "").trim());
        System.out.println("Current Cart Count: " + count);
        return count;
    }

    public boolean isAddToCartDisplayed() {
        boolean displayed = false;
        try {
            displayed = driver.findElement(addToCartButton).isDisplayed();
        } catch (Exception e) {
            System.out.println("Add to Cart button not displayed!");
        }
        System.out.println("Is Add To Cart Displayed: " + displayed);
        return displayed;
    }

    // Add product to cart and close overlay to continue shopping
    public boolean addToCart() {
        try {
            // Select required options if any
            List<WebElement> dropdowns = driver.findElements(By.cssSelector("select[id^='product_attribute_']"));
            for (WebElement dropdown : dropdowns) {
                Select select = new Select(dropdown);
                if (select.getOptions().size() > 1) {
                    select.selectByIndex(1);
                    System.out.println("Selected option for dropdown: " + dropdown.getAttribute("id"));
                }
            }

            // Click Add to Cart
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
            System.out.println("Clicking Add to Cart button...");

            // Wait for success notification
            wait.until(ExpectedConditions.visibilityOfElementLocated(successOverlay));

            // Close overlay (Continue Shopping)
            driver.findElement(continueShoppingButton).click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(successOverlay));

            Thread.sleep(500); // extra buffer

            return getCartCount() > 0;

        } catch (Exception e) {
            System.out.println("Failed to add product to cart!");
            e.printStackTrace();
            return false;
        }
    }

    public boolean waitForCartCount(int expectedCount) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            boolean success = wait.until(d -> getCartCount() >= expectedCount);
            System.out.println("Cart count reached expected value: " + success);
            return success;
        } catch (Exception e) {
            System.out.println("Timeout waiting for cart count: " + expectedCount);
            return false;
        }
    }
}
