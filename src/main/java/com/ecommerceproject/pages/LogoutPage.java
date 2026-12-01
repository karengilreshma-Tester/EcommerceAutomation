
package com.ecommerceproject.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogoutPage {

    WebDriver driver;
    WebDriverWait wait;

    // Locators
    By profile = By.xpath("//span[text()='test@qabrains.com']");
    By logout = By.xpath("//div[contains(text(),'Log out')]");
    By confirmLogout = By.xpath("//button[normalize-space()='Logout']");
    By backToHome = By.xpath("//*[normalize-space()='Back to home']");

    // Constructor
    public LogoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Click profile
    public void clickProfile() {
        wait.until(ExpectedConditions.elementToBeClickable(profile)).click();
    }

    // Click logout option
    public void clickLogout() {
        wait.until(ExpectedConditions.elementToBeClickable(logout)).click();

        wait.until(ExpectedConditions.elementToBeClickable(confirmLogout)).click();

        wait.until(ExpectedConditions.urlContains("/ecommerce/login"));
    }

    // Click Back to Home
    public void clickBackToHome() {
        wait.until(ExpectedConditions.elementToBeClickable(backToHome)).click();
    }
}
