# ECommerce Testing Assignment

Automation of dynamic e-commerce flows on **https://automationteststore.com/** using **Java + Selenium WebDriver + TestNG**.

## ✨ What’s Included
- Page Object Model (POM)
- WebDriverWait (no Thread.sleep)
- CSV-driven registration data
- Random category & product selection
- Cart and checkout assertions
- Negative validation scenario (screenshot on failure)
- Auto-generated `report.txt` summary
- TestNG Listener for screenshots on failures

## 📦 Requirements
- JDK 17+
- Maven 3.8+
- Google Chrome (latest) — Selenium Manager will resolve the driver automatically

## ▶️ How to Run
```bash
# 1) Import into IntelliJ/Eclipse OR run from terminal
mvn -q -Dtest=com.ziegler.ecommerce.tests.ECommerceFlowTest test

# OR run the whole suite (uses testng.xml)
mvn -q test
```

> Screenshots (on failure) are saved under `./screenshots/`.
> A summary `report.txt` is created at project root after the suite finishes.

## 🧪 Test Flow
1. Open homepage, discover categories dynamically, enter a random category.
2. Verify at least 3 products are visible.
3. Randomly add 2 products to cart, track name/price/qty/url.
4. Verify cart shows both items and correct totals.
5. Proceed to checkout, start registration using data from `testdata.csv`.
6. Negative test: submit form with a missing required field → assert error and capture screenshot.

## ⚙️ Config
- Update `testdata.csv` if needed.
- Headless mode can be enabled via `-Dheadless=true`.
- Default timeout is 15s (WebDriverWait).

## 📁 Structure
```
ECommerce_Testing_Assignment/
├── src/
│   ├── main/java/com/ziegler/ecommerce/pages/...
│   ├── main/java/com/ziegler/ecommerce/utils/...
│   └── test/java/com/ziegler/ecommerce/tests/...
├── screenshots/
├── testdata.csv
├── testng.xml
├── pom.xml
└── report.txt
```

## 🔒 Notes
- This project is for the Ziegler Aerospace internship assignment.
- Selectors aim to be resilient, but the public demo site can change. Update locators if needed.
