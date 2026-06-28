# Project Files Overview

## Root Level Files

### pom.xml
Maven configuration file containing:
- Project metadata
- Dependencies (Selenium, TestNG, WebDriverManager, etc.)
- Build plugins configuration
- Compiler settings for Java 11

### testng.xml
TestNG configuration file defining:
- Test suite configuration
- Test class definitions
- Test method inclusion
- Execution order and priorities

### README.md
Complete project documentation including:
- Project structure
- Package descriptions
- Locators used
- Action methods
- Test cases
- Dependencies
- How to run tests
- Best practices implemented

### QUICKSTART.md
Quick setup and execution guide for developers

### .gitignore
Git ignore configuration to exclude unnecessary files

---

## Base Package: com.rahulshetty.base

### TestBase.java
Base test class providing:
- WebDriver initialization with @BeforeMethod
- WebDriver cleanup with @AfterMethod
- Support for Chrome and Firefox browsers
- Headless mode support
- Implicit wait configuration
- Automatic navigation to base URL
- Methods: initializeDriver(), tearDown(), getDriver()

---

## Config Package: com.rahulshetty.config

### ConfigReader.java
Configuration reader class providing:
- Static methods to read from config.properties
- Methods: getBrowser(), getBaseUrl(), getImplicitWait(), getExplicitWait(), isHeadless()
- Centralized configuration management
- Exception handling for missing files

---

## Utils Package: com.rahulshetty.utils

### WaitUtils.java
Explicit wait utility class containing:
- waitForElementToBeVisible()
- waitForElementToBeClickable()
- waitForElementToBePresent()
- waitForAllElementsToBeVisible()
- waitForTextToBePresent()
- waitForElementToDisappear()
- Support for custom timeouts
- All methods use config.properties wait times

### CommonUtils.java
Common utility methods for element interactions:
- isElementDisplayed()
- isElementEnabled()
- clickElementUsingJS()
- scrollToElement()
- getElementText()
- getAttributeValue()
- clearAndFillTextField()
- getElementCount()
- doMultipleElementsExist()
- Alert handling methods (accept, dismiss, getText, typeText)

---

## POM Package: com.rahulshetty.pom

### RegistrationPagePOM.java
Page Object Model for registration page containing:

#### Locators (13 total):
1. firstNameLocator - `//input[@formcontrolname='firstName']`
2. lastNameLocator - `//input[@formcontrolname='lastName']`
3. emailLocator - `//input[@formcontrolname='userEmail']`
4. phoneNumberLocator - `//input[@formcontrolname='userMobileNumber']`
5. occupationLocator - `//select[@formcontrolname='occupation']`
6. maleRadioLocator - `//input[@value='Male']`
7. femaleRadioLocator - `//input[@value='Female']`
8. passwordLocator - `//input[@formcontrolname='password']`
9. confirmPasswordLocator - `//input[@formcontrolname='confirmPassword']`
10. ageConfirmationLocator - `//input[@type='checkbox']`
11. registerButtonLocator - `//button[contains(text(), 'Register')]`
12. successMessageLocator - `//h1[contains(text(), 'Account Created Successfully')]`
13. loginButtonLocator - `//button[contains(text(), 'Login')]`

#### Action Methods (20 total):
1. enterFirstName(String firstName)
2. enterLastName(String lastName)
3. enterEmail(String email)
4. enterPhoneNumber(String phoneNumber)
5. selectOccupation(String occupation)
6. selectMaleGender()
7. selectFemaleGender()
8. enterPassword(String password)
9. enterConfirmPassword(String confirmPassword)
10. checkAgeConfirmation()
11. uncheckAgeConfirmation()
12. clickRegisterButton()
13. isRegistrationSuccessful()
14. getSuccessMessageText()
15. clickLoginButton()
16. isFirstNameFieldVisible()
17. getFirstNameValue()
18. getEmailValue()
19. isRegisterButtonEnabled()
20. fillRegistrationForm() - Bulk fill all fields
21. fillRegistrationFormExceptField() - Bulk fill except one field

#### Key Features:
- No @FindBy annotations
- Manual locator management with By objects
- Explicit waits for all operations
- Comprehensive form filling methods
- Validation helper methods

---

## Test Package: com.rahulshetty.tests

### RegistrationTest.java
Test class containing 2 test cases:

#### Test Case 1: testRegistrationWithAllValidFields
- Priority: 1
- Objective: Verify successful registration with all valid fields
- Test Data: John Doe, john.doe@gmail.com, 9876543210, Engineer, Male, Password@123
- Expected Result: Success message "Account Created Successfully"
- Steps: Fill all fields → Click Register → Verify success message

#### Test Case 2: testRegistrationWithOneFieldEmpty
- Priority: 2
- Objective: Verify validation when mandatory field is empty
- Test Data: First Name left empty, other fields filled
- Expected Result: Registration fails, no success message
- Steps: Skip First Name → Fill other fields → Click Register → Verify failure

#### Common Methods:
- setUp() - Inherited from TestBase
- tearDown() - Inherited from TestBase
- All tests use RegistrationPagePOM for interactions

---

## Resources Package: src/main/resources

### config.properties
Configuration file containing:
- browser=chrome
- baseUrl=https://rahulshettyacademy.com/client/#/auth/register
- implicit_wait=10
- explicit_wait=15
- headless=false

---

## Summary

### Total Classes: 7
1. TestBase.java (base)
2. ConfigReader.java (config)
3. RegistrationPagePOM.java (pom)
4. WaitUtils.java (utils)
5. CommonUtils.java (utils)
6. RegistrationTest.java (tests)

### Total Locators: 13
### Total Action Methods: 20+
### Total Test Cases: 2
### Total Configuration Files: 4 (pom.xml, testng.xml, config.properties, .gitignore)
### Documentation Files: 3 (README.md, QUICKSTART.md, this file)
