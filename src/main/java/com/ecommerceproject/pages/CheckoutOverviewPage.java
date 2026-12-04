package com.ecommerceproject.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutOverviewPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public CheckoutOverviewPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Locators
    private By itemTotal = By.xpath(
        "//p[contains(normalize-space(),'Item Total')]"
    );

    private By tax = By.xpath(
        "//p[contains(normalize-space(),'Tax')]"
    );

    private By grandTotal = By.xpath(
        "//p[starts-with(normalize-space(),'Total :')]"
    );

    private By finishButton = By.xpath(
        "//button[.//span[normalize-space()='Finish']]"
    );

    private By overviewHeading = By.xpath(
        "//h3[normalize-space()='Checkout: Overview']"
    );

    // Get Item Total
    public String getItemTotal() {

        String text = getAmount(itemTotal);

        return text.split(":")[1].trim();
    }

    // Get Tax
    public String getTax() {

        String text = getAmount(tax);

        return text.split(":")[1].trim();
    }

    // Get Grand Total
    public String getGrandTotal() {

        String text = getAmount(grandTotal);

        return text.split(":")[1].trim();
    }

    // Common method to retrieve amount
    private String getAmount(By locator) {

        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        );

        return element.getText().trim();
    }

    // Verify Checkout Overview page
    public boolean isOverviewPageDisplayed() {

        wait.until(
            ExpectedConditions.urlContains("checkout-overview")
        );

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(overviewHeading)
        ).isDisplayed();
    }

    public void clickFinish() {

        By finishButton = By.xpath(
            "//button[.//span[normalize-space()='Finish']]"
        );

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(20)
        );

        WebElement button = wait.until(
            ExpectedConditions.presenceOfElementLocated(finishButton)
        );

        // Scroll the Finish button into the center of the screen
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({block: 'center'});",
            button
        );

        // Wait until the button is clickable
        wait.until(
            ExpectedConditions.elementToBeClickable(finishButton)
        );

        // Click using JavaScript to avoid click interception
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].click();",
            button
        );
    }
}