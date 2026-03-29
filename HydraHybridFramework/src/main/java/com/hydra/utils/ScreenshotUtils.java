package com.hydra.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.apache.commons.io.FileUtils;
import com.hydra.config.ConfigManager;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Screenshot Utility - Captures screenshots
 */
public class ScreenshotUtils {

    public static String takeScreenshot(WebDriver driver, String fileName) {
        try {
            String screenshotPath = ConfigManager.getInstance().getScreenshotPath();
            File screenshotDir = new File(screenshotPath);
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }

            String timestamp = new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss").format(new Date());
            String fullPath = screenshotPath + File.separator + fileName + "_" + timestamp + ".png";

            TakesScreenshot screenshot = (TakesScreenshot) driver;
            File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(sourceFile, new File(fullPath));

            return fullPath;
        } catch (Exception e) {
            return null;
        }
    }
}
