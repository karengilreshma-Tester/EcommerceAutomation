package com.ecommerceproject.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogoutPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By profile = By.xpath("//span[text()='test@qabrains.com']");
    private By logout = By.xpath("//div[contains(text(),'Log out')]");
    private By confirmLogout = By.xpath("//button[normalize-space()='Logout']");
    private By backToHome = By.xpath("//*[normalize-space()='Back to home']");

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