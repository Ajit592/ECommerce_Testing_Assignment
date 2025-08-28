package com.ziegler.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class HomePage extends BasePage {

    private final By categoryLinks = By.cssSelector("ul.nav-pills.categories li a");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://automationteststore.com/");
    }

    public List<String> getAllCategoryNames() {
        List<String> names = new ArrayList<>();
        for (WebElement el : waitAllVisible(categoryLinks)) {
            names.add(el.getText().trim());
        }
        return names;
    }

    public void openRandomCategory() {
        List<WebElement> links = waitAllVisible(categoryLinks);
        if (links.isEmpty()) throw new RuntimeException("No categories available on Home Page");
        WebElement target = links.get(new Random().nextInt(links.size()));
        target.click();
    }
}
