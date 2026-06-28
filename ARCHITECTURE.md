# Framework Architecture

## Complete Project Directory Structure

```
RegistrationTestFramework/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/rahulshetty/
│   │   │       ├── base/
│   │   │       │   └── TestBase.java
│   │   │       │       ├── Purpose: Base class for all tests
│   │   │       │       ├── @BeforeMethod: initializeDriver()
│   │   │       │       └── @AfterMethod: tearDown()
│   │   │       │
│   │   │       ├── config/
│   │   │       │   └── ConfigReader.java
│   │   │       │       ├── Purpose: Read configuration properties
│   │   │       │       ├── getBrowser()
│   │   │       │       ├── getBaseUrl()
│   │   │       │       ├── getImplicitWait()
│   │   │       │       ├── getExplicitWait()
│   │   │       │       └── isHeadless()
│   │   │       │
│   │   │       ├── pom/
│   │   │       │   └── RegistrationPagePOM.java
│   │   │       │       ├── Purpose: Page Object Model for Registration
│   │   │       │       ├── Locators (13):
│   │   │       │       │   ├── firstNameLocator
│   │   │       │       │   ├── lastNameLocator
│   │   │       │       │   ├── emailLocator
│   │   │       │       │   ├── phoneNumberLocator
│   │   │       │       │   ├── occupationLocator
│   │   │       │       │   ├── maleRadioLocator
│   │   │       │       │   ├── femaleRadioLocator
│   │   │       │       │   ├── passwordLocator
│   │   │       │       │   ├── confirmPasswordLocator
│   │   │       │       │   ├── ageConfirmationLocator
│   │   │       │       │   ├── registerButtonLocator
│   │   │       │       │   ├── successMessageLocator
│   │   │       │       │   └── loginButtonLocator
│   │   │       │       │
│   │   │       │       └── Action Methods (20):
│   │   │       │           ├── enterFirstName()
│   │   │       │           ├── enterLastName()
│   │   │       │           ├── enterEmail()
│   │   │       │           ├── enterPhoneNumber()
│   │   │       │           ├── selectOccupation()
│   │   │       │           ├── selectMaleGender()
│   │   │       │           ├── selectFemaleGender()
│   │   │       │           ├── enterPassword()
│   │   │       │           ├── enterConfirmPassword()
│   │   │       │           ├── checkAgeConfirmation()
│   │   │       │           ├── uncheckAgeConfirmation()
│   │   │       │           ├── clickRegisterButton()
│   │   │       │           ├── isRegistrationSuccessful()
│   │   │       │           ├── getSuccessMessageText()
│   │   │       │           ├── clickLoginButton()
│   │   │       │           ├── isFirstNameFieldVisible()
│   │   │       │           ├── getFirstNameValue()
│   │   │       │           ├── getEmailValue()
│   │   │       │           ├── isRegisterButtonEnabled()
│   │   │       │           ├── fillRegistrationForm()
│   │   │       │           └── fillRegistrationFormExceptField()
│   │   │       │
│   │   │       └── utils/
│   │   │           ├── WaitUtils.java
│   │   │           │   ├── Purpose: Explicit wait utilities
│   │   │           │   ├── waitForElementToBeVisible()
│   │   │           │   ├── waitForElementToBeClickable()
│   │   │           │   ├── waitForElementToBePresent()
│   │   │           │   ├── waitForAllElementsToBeVisible()
│   │   │           │   ├── waitForTextToBePresent()
│   │   │           │   └── waitForElementToDisappear()
│   │   │           │
│   │   │           └── CommonUtils.java
│   │   │               ├── Purpose: Common element interactions
│   │   │               ├── isElementDisplayed()
│   │   │               ├── isElementEnabled()
│   │   │               ├── clickElementUsingJS()
│   │   │               ├── scrollToElement()
│   │   │               ├── getElementText()
│   │   │               ├── getAttributeValue()
│   │   │               ├── clearAndFillTextField()
│   │   │               ├── getElementCount()
│   │   │               ├── doMultipleElementsExist()
│   │   │               ├── acceptAlert()
│   │   │               ├── dismissAlert()
│   │   │               ├── getAlertText()
│   │   │               └── typeInAlert()
│   │   │
│   │   └── resources/
│   │       └── config.properties
│   │           ├── browser=chrome
│   │           ├── baseUrl=https://rahulshettyacademy.com/client/#/auth/register
│   │           ├── implicit_wait=10
│   │           ├── explicit_wait=15
│   │           └── headless=false
│   │
│   └── test/
│       └── java/
│           └── com/rahulshetty/
│               └── tests/
│                   └── RegistrationTest.java
│                       ├── Purpose: Test cases for registration
│                       ├── extends TestBase
│                       │
│                       ├── Test Case 1:
│                       │   ├── testRegistrationWithAllValidFields()
│                       │   ├── Priority: 1
│                       │   └── Verifies: Successful registration
│                       │
│                       └── Test Case 2:
│                           ├── testRegistrationWithOneFieldEmpty()
│                           ├── Priority: 2
│                           └── Verifies: Validation error handling
│
├── pom.xml
│   ├── Project: RegistrationTestFramework
│   ├── Dependencies: Selenium, TestNG, WebDriverManager, Log4j
│   └── Build Plugins: Maven Compiler, Maven Surefire
│
├── testng.xml
│   ├── Suite Name: RegistrationTestSuite
│   ├── Test Classes: RegistrationTest
│   └── Test Methods: Both test cases
│
├── README.md
│   ├── Project overview
│   ├── Framework architecture
│   ├── Package descriptions
│   ├── Locators and methods
│   ├── Test cases
│   └── How to run guide
│
├── QUICKSTART.md
│   ├── Prerequisites
│   ├── Setup steps
│   ├── Configuration
│   ├── How to run
│   └── Troubleshooting
│
├── PROJECT_FILES_OVERVIEW.md
│   ├── Detailed file descriptions
│   └── Complete inventory
│
├── .gitignore
│   └── Exclude unnecessary files
│
└── ARCHITECTURE.md (This file)
    └── Complete structure diagram
```

## Technology Stack

```
┌─────────────────────────────────────────────┐
│        Test Automation Framework             │
├─────────────────────────────────────────────┤
│                                             │
│  Layer 1: Test Execution                   │
│  ├── TestNG (Test Framework)                │
│  ├── RegistrationTest (Test Cases)          │
│  └── TestBase (Base Setup/Teardown)         │
│                                             │
│  Layer 2: Page Object Model                │
│  ├── RegistrationPagePOM                    │
│  ├── Locators                               │
│  └── Action Methods                         │
│                                             │
│  Layer 3: Utilities                        │
│  ├── WaitUtils (Explicit Waits)            │
│  ├── CommonUtils (Common Actions)          │
│  └── ConfigReader (Configuration)          │
│                                             │
│  Layer 4: Selenium WebDriver                │
│  ├── Chrome Driver                          │
│  ├── Firefox Driver                         │
│  └── WebDriverManager (Auto setup)          │
│                                             │
└─────────────────────────────────────────────┘
```

## Framework Design Principles

### 1. Page Object Model (POM)
- Separates page elements from test logic
- Locators defined as private By objects
- Action methods for each interaction
- No @FindBy annotations used

### 2. Single Responsibility Principle
- Each class has one specific purpose
- TestBase: Driver management
- ConfigReader: Configuration reading
- WaitUtils: Wait operations
- CommonUtils: Common operations
- RegistrationPagePOM: Page interactions
- RegistrationTest: Test logic

### 3. Configuration-Driven
- All settings in external properties file
- Easy modification without code changes
- Environment-specific configurations

### 4. Explicit Waits
- Reduces flakiness
- Better performance
- Element-specific waits
- Custom timeout support

### 5. Reusability
- Base class inheritance
- Utility methods for common tasks
- Shareable action methods
- Modular code structure

## Execution Flow

```
1. Test Starts
   ↓
2. @BeforeMethod (TestBase)
   ├── Initialize WebDriver
   ├── Set wait times
   └── Navigate to base URL
   ↓
3. Test Method Execution
   ├── Create POM instance
   ├── Call action methods
   ├── Perform assertions
   └── Generate results
   ↓
4. @AfterMethod (TestBase)
   ├── Capture any errors
   ├── Close WebDriver
   └── Clean up resources
   ↓
5. Test Ends
```

## Key Features

✓ **No @FindBy Annotations**: All locators as By objects
✓ **POM Pattern**: Clean separation of concerns
✓ **Configuration Driven**: External properties file
✓ **Explicit Waits**: Reliable element detection
✓ **Cross-Browser**: Chrome and Firefox support
✓ **Error Handling**: Proper exception management
✓ **Code Reusability**: Inherited and utility methods
✓ **Maintainability**: Clear structure and naming
✓ **Documentation**: Comprehensive docs included

## Maintenance & Scalability

### Adding New Test Cases
1. Add test method to RegistrationTest.java
2. Follow existing naming convention
3. Set appropriate priority
4. Add detailed JavaDoc comments

### Adding New Pages
1. Create new POM class in pom package
2. Define locators as By objects
3. Create action methods for interactions
4. Use WaitUtils for reliability

### Modifying Locators
1. Update locator in appropriate POM class
2. Locators are centralized - one location to change
3. Test automatically uses updated locator

### Adding New Utilities
1. Create utility class in utils package
2. Add static methods for reusability
3. Use in POM or test classes as needed
