package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    By categoryList = By.cssSelector("ul.top-menu > li > a");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public List<WebElement> getAllCategories() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(categoryList));
    }

    public List<String> getCategoryNames() {
        List<String> names = new ArrayList<>();
        for (WebElement cat : getAllCategories()) {
            names.add(cat.getText());
        }
        return names;
    }

    public void clickRandomCategory() {
        Random r = new Random();
        List<WebElement> categories = getAllCategories();
        int index = r.nextInt(categories.size());
        WebElement selected = categories.get(index);

        // Scroll element into view
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", selected);

        // Hover using Actions
        Actions action = new Actions(driver);
        action.moveToElement(selected).perform();

        // Wait until clickable
        wait.until(ExpectedConditions.elementToBeClickable(selected));

        // Now click
        selected.click();
    }
}
