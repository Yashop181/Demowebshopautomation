package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CategoryPage {

    private WebDriver driver;
    private By productItems = By.cssSelector("div.product-item");

    public CategoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public List<WebElement> getAllProducts() {
        return driver.findElements(productItems);
    }

    public WebElement getRandomProduct(List<WebElement> excluded) {
        List<WebElement> products = getAllProducts();
        products.removeAll(excluded);  // avoid picking already added products
        int index = (int) (Math.random() * products.size());
        return products.get(index);
    }

    public String getCategoryTitle() {
        return driver.findElement(By.cssSelector("div.page-title h1")).getText().trim();
    }

    public int getProductCount() {
        return getAllProducts().size();
    }

    public void waitForProductsVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productItems));
    }
}
