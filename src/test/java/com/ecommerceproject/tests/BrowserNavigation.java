package com.ecommerceproject.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.ecommerceproject.base.BaseTest;

public class BrowserNavigation extends BaseTest{
	


@Test
public void verifyBackAndForwardButtons() throws Exception {

    // Login to E-Commerce
    login();

    String homeUrl = driver.getCurrentUrl();

    // Navigate to the main QA Practice Site
    driver.navigate().to("https://practice.qabrains.com/");

    String practiceUrl = driver.getCurrentUrl();

    // Browser Back
    driver.navigate().back();

    Assert.assertEquals(driver.getCurrentUrl(), homeUrl);

    // Browser Forward
    driver.navigate().forward();

    Assert.assertEquals(driver.getCurrentUrl(), practiceUrl);

    System.out.println("Browser Back and Forward verified successfully");
}
}

