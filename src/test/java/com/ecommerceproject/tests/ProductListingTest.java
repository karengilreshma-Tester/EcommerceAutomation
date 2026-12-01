
package com.ecommerceproject.tests;

import java.util.List;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.ecommerceproject.base.BaseTest;
import com.ecommerceproject.pages.ProductListingPage;
import com.ecommerceproject.utils.ExcelUtils;

public class ProductListingTest extends BaseTest {

    ProductListingPage page;

    @BeforeClass
    public void loginToApplication() throws Exception {

        ensureLoggedIn();

        page = new ProductListingPage(driver);

        System.out.println("Product Listing Login Completed");
    }

    // PL01 - Verify product details
	
	  @Test(priority = 1, enabled = true) public void verifyProductDetails() throws
	  IOException {
	  
	  ProductListingPage page = new ProductListingPage(driver);
	  
	  List<WebElement> names = page.getProductNames(); List<WebElement> prices =
	  page.getProductPrices();
	  
	  Assert.assertTrue(names.size() > 0, "No products found");
	  
	  Assert.assertEquals(prices.size(), names.size(),
	  "Product name and price counts do not match");
	  
	  List<String[]> productDetails = new ArrayList<String[]>();
	  
	  for (int i = 0; i < names.size(); i++) {
	  
	  String id = page.getProductId(names.get(i)); String name =
	  names.get(i).getText().trim(); String price = prices.get(i).getText().trim();
	  
	  Assert.assertFalse(name.isEmpty(), "Product name is empty");
	  Assert.assertFalse(price.isEmpty(), "Product price is empty");
	  
	  productDetails.add(new String[] {id, name, price});
	  
	  System.out.println( "Product ID: " + id + " | Product Name: " + name +
	  " | Product Price: " + price); }
	  
	  System.out.println("Total products collected: " + productDetails.size());
	  
	  ExcelUtils excel = new ExcelUtils();
	  excel.saveProductDetails(productDetails); }
	  
	  // PL02 - Verify product element visibility
	  
	  @Test(priority = 2, enabled = true) public void
	  verifyProductElementVisibility() {
	  
	  ProductListingPage page = new ProductListingPage(driver);
	  
	  List<WebElement> names = page.getProductNames(); List<WebElement> prices =
	  page.getProductPrices(); List<WebElement> images = page.getProductImages();
	  
	  Assert.assertEquals(images.size(), names.size(),
	  "Product image count mismatch");
	  
	  Assert.assertEquals(prices.size(), names.size(),
	  "Product price count mismatch");
	  
	  for (int i = 0; i < names.size(); i++) {
	  
	  Assert.assertTrue(names.get(i).isDisplayed(), "Product name is not visible");
	  
	  Assert.assertTrue(prices.get(i).isDisplayed(),
	  "Product price is not visible");
	  
	  Assert.assertTrue(images.get(i).isDisplayed(),
	  "Product image is not visible");
	  
	  Assert.assertEquals(images.get(i).getAttribute("alt"),
	  names.get(i).getText().trim(), "Product image does not match product name");
	  }
	  
	  System.out.println("All product elements are visible and matched."); }
	  
	  // PL03 - Verify product descriptions
	  
	  @Test(priority = 3, enabled = true) public void verifyProductDescriptions() {
	  
	  ProductListingPage page = new ProductListingPage(driver);
	  
	  List<WebElement> descriptions = page.getProductDescriptions();
	  
	  Assert.assertTrue(descriptions.size() > 0, "No product descriptions found");
	  
	  for (WebElement description : descriptions) {
	  
	  String text = description.getText().trim();
	  
	  Assert.assertTrue(description.isDisplayed(),
	  "Product description is not visible");
	  
	  // Added validation
	  Assert.assertFalse(text.isEmpty(),
	  "Product description is empty");
	  
	  System.out.println("Product Description: " + text); }
	  
	  System.out.println("All product descriptions are visible."); }
	  
	  // PL04 - Verify sorting options can be selected
	  
	  @Test(priority = 4, enabled = true) public void verifyProductSorting() {
	  
	  ProductListingPage page = new ProductListingPage(driver);
	  
	  String[] options = { "A to Z (Ascending)", "Z to A (Descending)",
	  "Low to High (Price)", "High to Low (Price)" };
	  
	  for (String option : options) {
	  
	  page.clickOrderBy(); page.selectSortingOption(option);
	  
	  System.out.println("Sorting selected: " + option); }
	  
	  System.out.println("All sorting options selected successfully"); }
	  
	  // PL05 - Verify add and remove products // PL05 - Verify add and remove products
	  
	  

@Test(priority = 5, enabled = true)
public void verifyAddAndRemoveProducts() throws Exception {

    ProductListingPage page = new ProductListingPage(driver);
    ExcelUtils excel = new ExcelUtils();

    WebDriverWait wait =
        new WebDriverWait(driver, Duration.ofSeconds(20));

    wait.until(d -> !page.getProductNames().isEmpty());

    // Step 1: Read product data from Excel
    List<String[]> products = excel.getProductData();

    String[] shirt = null;
    String[] shoe = null;
    String[] jacket = null;
    String[] sunglass = null;

    for (String[] product : products) {

        switch (product[0]) {

            case "1":
                shirt = product;
                break;

            case "2":
                shoe = product;
                break;

            case "3":
                jacket = product;
                break;

            case "6":
                sunglass = product;
                break;
        }
    }

    // Step 2: Verify Excel product data
    Assert.assertNotNull(shirt, "Shirt ID 1 not found in Excel");
    Assert.assertNotNull(shoe, "Shoe ID 2 not found in Excel");
    Assert.assertNotNull(jacket, "Jacket ID 3 not found in Excel");
    Assert.assertNotNull(sunglass, "Sunglass ID 6 not found in Excel");

    // Step 3: Clear previous cart contents
    page.clearCart();

    wait.until(d -> page.getCartCount().equals("0"));

    Assert.assertEquals(
        page.getCartCount(),
        "0",
        "Cart was not cleared"
    );

    System.out.println("Previous cart cleared successfully.");

    // Step 4: Add four products to cart

    page.addProductToCart(shirt[0]);
    page.addProductToCart(shoe[0]);
    page.addProductToCart(jacket[0]);
    page.addProductToCart(sunglass[0]);

    wait.until(d -> page.getCartCount().equals("4"));

    Assert.assertEquals(
        page.getCartCount(),
        "4",
        "Four products were not added"
    );

    System.out.println("Four products added successfully.");

    // Step 5: Remove shirt from cart

    page.removeProductFromCart(shirt[0]);

    wait.until(d -> page.getCartCount().equals("3"));

    Assert.assertEquals(
        page.getCartCount(),
        "3",
        "Cart count did not decrease after removing shirt"
    );

    System.out.println("Shirt removed successfully.");

    System.out.println(
        "Final cart count: " + page.getCartCount()
    );

    // Step 6: Save cart operations to Excel

    List<String[]> cartDetails = new ArrayList<>();

    cartDetails.add(new String[]{
        shirt[0], shirt[1], shirt[2], "Add", "Added"
    });

    cartDetails.add(new String[]{
        shoe[0], shoe[1], shoe[2], "Add", "Added"
    });

    cartDetails.add(new String[]{
        jacket[0], jacket[1], jacket[2], "Add", "Added"
    });

    cartDetails.add(new String[]{
        sunglass[0], sunglass[1], sunglass[2], "Add", "Added"
    });

    cartDetails.add(new String[]{
        shirt[0], shirt[1], shirt[2], "Remove", "Removed"
    });

    excel.saveCartData(cartDetails);

    System.out.println(
        "CartData Excel sheet updated successfully."
    );
}



 // PL06 - Verify selected T-Shirt product navigation
//PL06 - Verify selected T-Shirt product navigation

@Test(priority = 6, enabled = true)
public void verifySelectTShirtProduct() throws IOException {

 ExcelUtils excel = new ExcelUtils();

 List<String[]> selectedProducts =
     excel.getSelectedProductData();

 ProductListingPage page =
     new ProductListingPage(driver);

 for (String[] product : selectedProducts) {

     String productId = product[0];
     String productName = product[1];
     String expectedPrice = product[2];

     System.out.println("Selected Product ID: " + productId);
     System.out.println("Selected Product Name: " + productName);
     System.out.println("Selected Product Price: " + expectedPrice);

     boolean isProductSelected =
         page.selectTShirtProduct(productId);

     Assert.assertTrue(
         isProductSelected,
         "Incorrect product selected! Expected ID: " + productId
     );
 }

 System.out.println("PL06 - T-Shirt navigation verified successfully.");
}
        
    }
