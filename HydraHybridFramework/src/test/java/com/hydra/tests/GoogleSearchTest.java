package com.hydra.tests;

import com.hydra.base.BaseTest;
import com.hydra.pages.GoogleHomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Google Search Tests - Simple demonstration
 */
public class GoogleSearchTest extends BaseTest {

    @Test(description = "Search on Google")
    public void testGoogleSearch() {
        GoogleHomePage googlePage = new GoogleHomePage(driver);

        googlePage.navigateToURL("https://www.google.com");
        googlePage.acceptCookies();

        Assert.assertTrue(googlePage.isGoogleLogoDisplayed(), "Google logo should be displayed");

        googlePage.searchQuery("Selenium WebDriver");

        Assert.assertTrue(googlePage.getCurrentURL().contains("search"), "Should be on search results page");
    }

    @Test(description = "Verify Google page title")
    public void testGooglePageTitle() {
        GoogleHomePage googlePage = new GoogleHomePage(driver);
        
        googlePage.navigateToURL("https://www.google.com");
        
        String pageTitle = googlePage.getPageTitle();
        Assert.assertTrue(pageTitle.contains("Google"), "Page title should contain 'Google'");
    }

    @Test(description = "Type in search box")
    public void testSearchBox() {
        GoogleHomePage googlePage = new GoogleHomePage(driver);
        
        googlePage.navigateToURL("https://www.google.com");
        googlePage.acceptCookies();
        
        googlePage.searchQuery("Test Query");
        
        String searchValue = googlePage.getSearchBoxValue();
        Assert.assertTrue(searchValue.contains("Test Query"), "Search box should contain 'Test Query'");
    }
}
