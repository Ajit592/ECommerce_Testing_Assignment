package com.ziegler.ecommerce.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {
    private static final ThreadLocal<WebDriver> tl = new ThreadLocal<>();

    public static void init() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        WebDriver driver = new ChromeDriver(options); // Selenium Manager will resolve driver
        tl.set(driver);
    }

    public static WebDriver get() {
        return tl.get();
    }

    public static void quit() {
        WebDriver d = tl.get();
        if (d != null) {
            d.quit();
            tl.remove();
        }
    }
}
