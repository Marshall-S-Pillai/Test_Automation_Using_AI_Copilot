package com.saucedemo.utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * BaseClass - Utility class for browser launch and screenshot capture.
 * Supports Chrome and Edge browsers.
 */
public class BaseClass {

    public static WebDriver driver;

    /**
     * Launch Chrome browser with WebDriverManager (auto driver management).
     */
    public static void launchChrome() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        // Uncomment below for headless mode if needed
        // options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }

    /**
     * Launch Edge browser with WebDriverManager (auto driver management).
     */
    public static void launchEdge() {
        WebDriverManager.edgedriver().setup();
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        // Uncomment below for headless mode if needed
        // options.addArguments("--headless=new");
        driver = new EdgeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }

    /**
     * Launch browser based on browser name parameter.
     * @param browserName "chrome" or "edge"
     */
    public static void launchBrowser(String browserName) {
        if (browserName == null || browserName.trim().isEmpty()) {
            browserName = "chrome";
        }
        switch (browserName.toLowerCase().trim()) {
            case "edge":
                launchEdge();
                break;
            case "chrome":
            default:
                launchChrome();
                break;
        }
    }

    /**
     * Navigate to SauceDemo application.
     */
    public static void navigateToApp() {
        driver.get("https://www.saucedemo.com/");
    }

    /**
     * Capture screenshot and save to screenshots folder with timestamp.
     * @param screenshotName descriptive name for the screenshot
     * @return absolute path of the saved screenshot
     */
    public static String takeScreenshot(String screenshotName) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fileName = screenshotName + "_" + timestamp + ".png";
        String destination = System.getProperty("user.dir") + File.separator + "screenshots" + File.separator + fileName;

        try {
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File(destination);
            destFile.getParentFile().mkdirs();
            FileUtils.copyFile(srcFile, destFile);
            System.out.println("Screenshot saved: " + destination);
            return destination;
        } catch (IOException e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
            return null;
        }
    }

    /**
     * Quit the browser and clean up.
     */
    public static void quitBrowser() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    /**
     * Close the current browser window.
     */
    public static void closeBrowser() {
        if (driver != null) {
            driver.close();
        }
    }
}
