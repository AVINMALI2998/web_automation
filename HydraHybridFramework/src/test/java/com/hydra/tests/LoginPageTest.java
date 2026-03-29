package com.hydra.tests;

import com.hydra.base.BaseTest;
import com.hydra.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Login Page Tests - Demo test class using POM
 */
public class LoginPageTest extends BaseTest {

    /**
     * Test Case: Verify login page is displayed
     */
    @Test(description = "User should see login page when navigating to login URL", priority = 1)
    public void testLoginPageDisplay() {
        logger.info("TEST STARTED: testLoginPageDisplay");

        try {
            LoginPage loginPage = new LoginPage(driver);

            // Navigate to login page (replace with actual URL)
            loginPage.navigateToURL("https://the-internet.herokuapp.com/login");
            logger.info("Navigated to login page");

            // Verify login page is displayed
            Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                    "Login page should be displayed");
            logger.info("Login page is displayed");

            logger.info("TEST PASSED: testLoginPageDisplay");
        } catch (Exception e) {
            logger.error("TEST FAILED: testLoginPageDisplay - " + e.getMessage());
            throw e;
        }
    }

    /**
     * Test Case: Perform login successfully
     */
    @Test(description = "User should be able to login with valid credentials", priority = 2)
    public void testSuccessfulLogin() {
        logger.info("TEST STARTED: testSuccessfulLogin");

        try {
            LoginPage loginPage = new LoginPage(driver);

            // Navigate to login page
            loginPage.navigateToURL("https://the-internet.herokuapp.com/login");

            // Perform login
            loginPage.login("tomsmith", "SuperSecretPassword!");
            logger.info("Login performed with valid credentials");

            // Verify successful login by checking redirect to secure page
            Assert.assertTrue(loginPage.getCurrentURL().contains("secure"),
                    "Should redirect to secure page after valid login");

            logger.info("TEST PASSED: testSuccessfulLogin");
        } catch (Exception e) {
            logger.error("TEST FAILED: testSuccessfulLogin - " + e.getMessage());
            throw e;
        }
    }

    /**
     * Test Case: Login with invalid credentials
     */
    @Test(description = "User should see error message for invalid credentials", priority = 3)
    public void testLoginWithInvalidCredentials() {
        logger.info("TEST STARTED: testLoginWithInvalidCredentials");

        try {
            LoginPage loginPage = new LoginPage(driver);

            // Navigate to login page
            loginPage.navigateToURL("https://the-internet.herokuapp.com/login");

            // Perform login with invalid credentials
            loginPage.login("invaliduser", "WrongPassword");
            logger.info("Login attempted with invalid credentials");

            // Verify error message is displayed
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                    "Error message should be displayed for invalid credentials");

            // Verify error message text
            String errorMsg = loginPage.getErrorMessage();
            Assert.assertTrue(errorMsg.contains("invalid"),
                    "Error message should contain 'invalid'");

            logger.info("TEST PASSED: testLoginWithInvalidCredentials");
        } catch (Exception e) {
            logger.error("TEST FAILED: testLoginWithInvalidCredentials - " + e.getMessage());
            throw e;
        }
    }

    /**
     * Test Case: Remember Me checkbox functionality
     */
    // Disabled: the-internet.herokuapp.com/login does not have a Remember Me checkbox.
    // Re-enable and update locator in LoginPage when pointing to a site that has this element.
    @Test(description = "User should be able to select remember me checkbox", priority = 4, enabled = false)
    public void testRememberMeCheckbox() {
        logger.info("TEST STARTED: testRememberMeCheckbox");

        try {
            LoginPage loginPage = new LoginPage(driver);

            // Navigate to login page
            loginPage.navigateToURL("https://the-internet.herokuapp.com/login");

            // Click remember me checkbox
            loginPage.clickRememberMe();
            logger.info("Remember me checkbox clicked");

            // Verify checkbox is selected
            Assert.assertTrue(loginPage.isRememberMeSelected(),
                    "Remember me checkbox should be selected");

            logger.info("TEST PASSED: testRememberMeCheckbox");
        } catch (Exception e) {
            logger.error("TEST FAILED: testRememberMeCheckbox - " + e.getMessage());
            throw e;
        }
    }

    /**
     * Test Case: Forgot password link navigation
     */
    // Disabled: the-internet.herokuapp.com/login does not have a Forgot Password link.
    // Re-enable and update locator in LoginPage when pointing to a site that has this element.
    @Test(description = "User should be able to click forgot password link", priority = 5, enabled = false)
    public void testForgotPasswordLink() {
        logger.info("TEST STARTED: testForgotPasswordLink");

        try {
            LoginPage loginPage = new LoginPage(driver);

            // Navigate to login page
            loginPage.navigateToURL("https://the-internet.herokuapp.com/login");

            // Click forgot password link
            loginPage.clickForgotPasswordLink();
            logger.info("Forgot password link clicked");

            // Verify URL changed
            String currentURL = loginPage.getCurrentURL();
            Assert.assertTrue(currentURL.contains("forgot") || currentURL.contains("reset"),
                    "Should navigate to forgot password page");

            logger.info("TEST PASSED: testForgotPasswordLink");
        } catch (Exception e) {
            logger.error("TEST FAILED: testForgotPasswordLink - " + e.getMessage());
            throw e;
        }
    }
}
