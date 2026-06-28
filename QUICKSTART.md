# Quick Start Guide

## Prerequisites
- Java 11 or higher installed
- Maven 3.6+ installed
- Chrome or Firefox browser installed
- IDE (IntelliJ IDEA or Eclipse) - optional

## Setup Steps

### 1. Clone or Extract Project
```bash
cd RegistrationTestFramework
```

### 2. Install Dependencies
```bash
mvn clean install
```

### 3. Configure Settings (Optional)
Edit `src/main/resources/config.properties`:
```properties
browser=chrome              # Change to firefox if needed
baseUrl=https://rahulshettyacademy.com/client/#/auth/register
implicit_wait=10            # Adjust if needed
explicit_wait=15            # Adjust if needed
headless=false              # Set to true for headless mode
```

### 4. Run Tests

#### Option A: Run All Tests
```bash
mvn clean test
```

#### Option B: Run Specific Test Class
```bash
mvn clean test -Dtest=RegistrationTest
```

#### Option C: Run Specific Test Method
```bash
mvn clean test -Dtest=RegistrationTest#testRegistrationWithAllValidFields
```

#### Option D: Run from IDE
1. Right-click on `testng.xml` → Select "Run"
2. Or right-click on `RegistrationTest.java` → Select "Run Tests"

## Project Structure Overview

```
src/main/java/com/rahulshetty/
├── base/
│   └── TestBase.java              → Driver initialization
├── config/
│   └── ConfigReader.java          → Read config.properties
├── pom/
│   └── RegistrationPagePOM.java   → Page Object Model
└── utils/
    └── WaitUtils.java             → Wait utilities
```

## Key Classes

### TestBase.java
- Initializes WebDriver before each test
- Closes WebDriver after each test
- Configurable via config.properties

### ConfigReader.java
- Reads all configuration from properties file
- Static methods for easy access

### WaitUtils.java
- Provides explicit wait methods
- Reduces flakiness in tests

### RegistrationPagePOM.java
- Contains all page elements as locators
- Contains all interaction methods
- No @FindBy annotations (manual locator management)

## Test Cases

### Test 1: Valid Registration
Tests successful registration with all valid fields filled

### Test 2: Empty Field Validation
Tests validation error when first name is left empty

## Test Output
After running tests, check console for:
- ✓ Test passed messages
- ✗ Test failed messages
- Detailed step-by-step logs

## Troubleshooting

### Issue: "Chrome driver not found"
**Solution**: WebDriverManager should handle this automatically. If not:
```bash
mvn clean install -U
```

### Issue: "Element not found"
**Solution**: Check if the website structure changed. Update locators in RegistrationPagePOM.java

### Issue: "Timeout exception"
**Solution**: Increase wait times in config.properties

### Issue: "Port already in use" (for headless mode)
**Solution**: Kill existing processes or change browser settings

## Important Notes

✓ No @FindBy annotations - All locators defined as By objects  
✓ POM (Page Object Model) pattern - Clean code structure  
✓ Configuration-driven - Easy to modify settings  
✓ Explicit waits - Reliable element detection  
✓ Cross-browser support - Chrome and Firefox  

## Next Steps

1. Review the POM class to understand all available methods
2. Run the test cases to verify setup
3. Modify test data as needed
4. Add more test cases as required
5. Integrate with CI/CD pipeline

## Contact & Support

For issues or enhancements, refer to the README.md file for detailed documentation.
