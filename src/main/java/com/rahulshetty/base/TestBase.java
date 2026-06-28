package com.rahulshetty.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import com.rahulshetty.config.ConfigReader;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class TestBase {

    protected WebDriver driver;

    /**
     * Initialize WebDriver based on browser configuration
     */
    @BeforeMethod
    public void initializeDriver() {
        String browser = ConfigReader.getBrowser().toLowerCase();

        if (browser.equals("chrome")) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            if (ConfigReader.isHeadless()) {
                options.addArguments("--headless");
            }
            options.addArguments("--disable-blink-features=AutomationControlled");
            driver = new ChromeDriver(options);
        } else if (browser.equals("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            FirefoxOptions options = new FirefoxOptions();
            if (ConfigReader.isHeadless()) {
                options.addArguments("--headless");
            }
            driver = new FirefoxDriver(options);
        } else {
            throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(
                java.time.Duration.ofSeconds(ConfigReader.getImplicitWait())
        );

        // Navigate to base URL
        driver.get(ConfigReader.getBaseUrl());
    }

    /**
     * Close WebDriver
     */
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Get current WebDriver instance
     */
    public WebDriver getDriver() {
        return driver;
    }
}
