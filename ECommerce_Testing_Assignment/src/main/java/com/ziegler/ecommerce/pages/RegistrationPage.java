package com.ziegler.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage extends BasePage {

    // Registration fields on automationteststore (Account -> Register)
    private final By firstName = By.id("AccountFrm_firstname");
    private final By lastName = By.id("AccountFrm_lastname");
    private final By email = By.id("AccountFrm_email");
    private final By telephone = By.id("AccountFrm_telephone");
    private final By address1 = By.id("AccountFrm_address_1");
    private final By city = By.id("AccountFrm_city");
    private final By zip = By.id("AccountFrm_postcode");
    private final By country = By.id("AccountFrm_country_id");
    private final By region = By.id("AccountFrm_zone_id");
    private final By password = By.id("AccountFrm_password");
    private final By confirm = By.id("AccountFrm_confirm");
    private final By agree = By.id("AccountFrm_agree");
    private final By continueBtn = By.cssSelector("button[title='Continue']");

    private final By errorMsg = By.cssSelector(".alert.alert-error, .text-danger, .help-block");

    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    public void fillAll(String fn, String ln, String em, String tel, String addr, String c, String z, String countryText, String regionText, String pwd, boolean leaveOneRequiredEmpty) {
        type(firstName, fn);
        type(lastName, ln);
        type(email, em);
        type(telephone, tel);
        type(address1, addr);
        type(city, c);
        type(zip, z);
        // select country and region via JS (to avoid Select timing issues)
        js("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('change'));", waitVisible(country), "222"); // UK often 222
        js("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('change'));", waitVisible(region), "");

        if (!leaveOneRequiredEmpty) {
            type(password, pwd);
            type(confirm, pwd);
        }
        // agree terms if present
        try { click(agree); } catch (Exception ignored) {}
    }

    public void submit() {
        click(continueBtn);
    }

    public boolean isValidationErrorVisible() {
        try {
            waitVisible(errorMsg);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
