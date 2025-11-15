package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.RegistrationPage;

public class RegistrationNegativeTest extends BaseTest {

    @Test
    public void verifyRegistrationErrorMessage() {
        RegistrationPage reg = new RegistrationPage(driver);

        reg.open();

        reg.setFirstName(""); // required empty
        reg.setLastName("Tester");
        reg.setEmail("test@test.com");
        reg.setPassword("12345");
        reg.setConfirmPassword("12345");

        reg.clickRegister();

        String msg = reg.getErrorMessage();
        System.out.println("Error Message: " + msg);

        Assert.assertTrue(
                msg.contains("First name is required"),
                "Validation message not shown!"
        );
    }
}
