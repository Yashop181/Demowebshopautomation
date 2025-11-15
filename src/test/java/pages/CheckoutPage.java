package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    WebDriver driver;

    By registerButton = By.cssSelector("a.ico-register");
    By genderMale = By.cssSelector("input#gender-male");
    By firstName = By.id("FirstName");
    By lastName = By.id("LastName");
    By email = By.id("Email");
    By password = By.id("Password");
    By confirmPassword = By.id("ConfirmPassword");
    By registerSubmit = By.id("register-button");
    By continueButton = By.cssSelector("div[class='buttons'] input.register-continue-button");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickRegister() {
        driver.findElement(registerButton).click();
    }

    public void registerUser(String f, String l, String e, String p) {
        driver.findElement(genderMale).click();
        driver.findElement(firstName).sendKeys(f);
        driver.findElement(lastName).sendKeys(l);
        driver.findElement(email).sendKeys(e);
        driver.findElement(password).sendKeys(p);
        driver.findElement(confirmPassword).sendKeys(p);
        driver.findElement(registerSubmit).click();
    }

    public void continueAfterRegister() {
        driver.findElement(continueButton).click();
    }
}
