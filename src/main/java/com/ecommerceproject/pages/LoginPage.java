
package com.ecommerceproject.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By emailField = By.id("email");
    private By passwordField = By.id("password");
    private By loginButton = By.cssSelector("button[type='submit']");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(20));
    }

    // Navigate to Login Page
    public void openLoginPage() {
        String loginUrl =
                "https://practice.qabrains.com/ecommerce/login";

        if (!driver.getCurrentUrl().equals(loginUrl)) {
            driver.get(loginUrl);
        }

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(emailField));
    }

    // Enter Email
    public void enterEmail(String email) {
        WebElement emailInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(emailField));

        emailInput.clear();
        emailInput.sendKeys(email);
    }

    // Enter Password
    public void enterPassword(String password) {
        WebElement passwordInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(passwordField));

        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    // Click Login
    public void clickLogin() {
        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(loginButton));

        button.click();
    }

    // Complete Login
    public void login(String email, String password) {
        openLoginPage();
        enterEmail(email);
        enterPassword(password);
        clickLogin();
    }

    // Get Current URL
    public String getCurrentURL() {
        return driver.getCurrentUrl();
    }

    // Get Page Title
    public String getPageTitle() {
        return driver.getTitle();
    }
}
