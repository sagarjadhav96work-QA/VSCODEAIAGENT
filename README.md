# Registration Test Automation Framework

A comprehensive Selenium-based test automation framework for testing the registration page of Rahul Shetty Academy e-commerce platform.

## Project Structure

```
RegistrationTestFramework/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/rahulshetty/
│   │   │       ├── base/
│   │   │       │   └── TestBase.java           (Driver initialization & teardown)
│   │   │       ├── config/
│   │   │       │   └── ConfigReader.java       (Configuration properties reader)
│   │   │       ├── pom/
│   │   │       │   └── RegistrationPagePOM.java (Page Object Model for Registration)
│   │   │       └── utils/
│   │   │           └── WaitUtils.java          (Explicit wait utilities)
│   │   └── resources/
│   │       └── config.properties               (Test configuration)
│   └── test/
│       └── java/
│           └── com/rahulshetty/
│               └── tests/
│                   └── RegistrationTest.java   (Test cases)
├── pom.xml                                     (Maven configuration)
└── testng.xml                                  (TestNG configuration)
```

## Package Description

### 1. **base** Package
- **TestBase.java**: Base class for all test classes
  - Handles WebDriver initialization
  - Manages implicit and explicit waits
  - Implements setUp (BeforeMethod) and tearDown (AfterMethod)
  - Supports Chrome and Firefox browsers
  - Headless mode support

### 2. **config** Package
- **ConfigReader.java**: Reads configuration from properties file
  - Browser selection
  - Base URL
  - Implicit and explicit wait timeouts
  - Headless mode configuration

### 3. **pom** Package
- **RegistrationPagePOM.java**: Page Object Model for Registration page
  - Contains all locators (without @FindBy annotation)
  - Action methods for all page interactions
  - Methods for form validation
  - Methods for error/success message verification

### 4. **utils** Package
- **WaitUtils.java**: Explicit wait utilities
  - Wait for element visibility
  - Wait for element to be clickable
  - Wait for element presence
  - Wait for text presence
  - Wait for element to disappear
  - Support for custom timeouts

## Locators Used in Registration Page

| Field | XPath Locator |
|-------|---|
| First Name | `//input[@formcontrolname='firstName']` |
| Last Name | `//input[@formcontrolname='lastName']` |
| Email | `//input[@formcontrolname='userEmail']` |
| Phone Number | `//input[@formcontrolname='userMobileNumber']` |
| Occupation | `//select[@formcontrolname='occupation']` |
| Male (Gender) | `//input[@value='Male']` |
| Female (Gender) | `//input[@value='Female']` |
| Password | `//input[@formcontrolname='password']` |
| Confirm Password | `//input[@formcontrolname='confirmPassword']` |
| Age Confirmation | `//input[@type='checkbox']` |
| Register Button | `//button[contains(text(), 'Register')]` |
| Success Message | `//h1[contains(text(), 'Account Created Successfully')]` |
| Login Button (Success) | `//button[contains(text(), 'Login')]` |

## RegistrationPagePOM - Action Methods

### Form Filling Methods
- `enterFirstName(String firstName)` - Enter first name
- `enterLastName(String lastName)` - Enter last name
- `enterEmail(String email)` - Enter email
- `enterPhoneNumber(String phoneNumber)` - Enter phone number
- `selectOccupation(String occupation)` - Select occupation from dropdown
- `selectMaleGender()` - Select Male gender
- `selectFemaleGender()` - Select Female gender
- `enterPassword(String password)` - Enter password
- `enterConfirmPassword(String confirmPassword)` - Confirm password
- `checkAgeConfirmation()` - Check age confirmation checkbox
- `uncheckAgeConfirmation()` - Uncheck age confirmation checkbox

### Submission & Validation Methods
- `clickRegisterButton()` - Click register button
- `isRegistrationSuccessful()` - Check if registration succeeded
- `getSuccessMessageText()` - Get success message text
- `clickLoginButton()` - Click login button on success page

### Helper Methods
- `isFirstNameFieldVisible()` - Check if first name field is visible
- `getFirstNameValue()` - Get first name field value
- `getEmailValue()` - Get email field value
- `isRegisterButtonEnabled()` - Check if register button is enabled

### Bulk Methods
- `fillRegistrationForm()` - Fill entire form with all fields
- `fillRegistrationFormExceptField()` - Fill form except specified field

## Test Cases

### Test Case 1: Registration with All Valid Fields
- **Objective**: Verify successful registration with complete valid data
- **Test Data**: 
  - First Name: John
  - Last Name: Doe
  - Email: john.doe@gmail.com
  - Phone: 9876543210
  - Occupation: Engineer
  - Gender: Male
  - Password: Password@123
- **Expected Result**: Success message "Account Created Successfully"
- **Priority**: 1

### Test Case 2: Registration with One Field Empty
- **Objective**: Verify validation error when mandatory field is empty
- **Test Data**: First Name field left empty
- **Expected Result**: Registration fails, no success message appears
- **Priority**: 2

## Configuration File (config.properties)

```properties
browser=chrome                                    # Browser: chrome or firefox
baseUrl=https://rahulshettyacademy.com/client/#/auth/register
implicit_wait=10                                  # Implicit wait in seconds
explicit_wait=15                                  # Explicit wait in seconds
headless=false                                    # Run in headless mode
```

## Dependencies

- **Selenium WebDriver**: 4.15.0
- **TestNG**: 7.8.1
- **WebDriverManager**: 5.6.3
- **Log4j**: 1.2.17
- **Apache Commons IO**: 2.11.0

## How to Run Tests

### Using Maven
```bash
# Run all tests
mvn clean test

# Run specific test class
mvn clean test -Dtest=RegistrationTest

# Run specific test method
mvn clean test -Dtest=RegistrationTest#testRegistrationWithAllValidFields
```

### Using TestNG XML
```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

### Direct Execution
- Open project in IDE (IntelliJ IDEA or Eclipse)
- Right-click on testng.xml and select "Run"
- Or right-click on test class and select "Run Tests"

## Framework Features

1. **No @FindBy Annotations**: All locators are defined as `By` objects without using Selenium annotations
2. **Page Object Model**: Clean separation of page elements and test logic
3. **Configuration-Driven**: All settings in external properties file
4. **Explicit Waits**: Robust wait strategies for element interactions
5. **Error Handling**: Proper exception handling and assertions
6. **Reusable Components**: Base class and utilities for code reuse
7. **Detailed Logging**: Test steps documented with print statements
8. **TestNG Integration**: Organized test execution with priorities

## Best Practices Implemented

- ✓ No hardcoded values (configuration file based)
- ✓ Locators not hardcoded in test methods (POM pattern)
- ✓ Explicit waits instead of Thread.sleep()
- ✓ Descriptive method and variable names
- ✓ Proper assertions for validation
- ✓ Clear test documentation
- ✓ Driver initialization and cleanup
- ✓ Support for multiple browsers
- ✓ Modular and maintainable code structure

## Future Enhancements

- Add screenshot on test failure
- Implement logging framework (Log4j)
- Add data-driven tests with TestNG DataProvider
- Add more negative test cases
- Cross-browser testing
- Parallel execution support
- Extent Reports integration
- CI/CD pipeline integration

## Author

Test Automation Framework created for Rahul Shetty Academy Registration Page
