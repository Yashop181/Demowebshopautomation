package tests;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.CategoryPage;
import pages.CheckoutPage;
import pages.HomePage;
import pages.ProductPage;

public class CategoryTest extends BaseTest {

    @Test
    public void verifyCategoriesRandomClickAndCheckout() throws Exception {

        FileWriter fw = new FileWriter("src/test/resources/report.txt");

        // Initialize Home Page
        HomePage home = new HomePage(getDriver());

        // Log all categories
        fw.write("All Categories:\n");
        for (String cat : home.getCategoryNames()) {
            fw.write(cat + "\n");
        }

        // Click a random category
        home.clickRandomCategory();

        // Initialize Category Page
        CategoryPage category = new CategoryPage(getDriver());
        category.waitForProductsVisible();

        // Validate category title
        String title = category.getCategoryTitle();
        fw.write("\nSelected Category: " + title + "\n");
        Assert.assertTrue(title.length() > 0, "Category title is empty!");

        // Validate minimum product count
        int productCount = category.getProductCount();
        fw.write("Product Count: " + productCount + "\n");
        Assert.assertTrue(productCount >= 2, "Less than 2 products found!");

        // --- Product selection ---
        fw.write("\n--- Selected Products ---\n");

        int previousCartCount = 0;
        ProductPage pp;
        List<String> selectedProductPrices = new ArrayList<>();
        List<WebElement> selectedProducts = new ArrayList<>();

        for (int i = 1; i <= 2; i++) {

            WebElement product = category.getRandomProduct(selectedProducts);
            selectedProducts.add(product);

            String productUrl = product.findElement(By.cssSelector("h2.product-title a")).getAttribute("href");

            // Open product in new tab
            ((JavascriptExecutor) getDriver()).executeScript("window.open(arguments[0])", productUrl);

            // Switch to new tab
            ArrayList<String> tabs = new ArrayList<>(getDriver().getWindowHandles());
            getDriver().switchTo().window(tabs.get(1));

            pp = new ProductPage(getDriver());

            // Capture product details
            String name = pp.getProductName();
            String price = pp.getPrice();
            String url = pp.getCurrentURL();
            selectedProductPrices.add(price);

            fw.write("\nProduct " + i + ":\n");
            fw.write("Name: " + name + "\n");
            fw.write("Price: " + price + "\n");
            fw.write("URL: " + url + "\n");

            // Add to cart
            Assert.assertTrue(pp.isAddToCartDisplayed(), "Add to Cart button not found for " + name);
            pp.addToCart();

            // Wait for cart to increment
            boolean cartUpdated = pp.waitForCartCount(previousCartCount + 1);
            Assert.assertTrue(cartUpdated, "Cart did not increment for product " + i);
            previousCartCount = pp.getCartCount();

            fw.write("Added to Cart ✓ | Cart Count: " + previousCartCount + "\n");

            // Close tab and switch back to main
            getDriver().close();
            getDriver().switchTo().window(tabs.get(0));

            category.waitForProductsVisible();
        }

        // --- Cart Validation ---
        CartPage cart = new CartPage(getDriver());
        int cartItemCount = cart.getItemsCount();
        Assert.assertEquals(cartItemCount, 2, "Cart does not contain 2 items!");

        fw.write("\n--- Cart Details ---\n");
        double totalSum = 0.0;

        for (int i = 0; i < cartItemCount; i++) {
            String qty = cart.getItemQuantity(i);
            String price = cart.getItemPrice(i);
            String total = cart.getItemTotal(i);

            Assert.assertEquals(qty, "1", "Quantity mismatch for item " + (i + 1));
            Assert.assertEquals(price, selectedProductPrices.get(i), "Price mismatch for item " + (i + 1));

            double itemTotal = Double.parseDouble(total.replace("$", ""));
            totalSum += itemTotal;

            fw.write("Item " + (i + 1) + ": Price=" + price + " | Total=" + total + "\n");
        }

        fw.write("Expected Cart Total: $" + totalSum + "\n");

        // --- Checkout & Registration ---
        CheckoutPage checkout = new CheckoutPage(getDriver());
        checkout.clickRegister();

        String file = "src/test/resources/testdata.csv";
        BufferedReader br = new BufferedReader(new FileReader(file));

        String line;

        // ⭐ SKIP HEADER ROW
        br.readLine();

        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");

            checkout.registerUser(
                data[0].trim(),
                data[1].trim(),
                data[2].trim(),
                data[3].trim()
            );
        }

        br.close();

        checkout.continueAfterRegister();

        fw.write("\nCheckout reached. Registration completed. Stopped before payment.\n");
        fw.close();
    }
}
