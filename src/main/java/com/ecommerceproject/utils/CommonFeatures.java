package com.ecommerceproject.utils;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.ElementClickInterceptedException;

public class CommonFeatures {

   private WebDriver driver;
   private WebDriverWait wait;

    // Locators
   private By logo = By.xpath("//img[@alt='logo']");
   private By header = By.xpath("//header[@id='ecommerce-header']");
   private By footer = By.xpath("//footer[@id='footer']");

   private By emailLocator = By.xpath(
        "//*[@id='footer']//a[starts-with(@href,'mailto:')]"
    );

    // Constructor
    public CommonFeatures(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));
    }

    // Verify Logo
    public boolean verifyLogo() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(logo))
                .isDisplayed();
    }

    // Verify Header
    public boolean verifyHeader() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(header))
                .isDisplayed();
    }

    // Verify Footer
    public boolean verifyFooter() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(footer))
                .isDisplayed();
    }

    // Print Footer Links
    public void printFooterLinks() {

        WebElement footerElement = wait.until(
            ExpectedConditions.visibilityOfElementLocated(footer)
        );

        List<WebElement> links = footerElement.findElements(
            By.tagName("a")
        );

        for (WebElement link : links) {

            System.out.println("Link text: " + link.getText());
            System.out.println("URL: " + link.getAttribute("href"));
            System.out.println("Target: " + link.getAttribute("target"));
            System.out.println("-------------------------");
        }
    }

    // Verify Footer Link
    public void verifyFooterLink(By linkLocator) {

        String parentWindow = driver.getWindowHandle();
        String parentUrl = driver.getCurrentUrl();

        Set<String> oldWindows = driver.getWindowHandles();

        WebElement link = wait.until(
            ExpectedConditions.visibilityOfElementLocated(linkLocator)
        );

        // Scroll the footer link into the centre of the screen
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({block:'center'});", link
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(linkLocator)
        );

        try {

            link.click();

        } catch (ElementClickInterceptedException e) {

            System.out.println(
                "Normal click intercepted. Trying JavaScript click."
            );

            link = driver.findElement(linkLocator);

            ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", link
            );
        }

        // Wait for navigation or a new tab
        wait.until(d ->
            d.getWindowHandles().size() > oldWindows.size()
            || !d.getCurrentUrl().equals(parentUrl)
        );

        Set<String> newWindows = driver.getWindowHandles();

        if (newWindows.size() > oldWindows.size()) {

            for (String window : newWindows) {

                if (!oldWindows.contains(window)) {

                    driver.switchTo().window(window);
                    break;
                }
            }

            System.out.println("Opened in NEW TAB");
            System.out.println("Title: " + driver.getTitle());
            System.out.println("URL: " + driver.getCurrentUrl());

            driver.close();
            driver.switchTo().window(parentWindow);

        } else {

            System.out.println("Opened in SAME TAB");
            System.out.println("Title: " + driver.getTitle());
            System.out.println("URL: " + driver.getCurrentUrl());

            driver.navigate().back();

            wait.until(
                ExpectedConditions.urlToBe(parentUrl)
            );
        }
    }

    // Verify Support Email
    public boolean verifySupportEmail() {

        WebElement emailLink = wait.until(
            ExpectedConditions.visibilityOfElementLocated(emailLocator)
        );

        String actualHref = emailLink.getAttribute("href");

        System.out.println("Support email href: " + actualHref);

        return actualHref.equals("mailto:support@qabrains.com");
    }
}