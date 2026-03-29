package com.hydra.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import com.hydra.base.BasePage;

/**
 * Login Page - Page Object Model
 */
public class LoginPage extends BasePage {

    // Locators
    private By usernameField = By.id("username");
    private By passwordField = By.id("password");
    private By loginButton = By.cssSelector("button[type='submit']");
    private By errorMessage = By.id("flash");
    private By rememberMeCheckbox = By.id("remember_me");
    private By forgotPasswordLink = By.linkText("Forgot Password");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterUsername(String username) {
        typeText(usernameField, username);
    }

    public void enterPassword(String password) {
        typeText(passwordField, password);
    }

    public void clickLoginButton() {
        click(loginButton);
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        wait.until(ExpectedConditions.or(
            ExpectedConditions.urlContains("secure"),
            ExpectedConditions.visibilityOfElementLocated(errorMessage)
        ));
    }

    public boolean isErrorMessageDisplayed() {
        return isElementDisplayed(errorMessage);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public void clickRememberMe() {
        click(rememberMeCheckbox);
    }

    public boolean isRememberMeSelected() {
        return isElementSelected(rememberMeCheckbox);
    }

    public void clickForgotPasswordLink() {
        click(forgotPasswordLink);
    }

    /**
     * Check if username field is displayed
     */
    public boolean isLoginPageDisplayed() {
        return isElementDisplayed(usernameField);
    }
}
