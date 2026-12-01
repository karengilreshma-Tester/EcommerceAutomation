package com.ecommerceproject.tests;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashSet;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.ecommerceproject.base.BaseTest;

public class BrokenLinksTest extends BaseTest{
	
	
	@Test
    public void verifyHomePageBrokenLinks() throws Exception {

        login();

        Set<String> links = new HashSet<>();
        boolean brokenFound = false;

        for (WebElement link : driver.findElements(By.tagName("a"))) {

            String url = link.getAttribute("href");

            if (url != null && url.startsWith("http")) {
                links.add(url);
            }
        }

        System.out.println("Total Unique Links: " + links.size());

        for (String link : links) {

            HttpURLConnection connection =
                    (HttpURLConnection) new URL(link).openConnection();

            connection.setRequestMethod("GET");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            int status = connection.getResponseCode();

            System.out.println(link + " : " + status);
            

            if (status >= 400) {
                brokenFound = true;
            }

            connection.disconnect();
        }

        org.testng.Assert.assertFalse(
                brokenFound, "Broken links found on Home page");
    }
}