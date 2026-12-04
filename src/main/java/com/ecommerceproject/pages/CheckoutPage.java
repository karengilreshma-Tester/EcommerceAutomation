package com.ecommerceproject.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutPage {

   private WebDriver driver;
   private WebDriverWait wait;
   private JavascriptExecutor js;

    // Constructor
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.js = (JavascriptExecutor) driver;
    }

    // Locators
    private By firstName = By.xpath("//input[@placeholder='Ex. John']");
    private By lastName = By.xpath("//input[@placeholder='Ex. Doe']");
    private By zipCode = By.xpath("//label[normalize-space()='Zip Code']/following-sibling::input");

    By continueButton = By.xpath(
        "//button[.//span[normalize-space()='Continue']]"
    );

    // Enter First Name
    public void enterFirstName(String fname) {
        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(firstName)
        );
        element.clear();
        element.sendKeys(fname);
    }

    // Enter Last Name
    public void enterLastName(String lname) {
        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(lastName)
        );
        element.clear();
        element.sendKeys(lname);
    }

    // Enter Zip Code
    public void enterZipCode(String zip) {
        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(zipCode)
        );
        element.clear();
        element.sendKeys(zip);
    }

    // Click Continue using JavascriptExecutor
    public void clickContinue() {

        WebElement button = wait.until(
            ExpectedConditions.elementToBeClickable(continueButton)
        );

        js.executeScript(
            "arguments[0].scrollIntoView({block:'center'});",
            button
        );

        button.click();
    }
    
    private By cancelButton = By.xpath(
    	    "//*[self::button or self::a][normalize-space()='Cancel']"
    	);

    	public void clickCancel() {

    	    WebElement button = wait.until(
    	        ExpectedConditions.presenceOfElementLocated(cancelButton)
    	    );

    	    js.executeScript(
    	        "arguments[0].scrollIntoView({block:'center'});",
    	        button
    	    );

    	    js.executeScript("arguments[0].click();", button);
    	}
 // Get current URL after clicking Continue
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    // Get entered First Name
    public String getFirstNameValue() {
        return driver.findElement(firstName).getAttribute("value");
    }

    // Get entered Last Name
    public String getLastNameValue() {
        return driver.findElement(lastName).getAttribute("value");
    }

    // Get entered Zip Code
    public String getZipCodeValue() {
        return driver.findElement(zipCode).getAttribute("value");
    }
    
    public void printCheckoutFieldValues() {

        System.out.println("First Name: " + getFirstNameValue());
        System.out.println("Last Name: " + getLastNameValue());
        System.out.println("Zip Code: " + getZipCodeValue());
    }
}
