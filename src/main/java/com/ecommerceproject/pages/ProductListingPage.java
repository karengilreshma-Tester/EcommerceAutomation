package com.ecommerceproject.pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductListingPage {

   private WebDriver driver;
   private WebDriverWait wait;

    // Product listing locators
   private By productNames = By.xpath(
        "//a[contains(@href,'product-details') and contains(@class,'text-lg')]"
    );

   private By productPrices = By.xpath(
        "//span[contains(@class,'text-black') and contains(@class,'font-bold')]"
    );

   private By productImages = By.xpath(
        "//img[contains(@class,'object-contain')]"
    );

   private By productDescriptions = By.xpath(
        "//a[contains(@class,'text-sm') and contains(@href,'product-details')]"
    );

   private By orderByDropdown = By.xpath(
        "//button[@role='combobox']"
    );

   private By cartCount = By.xpath(
        "//header[@id='ecommerce-header']//span[contains(@class,'rounded-2xl')]"
    );

   private By removeFromCartButton = By.xpath(
        ".//button[normalize-space()='Remove from cart']"
    );

   private By favoriteButtonLocator = By.xpath(
        ".//span[contains(@class,'top-3')]//button"
    );

   private By cartActionButtonLocator = By.xpath(
        ".//button[normalize-space()='Add to cart' " +
        "or normalize-space()='Remove from cart']"
    );

    // Constructor
    public ProductListingPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(
            driver, Duration.ofSeconds(20)
        );
    }

    // Get product details
    public List<WebElement> getProductNames() {

        return driver.findElements(productNames);
    }

    public List<WebElement> getProductPrices() {

        return driver.findElements(productPrices);
    }

    public List<WebElement> getProductImages() {

        return driver.findElements(productImages);
    }

    public List<WebElement> getProductDescriptions() {

        return driver.findElements(productDescriptions);
    }

    public String getProductId(WebElement product) {

        String href = product.getAttribute("href");

        return href.substring(href.lastIndexOf("id=") + 3);
    }

    // Get a product card using its ID
    public WebElement getProductCard(String productId) {

        By card = By.xpath(
            "//div[contains(@class,'products')]//div[contains(@class,'group')]" +
            "[.//a[contains(@href,'product-details?id=" + productId + "')]]"
        );

        return wait.until(
            ExpectedConditions.presenceOfElementLocated(card)
        );
    }

    private By cartActionButton() {

        return cartActionButtonLocator;
    }

    // Check whether a product is already in cart
    public boolean isProductInCart(String productId) {

        WebElement card = getProductCard(productId);

        List<WebElement> buttons = card.findElements(
            removeFromCartButton
        );

        return !buttons.isEmpty();
    }

    // Add product to cart
    public void addProductToCart(String productId) {

        WebElement card = getProductCard(productId);

        WebElement button = card.findElement(
            cartActionButton()
        );

        String buttonText = button.getText().trim();

        if (buttonText.equals("Add to cart")) {

            ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                button
            );

            ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", button
            );

            wait.until(d -> isProductInCart(productId));

            System.out.println(
                "Added product ID: " + productId
            );

        } else {

            System.out.println(
                "Product ID " + productId + " is already in cart."
            );
        }
    }

    // Remove product from cart
    public void removeProductFromCart(String productId) {

        WebElement card = getProductCard(productId);

        WebElement removeButton = card.findElement(
            removeFromCartButton
        );

        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({block:'center'});",
            removeButton
        );

        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].click();", removeButton
        );

        wait.until(d -> !isProductInCart(productId));

        System.out.println(
            "Removed product ID: " + productId
        );
    }

    // Clear products left in cart from earlier test executions
    public void clearCart() {

        List<String> productIds = new ArrayList<>();

        for (WebElement product : getProductNames()) {

            productIds.add(getProductId(product));
        }

        for (String productId : productIds) {

            if (isProductInCart(productId)) {

                removeProductFromCart(productId);
            }
        }

        System.out.println(
            "Existing cart products cleared."
        );
    }

    // Cart count
    public String getCartCount() {

        List<WebElement> counts = driver.findElements(
            cartCount
        );

        if (counts.isEmpty()) {

            return "0";
        }

        return counts.get(0).getText().trim();
    }

    // Sorting
    public void clickOrderBy() {

        WebElement orderBy = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                orderByDropdown
            )
        );

        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].click();", orderBy
        );
    }

    public void selectSortingOption(String option) {

        ((JavascriptExecutor) driver).executeScript(
            "window.scrollTo(0,0);"
        );

        By sortingOption = By.xpath(
            "//div[@role='option' and normalize-space()='" +
            option + "']"
        );

        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                sortingOption
            )
        );

        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].click();", element
        );

        System.out.println(
            "Sorting selected: " + option
        );
    }

    // Add to favorites
    public void addToFavorites(String productId) {

        WebElement product = getProductCard(productId);

        WebElement favoriteButton = product.findElement(
            favoriteButtonLocator
        );

        // Check whether the heart is already selected
        String color = favoriteButton.getCssValue("color");

        if (color.equals("rgba(255, 0, 0, 1)") ||
            color.equals("rgb(255, 0, 0)")) {

            System.out.println(
                "Already in Favorites. Skipping product ID: " +
                productId
            );

            return;
        }

        // Add only if not already selected
        ((JavascriptExecutor) driver).executeScript(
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
            "Added product to Favorites. ID: " + productId
        );
    }

    // Select T-Shirt product
    public boolean selectTShirtProduct(String productId) {

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(20)
        );

        // Locate exact T-Shirt product using Product ID
        By tshirtLink = By.xpath(
            "//a[contains(@href,'product-details?id=" +
            productId + "')]" +
            "[.//img[@alt='Sample T-Shirt Name']]"
        );

        WebElement product = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                tshirtLink
            )
        );

        System.out.println(
            "Expected Product ID: " + productId
        );

        System.out.println(
            "Actual Product URL: " +
            product.getAttribute("href")
        );

        // Scroll product to the center of the screen
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({block:'center', inline:'center'});",
            product
        );

        // Wait for element visibility
        wait.until(
            ExpectedConditions.visibilityOf(product)
        );

        // Click using JavaScriptExecutor to avoid click interception
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].click();", product
        );

        // Wait for navigation to Product Details page
        wait.until(
            ExpectedConditions.urlContains(
                "/ecommerce/product-details?id=" + productId
            )
        );

        // Verify product navigation
        String actualURL = driver.getCurrentUrl();

        System.out.println("T-Shirt selected successfully.");

        System.out.println(
            "Product ID: " + productId
        );

        System.out.println(
            "Current URL: " + actualURL
        );

        return actualURL.endsWith("id=" + productId);
    }
}