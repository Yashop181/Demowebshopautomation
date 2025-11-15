package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage {

    WebDriver driver;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    private By firstName = By.id("FirstName");
    private By lastName = By.id("LastName");
    private By email = By.id("Email");
    private By password = By.id("Password");
    private By confirmPassword = By.id("ConfirmPassword");
    private By registerBtn = By.id("register-button");
    private By errorMsg = By.cssSelector(".field-validation-error");

    public void open() {
        driver.get("https://demowebshop.tricentis.com/register");
    }

    public void setFirstName(String text) {
        driver.findElement(firstName).sendKeys(text);
    }

    public void setLastName(String text) {
        driver.findElement(lastName).sendKeys(text);
    }

    public void setEmail(String text) {
        driver.findElement(email).sendKeys(text);
    }

    public void setPassword(String text) {
        driver.findElement(password).sendKeys(text);
    }

    public void setConfirmPassword(String text) {
        driver.findElement(confirmPassword).sendKeys(text);
    }

    public void clickRegister() {
        driver.findElement(registerBtn).click();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMsg).getText();
    }
}
