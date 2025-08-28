package com.ziegler.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage extends BasePage {

    private final By cartLinkTop = By.cssSelector("a[href*='checkout/cart']");
    private final By cartRows = By.cssSelector("#cart .table tr");
    private final By productNameCell = By.cssSelector("td:nth-child(2) a");
    private final By productPriceCell = By.cssSelector("td:nth-child(4)");
    private final By productTotalCell = By.cssSelector("td:nth-child(6)");
    private final By checkoutBtn = By.cssSelector("a[href*='checkout/step_1'], a.btn.btn-primary");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void openFromTopBar() {
        // Try a few common selectors for this site
        try {
            click(By.cssSelector("ul#cart_menu a[href*='checkout/cart']"));
        } catch (Exception e) {
            try { click(cartLinkTop); } catch (Exception ignored) {}
        }
    }

    public int getItemCount() {
        List<WebElement> rows = driver.findElements(cartRows);
        return Math.max(0, rows.size() - 1); // minus header
    }

    public boolean containsProductByName(String name) {
        for (WebElement row : driver.findElements(cartRows)) {
            try {
                String nm = row.findElement(productNameCell).getText().trim();
                if (nm.equalsIgnoreCase(name)) return true;
            } catch (Exception ignored) {}
        }
        return false;
    }

    public void proceedToCheckout() {
        try {
            click(checkoutBtn);
        } catch (Exception e) {
            // Fallback
            click(By.linkText("Checkout"));
        }
    }
}
