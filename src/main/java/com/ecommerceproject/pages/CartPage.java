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

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By checkoutButton = By.xpath("//button[.//span[text()='Checkout']]");

    // Cart summary locators
    private By itemTotal = By.xpath(
        "//p[starts-with(normalize-space(),'Item Total')]"
    );

    private By tax = By.xpath(
        "//p[starts-with(normalize-space(),'Tax')]"
    );

    private By grandTotal = By.xpath(
        "//p[starts-with(normalize-space(),'Total :')]"
    );

    // Extract amount from summary text
    private String getAmount(By locator) {

        String text = wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        ).getText();

        return text.substring(text.indexOf(":") + 1)
                   .replace("$", "")
                   .trim();
    }

    public String getItemTotal() {
        return getAmount(itemTotal);
    }

    public String getTax() {
        return getAmount(tax);
    }

    public String getGrandTotal() {
        return getAmount(grandTotal);
    }

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Get product container by product name
    public WebElement getProductContainer(String productName) {

        By product = By.xpath(
            "//div[contains(@class,'cart-list')]/div[.//h3[normalize-space()='"
            + productName + "']]"
        );

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(product)
        );
    }

    // Verify whether a product is present
    public boolean isProductPresent(String productName) {

        By product = By.xpath(
            "//div[contains(@class,'cart-list')]/div[.//h3[normalize-space()='"
            + productName + "']]"
        );

        return !driver.findElements(product).isEmpty();
    }

    // Increase quantity
    public void increaseQuantity(String productName) {

        WebElement product = getProductContainer(productName);

        WebElement button = product.findElement(
            By.xpath(".//button[normalize-space()='+']")
        );

        wait.until(ExpectedConditions.elementToBeClickable(button)).click();
    }

    // Decrease quantity
    public void decreaseQuantity(String productName) {

        WebElement product = getProductContainer(productName);

        WebElement button = product.findElement(
            By.xpath(".//button[normalize-space()='-']")
        );

        wait.until(ExpectedConditions.elementToBeClickable(button)).click();
    }

    // Get quantity
    public int getQuantity(String productName) {

        WebElement product = getProductContainer(productName);

        String quantity = product.findElement(
            By.xpath(".//span[contains(@class,'rounded')]")
        ).getText().trim();

        return Integer.parseInt(quantity);
    }

    // Get unit price
    public String getUnitPrice(String productName) {

        WebElement product = getProductContainer(productName);

        return product.findElement(
            By.xpath(".//p[contains(@class,'font-bold') and contains(@class,'font-oswald')]")
        ).getText().trim();
    }

    // Get total price
    public String getTotalPrice(String productName) {

        WebElement product = getProductContainer(productName);

        return product.findElement(
            By.xpath(".//div[contains(@class,'w-[20%]')][.//p[text()='Total']]//p[contains(@class,'font-bold')]")
        ).getText().trim();
    }

    // Get number of product entries in cart
    public int getCartProductCount() {

        By cartProducts = By.xpath(
            "//button[contains(@class,'text-red-500') and contains(text(),'Remove')]"
        );

        return driver.findElements(cartProducts).size();
    }

    // Remove product from cart
    public void removeProduct(String productName) {

        WebElement product = getProductContainer(productName);

        WebElement removeButton = product.findElement(
            By.xpath(".//button[contains(normalize-space(),'Remove')]")
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(removeButton)
        ).click();

        By confirmRemove = By.xpath(
            "//button[@data-slot='dialog-close' and contains(text(),'Remove')]"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(confirmRemove)
        ).click();

        wait.until(d -> !isProductPresent(productName));

        System.out.println(productName + " successfully removed from Cart.");
    }

    public void clickCheckout() {

        WebElement checkout = driver.findElement(checkoutButton);

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Scroll to Checkout button
        js.executeScript(
            "arguments[0].scrollIntoView({block:'center'});", checkout);

        // Click Checkout
        js.executeScript("arguments[0].click();", checkout);
    }

    // Get all product details from Cart Page
    public List<String[]> getCartProductDetails() {

        List<String[]> productDetails = new ArrayList<>();

        By productNames = By.xpath(
            "//div[contains(@class,'cart-list')]/div//h3"
        );

        List<WebElement> products = driver.findElements(productNames);

        for (WebElement element : products) {

            String name = element.getText().trim();

            int quantity = getQuantity(name);

            String unitPrice = getUnitPrice(name)
                    .replace("$", "").trim();

            String totalPrice = getTotalPrice(name)
                    .replace("$", "").trim();

            productDetails.add(new String[] {
                name,
                unitPrice,
                String.valueOf(quantity),
                totalPrice
            });

            System.out.println(
                "Product: " + name +
                " | Unit Price: " + unitPrice +
                " | Quantity: " + quantity +
                " | Total: " + totalPrice
            );
        }

        return productDetails;
    }
}