package com.ecommerceproject.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutCompletePage {

    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;

    // Constructor
    public CheckoutCompletePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.js = (JavascriptExecutor) driver;
    }

    // Locators
    private By completeHeading = By.xpath(
        "//div[@id='checkout-complete']//h3[normalize-space()='Checkout: Complete!']"
    );

    private By orderConfirmation = By.xpath(
        "//div[@id='checkout-complete']//h3[normalize-space()='Thank you for your order!']"
    );

    private By continueShoppingButton = By.xpath(
        "//div[@id='checkout-complete']//button[.//span[normalize-space()='Continue Shopping']]"
    );

    // Verify Checkout Complete page
    public boolean isCompletePageDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(completeHeading)
        ).isDisplayed();
    }

    // Verify order confirmation message
    public boolean isOrderConfirmationDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(orderConfirmation)
        ).isDisplayed();
    }

    // Get completion heading
    public String getCompleteHeading() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(completeHeading)
        ).getText().trim();
    }

    // Click Continue Shopping
    public void clickContinueShopping() {

        WebElement button = wait.until(
            ExpectedConditions.elementToBeClickable(continueShoppingButton)
        );

        js.executeScript(
            "arguments[0].scrollIntoView({block:'center'});", button
        );

        button.click();

        wait.until(
            ExpectedConditions.urlToBe(
                "https://practice.qabrains.com/ecommerce"
            )
        );
    }
}