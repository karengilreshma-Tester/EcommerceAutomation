package com.ecommerceproject.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.ecommerceproject.base.BaseTest;
import com.ecommerceproject.pages.LoginPage;
import com.ecommerceproject.pages.LogoutPage;

public class LogoutTest extends BaseTest {
	
	/*
	 * @BeforeClass public void loginBeforeTests() throws Exception {
	 * driver.get("https://practice.qabrains.com/ecommerce/login"); login(); }
	 */
	
	@BeforeClass
	public void loginBeforeTests() throws Exception {

	    

	    ensureLoggedIn();
	}

	   

	@Test(priority=1, enabled = false)
	
	public void verifyLogout() {

	    // Login
	    LoginPage loginpage = new LoginPage(driver);
	    loginpage.login("test@qabrains.com", "Password123");

	 // Logout
	    LogoutPage logoutpage = new LogoutPage(driver);
	    logoutpage.clickLogout();

	    // Print current URL
	    System.out.println("URL after logout: " + driver.getCurrentUrl());
	    System.out.println("Logout successful");
	   
	}

	@Test(priority = 3, enabled = false)
	public void verifyBackToHome() {

	    LoginPage loginpage = new LoginPage(driver);
	    loginpage.login("test@qabrains.com", "Password123");

	    LogoutPage logoutpage = new LogoutPage(driver);
	    logoutpage.clickBackToHome();

	    String currentURL = driver.getCurrentUrl();

	    System.out.println("URL after Back to Home: " + currentURL);

	    Assert.assertTrue(
	        currentURL.contains("/ecommerce"),
	        "User is not navigated to Home page"
	    ); 
	}



	@Test(priority = 2)
	public void verifyBackToHome1() throws Exception {

	    // User is already logged in through the setup method

	    // Logout
	    LogoutPage logoutPage = new LogoutPage(driver);

	    logoutPage.clickProfile();
	    logoutPage.clickLogout();

	    // Verify login page
	    Assert.assertTrue(
	        driver.getCurrentUrl().contains("/ecommerce/login"),
	        "User is not redirected to Login page"
	    );

	    // Click Back to Home
	    logoutPage.clickBackToHome();

	    System.out.println("Back to Home clicked successfully");
	}
}