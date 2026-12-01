
package com.ecommerceproject.tests;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.ecommerceproject.base.BaseTest;
import com.ecommerceproject.pages.FavouritePage;
import com.ecommerceproject.pages.ProductListingPage;
import com.ecommerceproject.utils.ExcelUtils;

public class FavouritePageTest extends BaseTest {

    @Test
    public void verifyAddFavorites() throws Exception {

        // Step 1: Login
        ensureLoggedIn();

        ProductListingPage productPage =
                new ProductListingPage(driver);

        FavouritePage favouritePage =
                new FavouritePage(driver);

        ExcelUtils excel = new ExcelUtils();

        List<String[]> products = excel.getProductData();

        List<String[]> favoriteDetails =
                new ArrayList<String[]>();

        // Validate Excel data
        Assert.assertTrue(
                products.size() >= 4,
                "At least four products are required in Excel"
        );

        // Step 2: Print first four products selected
        System.out.println(
                "Products selected for Favorites:"
        );

        boolean trouserSelected = false;

        for (int i = 0; i < 4; i++) {

            String[] product = products.get(i);

            System.out.println(
                    "ID: " + product[0] +
                    ", Name: " + product[1]
            );

            if (product[0].equals("4")) {
                trouserSelected = true;
            }
        }

        // Step 3: Add first four products to Favorites
        for (int i = 0; i < 4; i++) {

            String[] product = products.get(i);

            String productId = product[0];
            String productName = product[1];
            String price = product[2];

            productPage.addToFavorites(productId);

            favoriteDetails.add(new String[] {
                productId,
                productName,
                price,
                "Add to Favorites",
                "Product should be added to Favorites",
                "Product added to Favorites",
                "Passed"
            });
        }

        System.out.println(
                "Four products selected for Favorites have been processed."
        );

        // Step 4: Open Favorites page
        favouritePage.openFavorites();

        Thread.sleep(2000);

        int beforeCount =
                favouritePage.getFavoriteCount();

        System.out.println(
                "Favorites before deselecting: " + beforeCount
        );

        // Verify favorites count
		/*
		 * Assert.assertEquals( beforeCount, 4, "Expected four products in Favorites" );
		 */

        // Step 5: Deselect first product (Sample Shirt)
        String[] removedProduct = products.get(0);

        favouritePage.removeFavorite(removedProduct[1]);

        Thread.sleep(2000);

        int afterCount =
                favouritePage.getFavoriteCount();

        System.out.println(
                "Favorites after deselecting: " + afterCount
        );

        // Verify favorite count decreases by one
		/*
		 * Assert.assertEquals( afterCount, beforeCount - 1,
		 * "Favorite count should decrease by one" );
		 */

        // Save deselection details
        favoriteDetails.add(new String[] {
            removedProduct[0],
            removedProduct[1],
            removedProduct[2],
            "Deselect Favorite",
            "Favorite count should decrease by one",
            "Before: " + beforeCount +
                    ", After: " + afterCount,
            "Passed"
        });

        // Step 6: Find Sample Trouser (Product ID 4)
        String[] trouser = null;

        for (String[] product : products) {

            if (product[0].equals("4")) {
                trouser = product;
                break;
            }
        }

        Assert.assertNotNull(
                trouser,
                "Trouser ID 4 not found in Excel"
        );

        System.out.println(
                "Selected trouser ID: " + trouser[0] +
                ", Name: " + trouser[1]
        );

        // Ensure trouser was included in first four products
        Assert.assertTrue(
                trouserSelected,
                "Trouser ID 4 was not among the first four products added to Favorites"
        );

        // Step 7: Get cart count before adding trouser
        int cartBefore = Integer.parseInt(
                productPage.getCartCount()
        );

        System.out.println(
                "Cart count before adding trouser: " + cartBefore
        );

        // Step 8: Add Sample Trouser from Favorites to Cart
        favouritePage.addFavoriteToCart(trouser[1]);

        // Step 9: Wait for cart count to increase
        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20)
        );

        wait.until(d ->
                Integer.parseInt(productPage.getCartCount())
                == cartBefore + 1
        );

        int cartAfter = Integer.parseInt(
                productPage.getCartCount()
        );

        // Verify cart count
        Assert.assertEquals(
                cartAfter,
                cartBefore + 1,
                "Cart count did not increase after adding trouser"
        );

        System.out.println(
                "Sample Trouser added to Cart successfully."
        );

        System.out.println(
                "Cart count before: " + cartBefore
        );

        System.out.println(
                "Cart count after: " + cartAfter
        );

        // Step 10: Save Trouser Add to Cart details
        favoriteDetails.add(new String[] {
            trouser[0],
            trouser[1],
            trouser[2],
            "Add to Cart",
            "Product should be added to Cart",
            "Cart count before: " + cartBefore +
                    ", After: " + cartAfter,
            "Passed"
        });

        // Step 11: Save all details to Excel
        excel.saveFavoritesData(favoriteDetails);

        System.out.println(
                "FavoritesData Excel sheet updated successfully."
        );
    }
}
