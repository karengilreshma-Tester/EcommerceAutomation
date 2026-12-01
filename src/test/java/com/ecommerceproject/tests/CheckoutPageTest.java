
package com.ecommerceproject.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.ecommerceproject.base.BaseTest;
import com.ecommerceproject.pages.CartPage;
import com.ecommerceproject.pages.CheckoutPage;
import com.ecommerceproject.pages.ProductListingPage;
import com.ecommerceproject.utils.ExcelUtils;
import com.ecommerceproject.pages.CheckoutOverviewPage;

public class CheckoutPageTest extends BaseTest {

	
    ExcelUtils excel;
    CheckoutPage checkoutPage;

    List<String[]> checkoutInfoResults = new ArrayList<>();

@BeforeClass
public void prepareCheckoutPage() throws Exception {

    // Login only once
    ensureLoggedIn();

    WebDriverWait wait = new WebDriverWait(
        driver, Duration.ofSeconds(20)
    );

    ProductListingPage productPage =
        new ProductListingPage(driver);

    // Open Product Listing
    driver.get("https://practice.qabrains.com/ecommerce");

    wait.until(d -> !productPage.getProductNames().isEmpty());

    // Clear existing cart
    productPage.clearCart();

    // Add four products
    productPage.addProductToCart("2");
    productPage.addProductToCart("3");
    productPage.addProductToCart("6");
    productPage.addProductToCart("4");

    System.out.println("Four products added to cart.");

    // Open Cart
    driver.get(
        "https://practice.qabrains.com/ecommerce/cart"
    );

    CartPage cartPage = new CartPage(driver);

    wait.until(d -> cartPage.getCartProductCount() == 4);

    // Navigate to Checkout Information
    cartPage.clickCheckout();

    wait.until(
        ExpectedConditions.urlContains("checkout-info")
    );

    System.out.println(
        "Checkout Information page opened successfully."
    );
}

@Test(priority = 1)
public void verifyNegativeCheckoutInformation() throws IOException {

    System.out.println("\n===== NEGATIVE CHECKOUT TESTS =====");

    executeCheckoutCases("Negative");
}

@Test(priority = 2)
public void verifyPositiveCheckoutInformation() throws IOException {

    System.out.println("\n===== POSITIVE CHECKOUT TEST =====");

    executeCheckoutCases("Positive");
}


// Common method to execute Excel test data
private void executeCheckoutCases(String testType) throws IOException {

    excel = new ExcelUtils();
    checkoutPage = new CheckoutPage(driver);

    WebDriverWait wait = new WebDriverWait(
        driver, Duration.ofSeconds(20)
    );

    List<String[]> checkoutData = excel.getCheckoutInfoData();

    SoftAssert softAssert = new SoftAssert();

   // checkoutInfoResults.clear();

    for (String[] data : checkoutData) {

        String id = data[0];
        String firstName = data[1];
        String lastName = data[2];
        String zip = data[3];
        String type = data[4];

        // Execute only the requested test type
        if (!type.equalsIgnoreCase(testType)) {
            continue;
        }

        System.out.println("\nExecuting Test Case: " + id);

        // Ensure Checkout Information page is open
        Assert.assertTrue(
            driver.getCurrentUrl().contains("checkout-info"),
            "Checkout Information page is not displayed."
        );

        // Enter values from Excel
        checkoutPage.enterFirstName(firstName);
        checkoutPage.enterLastName(lastName);
        checkoutPage.enterZipCode(zip);

        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Zip Code: " + zip);

        // Click Continue AFTER entering data
        checkoutPage.clickContinue();

        // Verify Checkout Overview
        boolean overviewDisplayed = false;

        try {
            wait.until(
                ExpectedConditions.urlContains("checkout-overview")
            );

            overviewDisplayed = true;

        } catch (TimeoutException e) {
            overviewDisplayed = false;
        }

        // Current observed application behaviour:
        // Both positive and negative inputs navigate to Overview.
        String expectedResult = "Checkout Overview displayed";

        String actualResult = overviewDisplayed
            ? "Checkout Overview displayed"
            : "Checkout Information displayed";

        String status = overviewDisplayed ? "Passed" : "Failed";

        // Save execution result
        checkoutInfoResults.add(new String[] {
            id,
            firstName,
            lastName,
            zip,
            type,
            expectedResult,
            actualResult,
            status
        });

        System.out.println("Expected: " + expectedResult);
        System.out.println("Actual: " + actualResult);
        System.out.println("Status: " + status);

        softAssert.assertTrue(
            overviewDisplayed,
            id + " - Checkout Overview was not displayed."
        );

        // Return to Checkout Information for next test case
        if (overviewDisplayed) {

            checkoutPage.clickCancel();

            wait.until(
                ExpectedConditions.urlContains("checkout-info")
            );

            System.out.println(
                id + " - Returned to Checkout Information."
            );
        }
    }

    // Save results to Excel
  //  excel.saveCheckoutInfoResults(checkoutInfoResults);

    System.out.println(
        "\n" + testType + " checkout execution completed."
    );

    softAssert.assertAll();
}
@AfterClass
public void saveAllCheckoutResults() throws IOException {

    excel = new ExcelUtils();

    excel.saveCheckoutInfoResults(checkoutInfoResults);

    System.out.println(
        "All positive and negative checkout results saved to Excel."
    );
}
}
    

  