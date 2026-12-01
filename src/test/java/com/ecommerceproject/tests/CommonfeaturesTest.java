package com.ecommerceproject.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.ecommerceproject.base.BaseTest;
import com.ecommerceproject.utils.CommonFeatures;
import com.ecommerceproject.utils.CommonFeatures;

public class CommonfeaturesTest extends BaseTest {

    @BeforeClass
    public void setUpCommonFeatures() throws Exception {
    	ensureLoggedIn();
    }

    @Test(priority = 1)
    public void verifyWebsiteLogo() {
        CommonFeatures commonPage = new CommonFeatures(driver);
        boolean actualResult = commonPage.verifyLogo();
        Assert.assertTrue(actualResult, "Website logo is not displayed");
        System.out.println("Website logo is displayed successfully");
    }

    @Test(priority = 2)
    public void verifyLogoNavigation() {
        System.out.println("URL before logo click: " + driver.getCurrentUrl());
        driver.findElement(By.xpath("//img[@alt='logo']")).click();
        System.out.println("URL after logo click: " + driver.getCurrentUrl());

        String actualURL = driver.getCurrentUrl();
        String baseURL = actualURL.split("\\?")[0];

        Assert.assertEquals(
            baseURL,
            "https://practice.qabrains.com/ecommerce",
            "Logo did not redirect to Home page"
        );
    }

    @Test(priority = 3)
    public void verifyHeader() {
        CommonFeatures commonPage = new CommonFeatures(driver);
        boolean actualResult = commonPage.verifyHeader();
        Assert.assertTrue(actualResult, "Header is not displayed");
        System.out.println("Header is displayed successfully");
    }

    @Test(priority = 4)
    public void verifyFooter() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

        CommonFeatures commonPage = new CommonFeatures(driver);
        boolean actualResult = commonPage.verifyFooter();
        Assert.assertTrue(actualResult, "Footer is not displayed");
        System.out.println("Footer is displayed successfully");
    }
    
    @Test(priority = 5)
    public void verifyFooterLinksDetails() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
            "window.scrollTo(0, document.body.scrollHeight)"
        );

        CommonFeatures commonPage = new CommonFeatures(driver);

        commonPage.printFooterLinks();
    }

@Test(priority = 6)
public void verifyFooterNavigation() {

    JavascriptExecutor js = (JavascriptExecutor) driver;

    js.executeScript(
        "window.scrollTo(0, document.body.scrollHeight)"
    );

    CommonFeatures commonPage = new CommonFeatures(driver);

    commonPage.verifyFooterLink(
    		By.xpath("//*[@id='footer']//a[contains(@href,'qabrains.com')]")
    );

    commonPage.verifyFooterLink(
        By.linkText("Discussion")
    );

    commonPage.verifyFooterLink(
        By.linkText("About Us")
    );

    commonPage.verifyFooterLink(
        By.linkText("Terms & Conditions")
    );

    commonPage.verifyFooterLink(
        By.linkText("Privacy Policy")
    );

//LinkedIn
commonPage.verifyFooterLink(
 By.xpath("//*[@id='footer']//a[contains(@href,'linkedin.com')]")
);

//Facebook
commonPage.verifyFooterLink(
 By.xpath("//*[@id='footer']//a[contains(@href,'facebook.com')]")
);

//YouTube
commonPage.verifyFooterLink(
 By.xpath("//*[@id='footer']//a[contains(@href,'youtube.com')]")
);
}

@Test(priority = 7)
public void verifySupportEmail() {

    JavascriptExecutor js = (JavascriptExecutor) driver;

    js.executeScript(
        "window.scrollTo(0, document.body.scrollHeight)"
    );

    CommonFeatures commonPage = new CommonFeatures(driver);

    boolean actualResult = commonPage.verifySupportEmail();

    Assert.assertTrue(
        actualResult,
        "Support email link is incorrect"
    );

    System.out.println("Support email link verified successfully");
}

}