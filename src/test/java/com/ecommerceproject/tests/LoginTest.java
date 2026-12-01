
package com.ecommerceproject.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ecommerceproject.base.BaseTest;
import com.ecommerceproject.pages.LoginPage;
import com.ecommerceproject.utils.ExcelUtils;

public class LoginTest extends BaseTest {

    String loginURL =
        "https://practice.qabrains.com/ecommerce/login";

    WebDriverWait wait;

    By emailField = By.id("email");

    By passwordField = By.name("password");

    By eyeIcon = By.xpath(
        "//input[@id='password']/following-sibling::button"
    );

    // Clear cookies and open login page before every test

    @BeforeMethod
    public void clearCookies() {

        driver.manage().deleteAllCookies();

        driver.get(loginURL);

        wait = new WebDriverWait(
            driver, Duration.ofSeconds(20)
        );

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(emailField)
        );

        System.out.println("Login Test - Cookies cleared");
    }

    // Reusable method for login using Excel data

    public void loginUsingExcel(int rowNum) throws Exception {

        ExcelUtils excel = new ExcelUtils();

        String[] loginData = excel.getLoginData(rowNum);

        String username = loginData[0];
        String password = loginData[1];

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(username, password);
    }

    // Reusable method for negative login testing

    public void negativeLoginUsingExcel(int rowNum) throws Exception {

        ExcelUtils excel = new ExcelUtils();

        String[] loginData =
            excel.getNegativeLoginData(rowNum);

        String username = loginData[0];
        String password = loginData[1];

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(username, password);
    }

    // Reusable method to get error messages

    public String getErrorMessage(By locator) {

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        ).getText();
    }


    // ==========================================
    // LT01 - Verify valid login
    // ==========================================

    @Test(priority = 1)
    public void verifyValidLogin() throws Exception {

        ExcelUtils excel = new ExcelUtils();

        String[] loginData = excel.getLoginData(1);

        String username = loginData[0];

        LoginPage loginPage = new LoginPage(driver);

        System.out.println("Current URL: " + driver.getCurrentUrl());

        loginPage.login(username, loginData[1]);

        wait.until(
            ExpectedConditions.urlToBe(
                "https://practice.qabrains.com/ecommerce"
            )
        );

        String currentURL = driver.getCurrentUrl();

        Assert.assertEquals(
            currentURL,
            "https://practice.qabrains.com/ecommerce",
            "Login failed: User is not redirected to Product Listing page"
        );

        System.out.println("Valid login test passed successfully");
    }


    // ==========================================
    // LT02 - Blank username and password
    // ==========================================

    @Test(priority = 2)
    public void blankUsernameAndPassword() throws Exception {

        negativeLoginUsingExcel(1);

        Assert.assertEquals(
            getErrorMessage(
                By.xpath("//p[text()='Email is a required field']")
            ),
            "Email is a required field"
        );

        Assert.assertEquals(
            getErrorMessage(
                By.xpath("//p[text()='Password is a required field']")
            ),
            "Password is a required field"
        );

        System.out.println("LT02 - Blank username and password passed");
    }


    // ==========================================
    // LT03 - Blank username and valid password
    // ==========================================

    @Test(priority = 3)
    public void blankUsernameValidPassword() throws Exception {

        negativeLoginUsingExcel(2);

        Assert.assertEquals(
            getErrorMessage(
                By.xpath("//p[text()='Email is a required field']")
            ),
            "Email is a required field"
        );

        System.out.println("LT03 - Blank username validation passed");
    }

    // ==========================================
    // LT04 - Verify password is masked by default
    // ==========================================
    @Test(priority = 4)
    public void verifyPasswordMasked() {

        WebElement password = wait.until(
            ExpectedConditions.visibilityOfElementLocated(passwordField)
        );

        Assert.assertEquals(
            password.getAttribute("type"),
            "password",
            "Password should be masked by default"
        );

        System.out.println("LT04 - Password is masked by default");
    }


    // ==========================================
    // LT05 - Verify password becomes visible
    // ==========================================
    @Test(priority = 5)
    public void verifyPasswordVisible() throws Exception {

        ExcelUtils excel = new ExcelUtils();
        String[] loginData = excel.getLoginData(1);

        WebElement password = wait.until(
            ExpectedConditions.visibilityOfElementLocated(passwordField)
        );

        password.sendKeys(loginData[1]);

        wait.until(
            ExpectedConditions.elementToBeClickable(eyeIcon)
        ).click();

        wait.until(
            ExpectedConditions.attributeToBe(passwordField, "type", "text")
        );

        Assert.assertEquals(
            password.getAttribute("type"),
            "text",
            "Password should be visible after clicking the eye icon"
        );

        System.out.println("LT05 - Password visibility test passed");
    }


    // ==========================================
    // LT06 - Verify password becomes masked again
    // ==========================================
    @Test(priority = 6)
    public void verifyPasswordMaskedAgain() throws Exception {

        ExcelUtils excel = new ExcelUtils();
        String[] loginData = excel.getLoginData(1);

        WebElement password = wait.until(
            ExpectedConditions.visibilityOfElementLocated(passwordField)
        );

        password.sendKeys(loginData[1]);

        WebElement eye = wait.until(
            ExpectedConditions.elementToBeClickable(eyeIcon)
        );

        eye.click();

        wait.until(
            ExpectedConditions.attributeToBe(passwordField, "type", "text")
        );

        eye.click();

        wait.until(
            ExpectedConditions.attributeToBe(passwordField, "type", "password")
        );

        Assert.assertEquals(
            password.getAttribute("type"),
            "password",
            "Password should be masked again after clicking the eye icon"
        );

        System.out.println("LT06 - Password masked again successfully");
    }

}

    // ==========================================
   