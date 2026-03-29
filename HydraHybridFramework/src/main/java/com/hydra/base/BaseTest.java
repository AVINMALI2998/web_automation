package com.hydra.base;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.hydra.config.ConfigManager;
import com.hydra.utils.ScreenshotUtils;

/**
 * Base Test Class - Contains setup and teardown methods for all tests
 */
public class BaseTest {
    protected WebDriver driver;
    protected ConfigManager configManager;
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);

    /**
     * Setup method - runs before each test
     * Browser parameter is optional - uses config file if not provided
     */
    @BeforeMethod(alwaysRun = true)
    @Parameters("browser")
    public void setUp(@Optional String browser) {
        configManager = ConfigManager.getInstance();
        
        // Use browser from parameter or config file
        if (browser == null || browser.isEmpty()) {
            browser = configManager.getBrowser();
        }

        logger.info("Starting test with browser: " + browser);

        // Initialize WebDriver
        driver = WebDriverFactory.getDriver(browser);
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(configManager.getImplicitWait()));
        driver.manage().timeouts().pageLoadTimeout(java.time.Duration.ofSeconds(configManager.getPageLoadTimeout()));
    }

    /**
     * Teardown method - runs after each test
     */
    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        // Take screenshot on failure
        if (result.getStatus() == ITestResult.FAILURE) {
            logger.error("Test FAILED: " + result.getName());
            if (configManager.isScreenshotOnFailure() && driver != null) {
                ScreenshotUtils.takeScreenshot(driver, result.getName() + "_" + System.currentTimeMillis());
            }
        }

        // Close browser
        if (driver != null) {
            driver.quit();
        }
    }
}
