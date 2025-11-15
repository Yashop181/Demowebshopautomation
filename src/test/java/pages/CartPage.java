package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    private WebDriver driver;

    private By cartItems = By.cssSelector("table.cart tbody tr");
    private By quantity = By.cssSelector("input.qty-input");
    private By price = By.cssSelector("span.product-unit-price");
    private By total = By.cssSelector("span.product-subtotal");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        // Navigate to cart page to ensure elements exist
        driver.get("https://demowebshop.tricentis.com/cart");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartItems));
    }

    public int getItemsCount() {
        List<WebElement> rows = driver.findElements(cartItems);
        return rows.size();
    }

    public String getItemPrice(int index) {
        return driver.findElements(price).get(index).getText().trim();
    }

    public String getItemTotal(int index) {
        return driver.findElements(total).get(index).getText().trim();
    }

    public String getItemQuantity(int index) {
        return driver.findElements(quantity).get(index).getAttribute("value").trim();
    }
}
