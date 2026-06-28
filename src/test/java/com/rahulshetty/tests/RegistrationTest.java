package com.rahulshetty.tests;

import com.rahulshetty.base.TestBase;
import com.rahulshetty.pom.RegistrationPagePOM;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Registration Test Class
 * Contains test cases for registration functionality
 */
public class RegistrationTest extends TestBase {

    private RegistrationPagePOM registrationPage;

    // ==================== TEST CASE 1: REGISTRATION WITH ALL VALID FIELDS ====================
    
    /**
     * Test Case 1: Register with all fields valid input
     * Description: This test verifies that a user can successfully register 
     *              with all mandatory fields filled with valid data
     * Steps:
     *      1. Open Registration Page
     *      2. Fill First Name with valid data
     *      3. Fill Last Name with valid data
     *      4. Fill Email with valid email format
     *      5. Fill Phone Number with valid 10-digit number
     *      6. Select Occupation from dropdown
     *      7. Select Gender (Male/Female)
     *      8. Fill Password with valid format
     *      9. Fill Confirm Password (same as password)
     *      10. Check Age Confirmation checkbox
     *      11. Click Register button
     *      12. Verify success message appears
     */
    @Test(priority = 1, description = "Registration with all fields valid input")
    public void testRegistrationWithAllValidFields() {
        // Initialize POM
        registrationPage = new RegistrationPagePOM(driver);

        // Verify page is loaded
        Assert.assertTrue(registrationPage.isFirstNameFieldVisible(), 
                "Registration page is not loaded");

        // Fill registration form with valid data
        registrationPage.fillRegistrationForm(
                "John",                    // First Name
                "Doe",                     // Last Name
                "john.doe@gmail.com",      // Email
                "9876543210",              // Phone Number
                "Engineer",                // Occupation
                "Male",                    // Gender
                "Password@123",            // Password
                "Password@123"             // Confirm Password
        );

        // Click Register button
        registrationPage.clickRegisterButton();

        // Wait for success message and verify registration
        try {
            Thread.sleep(2000); // Wait for page to load after registration
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Verify registration is successful
        Assert.assertTrue(registrationPage.isRegistrationSuccessful(), 
                "Registration was not successful");
        Assert.assertEquals(registrationPage.getSuccessMessageText(), 
                "Account Created Successfully", 
                "Success message does not match");

        System.out.println("✓ Test Case 1 Passed: Registration with all valid fields");
    }

    // ==================== TEST CASE 2: REGISTRATION WITH ONE FIELD EMPTY ====================
    
    /**
     * Test Case 2: Register with one mandatory field empty
     * Description: This test verifies that the registration form validation works
     *              when one mandatory field is left empty (First Name)
     * Steps:
     *      1. Open Registration Page
     *      2. Fill all fields except First Name (leave it empty)
     *      3. Fill Last Name with valid data
     *      4. Fill Email with valid email format
     *      5. Fill Phone Number with valid 10-digit number
     *      6. Select Occupation from dropdown
     *      7. Select Gender (Male/Female)
     *      8. Fill Password with valid format
     *      9. Fill Confirm Password (same as password)
     *      10. Check Age Confirmation checkbox
     *      11. Click Register button
     *      12. Verify that registration fails or validation error appears
     *      13. Verify success message does NOT appear
     */
    @Test(priority = 2, description = "Registration with one mandatory field empty")
    public void testRegistrationWithOneFieldEmpty() {
        // Initialize POM
        registrationPage = new RegistrationPagePOM(driver);

        // Verify page is loaded
        Assert.assertTrue(registrationPage.isFirstNameFieldVisible(), 
                "Registration page is not loaded");

        // Fill registration form with one field empty (skipping firstName)
        registrationPage.fillRegistrationFormExceptField(
                "John",                    // First Name - will NOT be filled
                "Doe",                     // Last Name
                "john.smith@gmail.com",    // Email
                "9876543211",              // Phone Number
                "Student",                 // Occupation
                "Female",                  // Gender
                "Password@456",            // Password
                "Password@456",            // Confirm Password
                "firstName"                // Field to skip/leave empty
        );

        // Verify that firstName field is empty
        String firstNameValue = registrationPage.getFirstNameValue();
        Assert.assertEquals(firstNameValue, "", 
                "First Name field should be empty");

        // Click Register button
        registrationPage.clickRegisterButton();

        // Wait for validation error
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Verify that registration failed (success message should NOT appear)
        Assert.assertFalse(registrationPage.isRegistrationSuccessful(), 
                "Registration should fail when mandatory field is empty");

        System.out.println("✓ Test Case 2 Passed: Registration with one field empty - validation working correctly");
    }
}
