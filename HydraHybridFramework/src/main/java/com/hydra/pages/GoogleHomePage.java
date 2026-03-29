package com.hydra.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import com.hydra.base.BasePage;

/**
 * Google Home Page - Page Object Model
 */
public class GoogleHomePage extends BasePage {

    // Locators
    private By searchBox = By.name("q");
    private By googleLogo = By.cssSelector("img[alt='Google']");
    private By acceptCookiesButton = By.xpath("//button[contains(text(), 'Accept all')]");

    public GoogleHomePage(WebDriver driver) {
        super(driver);
    }

    public void searchQuery(String query) {
        acceptCookies();
        typeText(searchBox, query);
        driver.findElement(searchBox).sendKeys(Keys.ENTER);
        waitForUrlContains("search");
    }

    public String getSearchBoxValue() {
        return getAttribute(searchBox, "value");
    }

    public boolean isGoogleLogoDisplayed() {
        return isElementDisplayed(googleLogo);
    }

    public void acceptCookies() {
        if (isElementDisplayed(acceptCookiesButton)) {
            click(acceptCookiesButton);
        }
    }
}
