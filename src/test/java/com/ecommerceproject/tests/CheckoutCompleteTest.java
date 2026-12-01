
package com.ecommerceproject.tests;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.ecommerceproject.base.BaseTest;
import com.ecommerceproject.pages.CartPage;
import com.ecommerceproject.pages.CheckoutCompletePage;
import com.ecommerceproject.pages.CheckoutOverviewPage;
import com.ecommerceproject.pages.CheckoutPage;
import com.ecommerceproject.pages.ProductListingPage;

public class CheckoutCompleteTest extends BaseTest {
	
	private int cartCountAsInteger(String count) {
	    return Integer.parseInt(count.trim());
	}

    @Test
    public void verifyCheckoutComplete() throws Exception {

        // Step 1: Ensure user is logged in
        ensureLoggedIn();

        // Step 2: Navigate to Product Listing page
        driver.get("https://practice.qabrains.com/ecommerce");

        ProductListingPage productPage =
                new ProductListingPage(driver);

        // Step 3: Clear existing cart
        productPage.clearCart();

        Assert.assertEquals(
                productPage.getCartCount(),
                "0",
                "Cart was not cleared successfully."
        );

        System.out.println("Existing cart cleared successfully.");

        // Step 4: Add Shoe to cart
        productPage.addProductToCart("2");

        Assert.assertEquals(
                productPage.getCartCount(),
                "1",
                "Shoe was not added successfully."
        );

        System.out.println("Shoe added to cart.");

        // Step 5: Remove Shoe from cart
        productPage.removeProductFromCart("2");

        Assert.assertEquals(
                productPage.getCartCount(),
                "0",
                "Shoe was not removed successfully."
        );

        System.out.println("Shoe removed from cart.");

        // Step 6: Add Shoe again
        productPage.addProductToCart("2");

        Assert.assertEquals(
                productPage.getCartCount(),
                "1",
                "Shoe was not added again successfully."
        );

        System.out.println("Shoe added again successfully.");

     // Step 7: Add more products from Product Listing page

        productPage.addProductToCart("3"); // Jacket
        productPage.addProductToCart("6"); // Sunglass
        productPage.addProductToCart("4"); // Trouser
        productPage.addProductToCart("9"); // T-Shirt

        Assert.assertEquals(
                cartCountAsInteger(productPage.getCartCount()),
                5,
                "Expected five products in cart."
        );

        System.out.println("Five products added from Product Listing.");
        // Step 7: Navigate to Cart page
        driver.get("https://practice.qabrains.com/ecommerce/cart");

        CartPage cartPage = new CartPage(driver);
        
     // Verify five distinct products
        Assert.assertEquals(
                cartPage.getCartProductCount(),
                5,
                "Cart should contain five distinct products."
        );

        // Increase Sunglass quantity
        cartPage.increaseQuantity("Sample Sunglass Name");

        Assert.assertEquals(
                cartPage.getQuantity("Sample Sunglass Name"),
                2,
                "Sunglass quantity should be 2."
        );

        // Decrease Sunglass quantity
        cartPage.decreaseQuantity("Sample Sunglass Name");

        Assert.assertEquals(
                cartPage.getQuantity("Sample Sunglass Name"),
                1,
                "Sunglass quantity should be 1."
        );

        // Increase Sunglass quantity again
        cartPage.increaseQuantity("Sample Sunglass Name");

        Assert.assertEquals(
                cartPage.getQuantity("Sample Sunglass Name"),
                2,
                "Sunglass quantity should be 2 again."
        );

        System.out.println("Sunglass quantity changes verified.");

        // Remove Jacket
        cartPage.removeProduct("Sample Jacket Name");

        Assert.assertEquals(
                cartPage.getCartProductCount(),
                4,
                "Jacket was not removed successfully."
        );

        System.out.println("Jacket removed successfully.");

     // Step 8: Verify cart contains four products
        Assert.assertEquals(
                cartPage.getCartProductCount(),
                4,
                "Cart should contain four products."
        );

        System.out.println("Four products verified in cart.");
        // Step 9: Click Checkout
        cartPage.clickCheckout();

        // Step 10: Enter valid checkout information
        CheckoutPage checkoutPage =
                new CheckoutPage(driver);

        checkoutPage.enterFirstName("John");
        checkoutPage.enterLastName("Doe");
        checkoutPage.enterZipCode("560001");

        checkoutPage.printCheckoutFieldValues();

        checkoutPage.clickContinue();

        // Step 11: Wait for Checkout Overview page
        wait.until(
                ExpectedConditions.urlContains("checkout-overview")
        );

        System.out.println(
                "URL after Continue: " + driver.getCurrentUrl()
        );

        System.out.println(
                "Page title: " + driver.getTitle()
        );

        // Step 12: Verify Checkout Overview page
        CheckoutOverviewPage overviewPage =
                new CheckoutOverviewPage(driver);

        Assert.assertTrue(
                overviewPage.isOverviewPageDisplayed(),
                "Checkout Overview page is not displayed."
        );

        System.out.println("Checkout Overview page verified.");

        // Step 13: Click Finish
        overviewPage.clickFinish();

        // Step 14: Verify Checkout Complete page
        CheckoutCompletePage completePage =
                new CheckoutCompletePage(driver);

        Assert.assertTrue(
                completePage.isCompletePageDisplayed(),
                "Checkout Complete page is not displayed."
        );

        Assert.assertTrue(
                completePage.isOrderConfirmationDisplayed(),
                "Order confirmation message is not displayed."
        );

        Assert.assertEquals(
                completePage.getCompleteHeading(),
                "Checkout: Complete!",
                "Incorrect Checkout Complete heading."
        );

        System.out.println("Checkout completed successfully.");
        System.out.println("Order confirmation message verified.");

        // Step 15: Continue Shopping
        completePage.clickContinueShopping();

        // Step 16: Verify Product Listing page
        Assert.assertTrue(
                driver.getCurrentUrl().endsWith("/ecommerce"),
                "Product Listing page was not displayed."
        );

        // Step 17: Verify cart is empty
        ProductListingPage homePage =
                new ProductListingPage(driver);

        Assert.assertEquals(
                homePage.getCartCount(),
                "0",
                "Cart is not empty."
        );

        System.out.println("Continue Shopping navigation verified.");
        System.out.println("Cart is empty.");
        System.out.println("END-TO-END CHECKOUT TEST PASSED.");
    }
}
