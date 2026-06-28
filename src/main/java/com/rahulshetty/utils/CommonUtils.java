package com.rahulshetty.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;

import java.util.List;

/**
 * Common utilities for web element interactions
 */
public class CommonUtils {

    /**
     * Check if element is displayed
     */
    public static boolean isElementDisplayed(WebDriver driver, By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    /**
     * Check if element is enabled
     */
    public static boolean isElementEnabled(WebDriver driver, By locator) {
        try {
            return driver.findElement(locator).isEnabled();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    /**
     * Click element using JavaScript
     */
    public static void clickElementUsingJS(WebDriver driver, By locator) {
        WebElement element = driver.findElement(locator);
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].click();", element);
    }

    /**
     * Scroll to element
     */
    public static void scrollToElement(WebDriver driver, By locator) {
        WebElement element = driver.findElement(locator);
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    /**
     * Get text of element
     */
    public static String getElementText(WebDriver driver, By locator) {
        return driver.findElement(locator).getText();
    }

    /**
     * Get attribute value
     */
    public static String getAttributeValue(WebDriver driver, By locator, String attributeName) {
        return driver.findElement(locator).getAttribute(attributeName);
    }

    /**
     * Clear and fill text field
     */
    public static void clearAndFillTextField(WebDriver driver, By locator, String text) {
        WebElement element = driver.findElement(locator);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Get count of elements
     */
    public static int getElementCount(WebDriver driver, By locator) {
        List<WebElement> elements = driver.findElements(locator);
        return elements.size();
    }

    /**
     * Check if multiple elements exist
     */
    public static boolean doMultipleElementsExist(WebDriver driver, By locator) {
        return driver.findElements(locator).size() > 0;
    }

    /**
     * Switch to alert and accept
     */
    public static void acceptAlert(WebDriver driver) {
        driver.switchTo().alert().accept();
    }

    /**
     * Switch to alert and dismiss
     */
    public static void dismissAlert(WebDriver driver) {
        driver.switchTo().alert().dismiss();
    }

    /**
     * Get alert text
     */
    public static String getAlertText(WebDriver driver) {
        return driver.switchTo().alert().getText();
    }

    /**
     * Type in alert
     */
    public static void typeInAlert(WebDriver driver, String text) {
        driver.switchTo().alert().sendKeys(text);
    }
}
