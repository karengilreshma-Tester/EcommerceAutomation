package com.ecommerceproject.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FavouritePage {

   private WebDriver driver;
   private WebDriverWait wait;

    // Locators

    // Favorites page product names
   private By favoriteNames = By.xpath(
        "//a[contains(@href,'product-details')]"
    );

    // Add to cart buttons on Favorites page
   private By addToCartButtons = By.xpath(
        "//button[contains(normalize-space(),'Add to cart')]"
    );

   private By productLinkLocator = By.xpath(
        "./ancestor::a[1]"
    );

   private By favoriteButtonLocator = By.xpath(
        "./preceding-sibling::span[@role='button']//button"
    );

   private By productCardLocator = By.xpath(
        "./ancestor::div[contains(@class,'relative')][1]"
    );

   private By addButton = By.xpath(
        ".//button[contains(normalize-space(),'Add to cart')]"
    );

    // Constructor
    public FavouritePage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(
            driver, Duration.ofSeconds(20)
        );
    }

    // Open Favorites page directly
    public void openFavorites() {

        driver.get(
            "https://practice.qabrains.com/ecommerce/favorites"
        );

        wait.until(
            ExpectedConditions.urlContains("/ecommerce/favorites")
        );

        System.out.println(
            "Favorites page opened successfully"
        );

        System.out.println(
            "Current URL: " + driver.getCurrentUrl()
        );
    }

    // Get favorite product names
    public List<WebElement> getFavoriteNames() {

        return driver.findElements(favoriteNames);
    }

    // Get favorite product count
    public int getFavoriteCount() {

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                favoriteNames
            )
        );

        return driver.findElements(favoriteNames).size();
    }

    // Remove a favorite product
    public void removeFavorite(String productName) {

        By imageLocator = By.xpath(
            "//img[@alt='" + productName + "']"
        );

        WebElement productImage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                imageLocator
            )
        );

        WebElement productLink = productImage.findElement(
            productLinkLocator
        );

        WebElement favoriteButton = productLink.findElement(
            favoriteButtonLocator
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
            "arguments[0].scrollIntoView({block:'center'});",
            favoriteButton
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(
                favoriteButton
            )
        );

        favoriteButton.click();

        System.out.println(
            "Removed favorite product: " + productName
        );
    }

    // Add a favorite product to cart
    public void addFavoriteToCart(String productName) {

        By productLink = By.xpath(
            "//img[@alt='" + productName + "']"
        );

        WebElement productImage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                productLink
            )
        );

        WebElement card = productImage.findElement(
            productCardLocator
        );

        WebElement button = wait.until(
            ExpectedConditions.elementToBeClickable(
                card.findElement(addButton)
            )
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
            "arguments[0].scrollIntoView({block:'center'});",
            button
        );

        button.click();

        System.out.println(
            "Added favorite product to cart: " + productName
        );
    }

    // Check whether a product is in Favorites
    public boolean isProductFavorite(String productName) {

        By productLink = By.xpath(
            "//a[normalize-space()='" + productName + "']"
        );

        return !driver.findElements(productLink).isEmpty();
    }
}