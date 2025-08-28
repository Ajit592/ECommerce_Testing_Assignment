package com.ziegler.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.*;

public class CategoryPage extends BasePage {

    private final By productTiles = By.cssSelector("div.fixed_wrapper div.thumbnail");
    private final By productName = By.cssSelector("a.prdocutname");
    private final By productPrice = By.cssSelector(".price");
    private final By addToCartButton = By.cssSelector("a.productcart");

    public CategoryPage(WebDriver driver) {
        super(driver);
    }

    public int visibleProductCount() {
        return waitAllVisible(productTiles).size();
    }

    public Map<String, String> addRandomProductToCart() {
        List<WebElement> tiles = waitAllVisible(productTiles);
        if (tiles.isEmpty()) throw new RuntimeException("No products found in category.");
        Collections.shuffle(tiles);
        for (WebElement tile : tiles) {
            try {
                WebElement nameEl = tile.findElement(productName);
                String name = nameEl.getText().trim();
                String href = nameEl.getAttribute("href");
                String price = tile.findElement(productPrice).getText().trim();

                WebElement addBtn = tile.findElement(addToCartButton);
                addBtn.click();
                Map<String, String> info = new HashMap<>();
                info.put("name", name);
                info.put("url", href);
                info.put("price", price);
                info.put("qty", "1");
                return info;
            } catch (Exception e) {
                // continue to next tile if button missing/out of stock
            }
        }
        throw new RuntimeException("Unable to add any product to cart (buttons may be missing or OOS).");
    }
}
