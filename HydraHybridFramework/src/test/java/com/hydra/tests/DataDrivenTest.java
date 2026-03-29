package com.hydra.tests;

import com.hydra.base.BaseTest;
import com.hydra.pages.GoogleHomePage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * Data-Driven Test Example
 */
public class DataDrivenTest extends BaseTest {

    @DataProvider(name = "searchQueries")
    public Object[][] getSearchQueries() {
        return new Object[][] {
            { "Selenium WebDriver" },
            { "Java Programming" },
            { "TestNG Framework" }
        };
    }

    @Test(dataProvider = "searchQueries", description = "Google search with multiple queries")
    public void testGoogleSearchDataDriven(String searchQuery) {
        GoogleHomePage googlePage = new GoogleHomePage(driver);

        googlePage.navigateToURL("https://www.google.com");
        googlePage.searchQuery(searchQuery);

        Assert.assertTrue(googlePage.getCurrentURL().contains("search"), "Should be on search results page");
    }
}
