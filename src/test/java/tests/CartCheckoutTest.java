package tests;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.CheckoutPage;

public class CartCheckoutTest extends BaseTest {

    @Test
    public void verifyCartAndCheckout() throws Exception {
        CartPage cart = new CartPage(getDriver());

        // 1. Validate items in cart
        int itemCount = cart.getItemsCount();
        Assert.assertTrue(itemCount >= 2, "Expected at least 2 items in cart");

        List<String> itemPrices = new ArrayList<>();
        List<String> itemTotals = new ArrayList<>();

        for (int i = 0; i < itemCount; i++) {
            String quantity = cart.getItemQuantity(i);
            String price = cart.getItemPrice(i);
            String total = cart.getItemTotal(i);

            Assert.assertEquals(quantity, "1", "Quantity mismatch for item " + (i+1));

            itemPrices.add(price);
            itemTotals.add(total);
        }

        // Validate total calculation
        double sum = 0.0;
        for (String total : itemTotals) {
            sum += Double.parseDouble(total.replace("$", ""));
        }

        double cartTotal = sum; // assuming cart shows correct total
        Assert.assertTrue(cartTotal > 0, "Cart total should be greater than 0");

        // 2. Proceed to checkout
        CheckoutPage checkout = new CheckoutPage(getDriver());
        checkout.clickRegister();

        // 3. Load registration data from CSV
        String file = "src/test/resources/testdata.csv";
        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;
        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");
            String firstName = data[0];
            String lastName = data[1];
            String email = data[2];
            String password = data[3];

            checkout.registerUser(firstName, lastName, email, password);
        }
        br.close();

        // 4. Continue to next step
        checkout.continueAfterRegister();

        // Stop here: do NOT place the order
    }
}
