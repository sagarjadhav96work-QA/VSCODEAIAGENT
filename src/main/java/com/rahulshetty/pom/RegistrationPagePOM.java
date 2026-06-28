package com.rahulshetty.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import com.rahulshetty.utils.WaitUtils;

/**
 * Page Object Model for Registration Page
 * URL: https://rahulshettyacademy.com/client/#/auth/register
 */
public class RegistrationPagePOM {

    private WebDriver driver;

    // ==================== LOCATORS ====================
    
    // First Name textbox locator
    private By firstNameLocator = By.xpath("//input[@formcontrolname='firstName']");
    
    // Last Name textbox locator
    private By lastNameLocator = By.xpath("//input[@formcontrolname='lastName']");
    
    // Email textbox locator
    private By emailLocator = By.xpath("//input[@formcontrolname='userEmail']");
    
    // Phone Number textbox locator
    private By phoneNumberLocator = By.xpath("//input[@formcontrolname='userMobileNumber']");
    
    // Occupation dropdown locator
    private By occupationLocator = By.xpath("//select[@formcontrolname='occupation']");
    
    // Male radio button locator
    private By maleRadioLocator = By.xpath("//input[@value='Male']");
    
    // Female radio button locator
    private By femaleRadioLocator = By.xpath("//input[@value='Female']");
    
    // Password textbox locator
    private By passwordLocator = By.xpath("//input[@formcontrolname='password']");
    
    // Confirm Password textbox locator
    private By confirmPasswordLocator = By.xpath("//input[@formcontrolname='confirmPassword']");
    
    // Age confirmation checkbox locator
    private By ageConfirmationLocator = By.xpath("//input[@type='checkbox']");
    
    // Register button locator
    private By registerButtonLocator = By.xpath("//button[contains(text(), 'Register')]");
    
    // Success message locator
    private By successMessageLocator = By.xpath("//h1[contains(text(), 'Account Created Successfully')]");
    
    // Login button on success locator
    private By loginButtonLocator = By.xpath("//button[contains(text(), 'Login')]");

    // ==================== CONSTRUCTOR ====================

    /**
     * Constructor to initialize WebDriver
     */
    public RegistrationPagePOM(WebDriver driver) {
        this.driver = driver;
    }

    // ==================== ACTION METHODS ====================

    /**
     * Enter First Name
     */
    public void enterFirstName(String firstName) {
        WebElement firstNameElement = WaitUtils.waitForElementToBeVisible(driver, firstNameLocator);
        firstNameElement.clear();
        firstNameElement.sendKeys(firstName);
    }

    /**
     * Enter Last Name
     */
    public void enterLastName(String lastName) {
        WebElement lastNameElement = WaitUtils.waitForElementToBeVisible(driver, lastNameLocator);
        lastNameElement.clear();
        lastNameElement.sendKeys(lastName);
    }

    /**
     * Enter Email
     */
    public void enterEmail(String email) {
        WebElement emailElement = WaitUtils.waitForElementToBeVisible(driver, emailLocator);
        emailElement.clear();
        emailElement.sendKeys(email);
    }

    /**
     * Enter Phone Number
     */
    public void enterPhoneNumber(String phoneNumber) {
        WebElement phoneElement = WaitUtils.waitForElementToBeVisible(driver, phoneNumberLocator);
        phoneElement.clear();
        phoneElement.sendKeys(phoneNumber);
    }

    /**
     * Select Occupation from dropdown
     */
    public void selectOccupation(String occupation) {
        WebElement occupationElement = WaitUtils.waitForElementToBeVisible(driver, occupationLocator);
        Select select = new Select(occupationElement);
        select.selectByVisibleText(occupation);
    }

    /**
     * Select Gender - Male
     */
    public void selectMaleGender() {
        WebElement maleRadio = WaitUtils.waitForElementToBeClickable(driver, maleRadioLocator);
        maleRadio.click();
    }

    /**
     * Select Gender - Female
     */
    public void selectFemaleGender() {
        WebElement femaleRadio = WaitUtils.waitForElementToBeClickable(driver, femaleRadioLocator);
        femaleRadio.click();
    }

    /**
     * Enter Password
     */
    public void enterPassword(String password) {
        WebElement passwordElement = WaitUtils.waitForElementToBeVisible(driver, passwordLocator);
        passwordElement.clear();
        passwordElement.sendKeys(password);
    }

    /**
     * Enter Confirm Password
     */
    public void enterConfirmPassword(String confirmPassword) {
        WebElement confirmPasswordElement = WaitUtils.waitForElementToBeVisible(driver, confirmPasswordLocator);
        confirmPasswordElement.clear();
        confirmPasswordElement.sendKeys(confirmPassword);
    }

    /**
     * Check Age Confirmation checkbox
     */
    public void checkAgeConfirmation() {
        WebElement ageCheckbox = WaitUtils.waitForElementToBeVisible(driver, ageConfirmationLocator);
        if (!ageCheckbox.isSelected()) {
            ageCheckbox.click();
        }
    }

    /**
     * Uncheck Age Confirmation checkbox
     */
    public void uncheckAgeConfirmation() {
        WebElement ageCheckbox = WaitUtils.waitForElementToBeVisible(driver, ageConfirmationLocator);
        if (ageCheckbox.isSelected()) {
            ageCheckbox.click();
        }
    }

    /**
     * Click Register button
     */
    public void clickRegisterButton() {
        WebElement registerButton = WaitUtils.waitForElementToBeClickable(driver, registerButtonLocator);
        registerButton.click();
    }

    /**
     * Check if registration is successful
     */
    public boolean isRegistrationSuccessful() {
        try {
            WaitUtils.waitForElementToBeVisible(driver, successMessageLocator);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get Success Message Text
     */
    public String getSuccessMessageText() {
        WebElement successMessage = WaitUtils.waitForElementToBeVisible(driver, successMessageLocator);
        return successMessage.getText();
    }

    /**
     * Click Login button on success page
     */
    public void clickLoginButton() {
        WebElement loginButton = WaitUtils.waitForElementToBeClickable(driver, loginButtonLocator);
        loginButton.click();
    }

    /**
     * Check if First Name field is visible
     */
    public boolean isFirstNameFieldVisible() {
        try {
            WaitUtils.waitForElementToBeVisible(driver, firstNameLocator);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get value of First Name field
     */
    public String getFirstNameValue() {
        WebElement firstNameElement = driver.findElement(firstNameLocator);
        return firstNameElement.getAttribute("value");
    }

    /**
     * Get value of Email field
     */
    public String getEmailValue() {
        WebElement emailElement = driver.findElement(emailLocator);
        return emailElement.getAttribute("value");
    }

    /**
     * Check if Register button is enabled
     */
    public boolean isRegisterButtonEnabled() {
        WebElement registerButton = driver.findElement(registerButtonLocator);
        return registerButton.isEnabled();
    }

    /**
     * Fill entire registration form with all fields
     */
    public void fillRegistrationForm(String firstName, String lastName, String email, 
                                     String phoneNumber, String occupation, String gender, 
                                     String password, String confirmPassword) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterEmail(email);
        enterPhoneNumber(phoneNumber);
        selectOccupation(occupation);
        
        if (gender.equalsIgnoreCase("Male")) {
            selectMaleGender();
        } else if (gender.equalsIgnoreCase("Female")) {
            selectFemaleGender();
        }
        
        enterPassword(password);
        enterConfirmPassword(confirmPassword);
        checkAgeConfirmation();
    }

    /**
     * Fill registration form without one field (for negative test)
     */
    public void fillRegistrationFormExceptField(String firstName, String lastName, String email, 
                                                String phoneNumber, String occupation, String gender, 
                                                String password, String confirmPassword, String fieldToSkip) {
        if (!fieldToSkip.equalsIgnoreCase("firstName")) {
            enterFirstName(firstName);
        }
        if (!fieldToSkip.equalsIgnoreCase("lastName")) {
            enterLastName(lastName);
        }
        if (!fieldToSkip.equalsIgnoreCase("email")) {
            enterEmail(email);
        }
        if (!fieldToSkip.equalsIgnoreCase("phoneNumber")) {
            enterPhoneNumber(phoneNumber);
        }
        if (!fieldToSkip.equalsIgnoreCase("occupation")) {
            selectOccupation(occupation);
        }
        if (!fieldToSkip.equalsIgnoreCase("gender")) {
            if (gender.equalsIgnoreCase("Male")) {
                selectMaleGender();
            } else if (gender.equalsIgnoreCase("Female")) {
                selectFemaleGender();
            }
        }
        if (!fieldToSkip.equalsIgnoreCase("password")) {
            enterPassword(password);
        }
        if (!fieldToSkip.equalsIgnoreCase("confirmPassword")) {
            enterConfirmPassword(confirmPassword);
        }
        if (!fieldToSkip.equalsIgnoreCase("ageConfirmation")) {
            checkAgeConfirmation();
        }
    }
}
