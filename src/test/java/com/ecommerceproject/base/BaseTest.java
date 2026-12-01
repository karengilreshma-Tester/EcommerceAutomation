
package com.ecommerceproject.base;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.ecommerceproject.utils.ExcelUtils;

public class BaseTest {

    public static WebDriver driver;
    public static WebDriverWait wait;

    protected final String loginURL =
            "https://practice.qabrains.com/ecommerce/login";

    private static final String HOME_URL =
            "https://practice.qabrains.com/ecommerce";

    // =====================================
    // 1. Browser Setup
    // =====================================

    @BeforeSuite
    public void setUp() {

        if (driver == null) {

            driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.manage().timeouts()
                    .implicitlyWait(Duration.ofSeconds(0));

            wait = new WebDriverWait(
                    driver, Duration.ofSeconds(20));

            driver.get(loginURL);

            System.out.println("Browser launched successfully.");
        }
    }

    // =====================================
    // 2. Wait for Page Loading
    // =====================================

    public void waitForPageLoad() {

        wait.until(webDriver ->
                ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState")
                .equals("complete"));
    }

    // =====================================
    // 3. Reusable Login Method
    // =====================================

    public void login() throws Exception {

        // Check whether user is already logged in
        if (driver.getCurrentUrl().matches(".*/ecommerce/?$")) {

            System.out.println(
                    "User is already logged in. Skipping login.");

            return;
        }

        // Navigate to login page only if required
        if (!driver.getCurrentUrl().contains("/ecommerce/login")) {

            driver.get(loginURL);
        }

        waitForPageLoad();

        // Wait for either successful home-page redirect
        // or the login email field to appear
        wait.until(d ->
                d.getCurrentUrl().matches(".*/ecommerce/?$")
                || !d.findElements(By.id("email")).isEmpty()
        );

        // Website may redirect an authenticated user to home
        if (driver.getCurrentUrl().matches(".*/ecommerce/?$")) {

            System.out.println(
                    "User is already logged in. Skipping login.");

            return;
        }

        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Page Title: " + driver.getTitle());

        // Read login credentials from Excel
        ExcelUtils excel = new ExcelUtils();

       
        String username = "test@qabrains.com";
        String password = "Password123";
        // Locate Email Field
        WebElement email = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("email")));

        email.click();
        email.clear();
        email.sendKeys(username);

        // Verify Email Entry
        String enteredEmail = email.getAttribute("value");

        System.out.println("Expected Email: " + username);
        System.out.println("Entered Email: " + enteredEmail);

        // JavaScript fallback if email entry fails
        if (!username.equals(enteredEmail)) {

            JavascriptExecutor js =
                    (JavascriptExecutor) driver;

            js.executeScript(
                    "let element = document.getElementById('email');" +
                    "let setter = Object.getOwnPropertyDescriptor(" +
                    "HTMLInputElement.prototype, 'value').set;" +
                    "setter.call(element, arguments[0]);" +
                    "element.dispatchEvent(new Event('input', {bubbles:true}));" +
                    "element.dispatchEvent(new Event('change', {bubbles:true}));",
                    username
            );

            enteredEmail = email.getAttribute("value");

            System.out.println(
                    "Email after retry: " + enteredEmail);
        }

        if (!username.equals(enteredEmail)) {

            throw new RuntimeException(
                    "Email field was not populated correctly.");
        }

        // Locate Password Field
        WebElement passwordField = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.name("password")));

        passwordField.clear();
        passwordField.sendKeys(password);

        System.out.println("Password entered successfully.");

        // Locate Login Button
        WebElement loginButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("button[type='submit']")));

        loginButton.click();

        // Wait for successful redirection
        try {

            wait.until(ExpectedConditions.urlMatches(
                    ".*/ecommerce/?$"));

        } catch (TimeoutException e) {

            throw new RuntimeException(
                    "Login failed. Current URL: "
                    + driver.getCurrentUrl(), e);
        }

        System.out.println(
                "Login successful: " + driver.getCurrentUrl());
    }

    // =====================================
    // 4. Ensure User Is Logged In
    // =====================================

    public void ensureLoggedIn() throws Exception {

        System.out.println("Checking login status...");

        System.out.println(
            "Current URL before login: " + driver.getCurrentUrl()
        );

        if (driver.getCurrentUrl().matches(".*/ecommerce/?$")) {

            System.out.println("Already logged in.");
            return;
        }

        System.out.println("User is not logged in.");
        System.out.println("Calling login method...");

        login();

        System.out.println(
            "URL after login: " + driver.getCurrentUrl()
        );
    }

    // =====================================
    // 5. Browser Teardown
    // =====================================

    @AfterSuite
    public void tearDown() {

        if (driver != null) {

            driver.quit();

            driver = null;
            wait = null;

            System.out.println(
                    "Browser closed successfully.");
        }
    }
    

public void clickAndHandleWindow(By locator) {

    String parentWindow = driver.getWindowHandle();
    String parentUrl = driver.getCurrentUrl();

    Set<String> oldWindows = driver.getWindowHandles();

    WebElement link = wait.until(
        ExpectedConditions.elementToBeClickable(locator)
    );

    ((JavascriptExecutor) driver).executeScript(
        "arguments[0].scrollIntoView({block:'center'});",
        link
    );

    link.click();

    try {
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(d -> 
                d.getWindowHandles().size() > oldWindows.size()
                || !d.getCurrentUrl().equals(parentUrl)
            );

        Set<String> newWindows = driver.getWindowHandles();

        if (newWindows.size() > oldWindows.size()) {

            for (String window : newWindows) {
                if (!oldWindows.contains(window)) {
                    driver.switchTo().window(window);
                    break;
                }
            }

            System.out.println("New window opened.");
        } else {
            System.out.println("Link opened in the same window.");
        }

        System.out.println("Page title: " + driver.getTitle());
        System.out.println("Current URL: " + driver.getCurrentUrl());

    } finally {

        Set<String> currentWindows = driver.getWindowHandles();

        if (currentWindows.size() > oldWindows.size()) {
            for (String window : currentWindows) {
                if (!oldWindows.contains(window)) {
                    driver.switchTo().window(window);
                    driver.close();
                    break;
                }
            }
        }

        driver.switchTo().window(parentWindow);

        if (!driver.getCurrentUrl().equals(parentUrl)) {
            driver.navigate().back();
        }

        wait.until(ExpectedConditions.urlToBe(parentUrl));
    }
}

}
