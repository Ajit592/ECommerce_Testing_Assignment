package com.ziegler.ecommerce.tests;

import com.ziegler.ecommerce.pages.*;
import com.ziegler.ecommerce.utils.CSVReaderUtil;
import com.ziegler.ecommerce.utils.DriverFactory;
import com.ziegler.ecommerce.utils.ReportManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.util.*;

public class ECommerceFlowTest {

    private WebDriver driver;
    private final List<Map<String, String>> cartItems = new ArrayList<>();

    @BeforeClass
    public void setup(org.testng.ITestContext ctx) {
        DriverFactory.init();
        driver = DriverFactory.get();
        ctx.setAttribute("driver", driver);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quit();
    }

    @Test(priority = 1, description = "Homepage & Category Verification")
    public void testHomepageAndCategory() {
        HomePage home = new HomePage(driver);
        home.open();
        List<String> categories = home.getAllCategoryNames();
        ReportManager.log("Detected categories: " + categories);
        Assert.assertTrue(categories.size() > 0, "No categories detected on homepage");
        home.openRandomCategory();

        CategoryPage category = new CategoryPage(driver);
        int count = category.visibleProductCount();
        ReportManager.log("Visible products in category: " + count);
        Assert.assertTrue(count >= 3, "Expected at least 3 products");
    }

    @Test(priority = 2, description = "Randomly add 2 products to cart", dependsOnMethods = "testHomepageAndCategory")
    public void testAddProductsToCart() {
        CategoryPage category = new CategoryPage(driver);
        int toAdd = 2;
        int success = 0;
        for (int i = 0; i < 6 && success < toAdd; i++) { // try a few attempts
            try {
                Map<String, String> info = category.addRandomProductToCart();
                cartItems.add(info);
                ReportManager.log("Added to cart: " + info);
                success++;
                // small wait for cart badge to update
                try { Thread.sleep(500); } catch (InterruptedException ignored) {}
            } catch (Exception e) {
                ReportManager.log("Skip item (OOS or button missing): " + e.getMessage());
            }
        }
        Assert.assertEquals(success, toAdd, "Did not add required number of products");
    }

    @Test(priority = 3, description = "Verify cart contents and totals", dependsOnMethods = "testAddProductsToCart")
    public void testCartAndTotals() {
        CartPage cart = new CartPage(driver);
        cart.openFromTopBar();
        Assert.assertTrue(cart.getItemCount() >= 2, "Cart should have at least 2 items");

        for (Map<String, String> item : cartItems) {
            Assert.assertTrue(cart.containsProductByName(item.get("name")), "Cart missing: " + item.get("name"));
            // Extract numeric price if possible
            try {
                String priceText = item.get("price").replaceAll("[^0-9.]", "");
                double price = priceText.isEmpty() ? 0.0 : Double.parseDouble(priceText);
                com.ziegler.ecommerce.utils.ReportManager.addCost(price);
            } catch (Exception ignored) {}
        }

        cart.proceedToCheckout();
    }

    @Test(priority = 4, description = "Negative registration validation screenshot", dependsOnMethods = "testCartAndTotals")
    public void testNegativeRegistrationValidation() {
        RegistrationPage reg = new RegistrationPage(driver);
        Map<String, String> row = CSVReaderUtil.firstRow(CSVReaderUtil.projectPath("testdata.csv"));

        String email = row.get("email").replace("{ts}", String.valueOf(System.currentTimeMillis()));
        reg.fillAll(
                row.get("firstName"),
                row.get("lastName"),
                email,
                row.get("telephone"),
                row.get("address1"),
                row.get("city"),
                row.get("zip"),
                row.get("country"),
                row.get("region"),
                row.get("password"),
                true // leaveOneRequiredEmpty (password)
        );
        reg.submit();
        Assert.assertTrue(reg.isValidationErrorVisible(), "Expected validation error to be visible");
    }
}
