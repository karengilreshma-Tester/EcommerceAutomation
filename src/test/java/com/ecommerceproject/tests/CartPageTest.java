
package com.ecommerceproject.tests;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

import com.ecommerceproject.base.BaseTest;
import com.ecommerceproject.pages.CartPage;
import com.ecommerceproject.pages.CheckoutOverviewPage;
import com.ecommerceproject.pages.CheckoutPage;
import com.ecommerceproject.pages.FavouritePage;
import com.ecommerceproject.pages.ProductListingPage;
import com.ecommerceproject.utils.ExcelUtils;
import com.ecommerceproject.pages.CheckoutOverviewPage;

public class CartPageTest extends BaseTest {

    ExcelUtils excel;
    ProductListingPage productPage;
    FavouritePage favouritePage;
    CartPage cartPage;
    WebDriverWait wait;

    String[] shoe;
    String[] jacket;
    String[] sunglass;
    String[] trouser;
    String[] tShirt;

    String shoePrice;
    String jacketPrice;
    String sunglassPrice;
    String trouserPrice;
    
    String tax;
    String grandTotal;

    int shoeInitialQty;
    int sunglassInitialQty;

    List<String[]> cartPageResults = new ArrayList<>();

    // =====================================
    // 1. Read Excel and prepare cart
    // =====================================

    @BeforeClass
    public void prepareCart() throws Exception {

        ensureLoggedIn();

        excel = new ExcelUtils();
        productPage = new ProductListingPage(driver);

        // Product details
        shoe = new String[]{"2", "Sample Shoe Name", "$89.00"};
        jacket = new String[]{"3", "Sample Jacket Name", "$129.50"};
        sunglass = new String[]{"6", "Sample Sunglass Name", "$256.45"};
        trouser = new String[]{"4", "Sample Trouser Name", "$72.00"};
        
        
        tShirt = new String[] {"9",
        	    "Sample T-Shirt Name",
        	    "$56.45"
        	};
        	    

        // Open Product Listing
        driver.get("https://practice.qabrains.com/ecommerce");

        wait = new WebDriverWait(
                driver, Duration.ofSeconds(20));

        wait.until(d -> !productPage.getProductNames().isEmpty());

        // Clear existing cart
        productPage.clearCart();

        // Add all four products
        productPage.addProductToCart(shoe[0]);
        productPage.addProductToCart(jacket[0]);
        productPage.addProductToCart(sunglass[0]);
        productPage.addProductToCart(trouser[0]);
        productPage.addProductToCart(tShirt[0]);

        System.out.println("All four products added to Cart.");

        // Open Cart page
        driver.get("https://practice.qabrains.com/ecommerce/cart");

        wait.until(ExpectedConditions.urlContains("/ecommerce/cart"));

        cartPage = new CartPage(driver);

        // Wait for four products
        wait.until(d -> cartPage.getCartProductCount() == 5);

        // Verify products
        Assert.assertEquals(cartPage.getCartProductCount(), 5);

        Assert.assertTrue(cartPage.isProductPresent(shoe[1]));
        Assert.assertTrue(cartPage.isProductPresent(jacket[1]));
        Assert.assertTrue(cartPage.isProductPresent(sunglass[1]));
        Assert.assertTrue(cartPage.isProductPresent(trouser[1]));
     
        Assert.assertTrue(
        	    cartPage.isProductPresent(tShirt[1]),
        	    "T-Shirt should be present in the cart."
        	);
        
        // Capture unit prices
        shoePrice = cartPage.getUnitPrice(shoe[1]);
        jacketPrice = cartPage.getUnitPrice(jacket[1]);
        sunglassPrice = cartPage.getUnitPrice(sunglass[1]);
        trouserPrice = cartPage.getUnitPrice(trouser[1]);

        System.out.println("All five products verified successfully.");
    }
    @Test(priority = 1)
    public void verifyCartProducts() {

        Assert.assertEquals(
            cartPage.getCartProductCount(),
            5,
            "Cart should contain five products."
        );

        Assert.assertTrue(cartPage.isProductPresent(shoe[1]));
        Assert.assertTrue(cartPage.isProductPresent(jacket[1]));
        Assert.assertTrue(cartPage.isProductPresent(sunglass[1]));
        Assert.assertTrue(cartPage.isProductPresent(trouser[1]));

        // Add this line to verify T-Shirt
        Assert.assertTrue(
            cartPage.isProductPresent(tShirt[1]),
            "T-Shirt should be present in the cart."
        );

        System.out.println("CP_001 - All five products verified.");
    }
    @Test(priority = 2)
    public void verifyShoeQuantity() {

        int shoeInitialQty = cartPage.getQuantity(shoe[1]);

        Assert.assertEquals(shoeInitialQty, 1);

        cartPage.increaseQuantity(shoe[1]);

        wait.until(d -> cartPage.getQuantity(shoe[1]) == 2);

        Assert.assertEquals(cartPage.getQuantity(shoe[1]), 2);

        cartPage.decreaseQuantity(shoe[1]);

        wait.until(d -> cartPage.getQuantity(shoe[1]) == 1);

        Assert.assertEquals(
            cartPage.getQuantity(shoe[1]),
            1,
            "Shoe quantity should return to 1."
        );

        System.out.println("CP_002 - Shoe quantity returned to 1.");
    }

    @Test(priority = 3)
    public void verifySunglassQuantity() {

        int initialQty = cartPage.getQuantity(sunglass[1]);

        Assert.assertEquals(initialQty, 1);

        cartPage.increaseQuantity(sunglass[1]);

        wait.until(d -> cartPage.getQuantity(sunglass[1]) == 2);

        Assert.assertEquals(
            cartPage.getQuantity(sunglass[1]),
            2,
            "Sunglass quantity should become 2."
        );

        System.out.println("CP_003 - Sunglass quantity increased to 2.");
    }
    @Test(priority = 4)
    public void verifyRemoveJacket() {

        Assert.assertTrue(cartPage.isProductPresent(jacket[1]));

        cartPage.removeProduct(jacket[1]);

        Assert.assertFalse(
                cartPage.isProductPresent(jacket[1]),
                "Jacket should be removed."
        );

        Assert.assertEquals(
        	    cartPage.getCartProductCount(),
        	    4,
        	    "Four products should remain after removing jacket."
        	);

        System.out.println("CP_004 - Jacket removed successfully.");
    }

    // =====================================
    // 6. Verify final quantities and prices
    // =====================================

    @Test(priority = 5)
    public void verifyFinalCartDetails() {
   
    	Assert.assertEquals(cartPage.getQuantity(shoe[1]), 1);
    	Assert.assertEquals(cartPage.getQuantity(sunglass[1]), 2);
    	Assert.assertEquals(cartPage.getQuantity(trouser[1]), 1);
    	Assert.assertEquals(cartPage.getQuantity(tShirt[1]), 1);

    	Assert.assertFalse(cartPage.isProductPresent(jacket[1]));

    	verifyTotal(shoe[1], shoePrice, 1);
    	verifyTotal(sunglass[1], sunglassPrice, 2);
    	verifyTotal(trouser[1], trouserPrice, 1);
    	verifyTotal(tShirt[1], tShirt[2], 1);
        System.out.println("CP_005 - Final cart details verified.");
    }

    private void verifyTotal(
            String productName,
            String unitPrice,
            int quantity) {

        double unit = Double.parseDouble(
                unitPrice.replace("$", "").replace(",", "").trim()
        );

        double actualTotal = Double.parseDouble(
                cartPage.getTotalPrice(productName)
                        .replace("$", "")
                        .replace(",", "")
                        .trim()
        );

        Assert.assertEquals(
                actualTotal,
                unit * quantity,
                0.01,
                "Incorrect total price for " + productName
        );
    }

    // =====================================
    // 7. Save results to CartPageData
    // =====================================

    


@Test(priority = 7)
public void saveCartPageResults() throws IOException {

    cartPageResults.clear();

    // Shoe
    cartPageResults.add(new String[] {
        shoe[0],
        shoe[1],
        "1",
        shoePrice,
        cartPage.getTotalPrice(shoe[1])
    });

    // Sunglass
    cartPageResults.add(new String[] {
        sunglass[0],
        sunglass[1],
        "2",
        sunglassPrice,
        cartPage.getTotalPrice(sunglass[1])
    });

    // Trouser
    cartPageResults.add(new String[] {
        trouser[0],
        trouser[1],
        "1",
        trouserPrice,
        cartPage.getTotalPrice(trouser[1])
    });

    // T-Shirt
    cartPageResults.add(new String[] {
        tShirt[0],
        tShirt[1],
        "1",
        tShirt[2],
        cartPage.getTotalPrice(tShirt[1])
    });

    System.out.println(
        "Final cart records prepared: " + cartPageResults.size()
    );
}



@Test(priority = 8)
public void saveFinalCartToExcel() throws IOException {

    // Navigate from Cart page to Checkout Information
    cartPage.clickCheckout();

    CheckoutPage checkoutPage = new CheckoutPage(driver);

    // Enter valid checkout information
    checkoutPage.enterFirstName("John");
    checkoutPage.enterLastName("Doe");
    checkoutPage.enterZipCode("560001");

    checkoutPage.clickContinue();

    wait.until(ExpectedConditions.urlContains("checkout-overview"));

    // Verify Checkout Overview page
    CheckoutOverviewPage overviewPage =
            new CheckoutOverviewPage(driver);

    Assert.assertTrue(
        overviewPage.isOverviewPageDisplayed(),
        "Checkout Overview page is not displayed"
    );

    // Read summary amounts from Checkout Overview
    String itemTotal = overviewPage.getItemTotal();
    String tax = overviewPage.getTax();
    String grandTotal = overviewPage.getGrandTotal();

    System.out.println("Item Total: " + itemTotal);
    System.out.println("Tax: " + tax);
    System.out.println("Grand Total: " + grandTotal);

    // Save final cart details and summary to Excel
    excel.saveFinalCartData(
    	    cartPageResults,
    	    itemTotal,
    	    tax,
    	    grandTotal
    	);

    System.out.println("Final cart details saved to Excel successfully.");
}


@Test(priority = 9)
public void readFinalCartFromExcel() throws IOException {

    List<String[]> products = excel.getFinalCartData();

    Assert.assertEquals(
        products.size(),
        4,
        "Excel should contain  final cart products."
    );

    for (String[] product : products) {

        System.out.println(
            "ID: " + product[0] +
            " | Name: " + product[1] +
            " | Quantity: " + product[2] +
            " | Unit Price: " + product[3] +
            " | Item Total: " + product[4]
        );
    }

    System.out.println("FinalCart Excel data read successfully.");
}
@Test(priority = 6)
public void verifyCartProductDetails() {

    List<String[]> products = cartPage.getCartProductDetails();

    Assert.assertEquals(
        products.size(),
        4,
        "Cart should contain four products."
    );

    System.out.println("Total products: " + products.size());

    for (String[] product : products) {

        System.out.println(
            "Product: " + product[0] +
            " | Unit Price: $" + product[1] +
            " | Quantity: " + product[2] +
            " | Total: $" + product[3]
        );
    }
}

}


