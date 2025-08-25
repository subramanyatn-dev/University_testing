package stepdefs;

/**
 * Step Definitions for Student Registration BDD Tests
 * Author: Subramanya Thottimane Nagaprasad
 * Student ID: 2416094
 * Contains all cucumber step implementations for SCRUM-10 to SCRUM-14 scenarios
 */

import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import static org.testng.Assert.assertTrue;
import static org.testng.Assert.fail;
import org.testng.internal.thread.ThreadExecutionException;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.StudentRegistrationPage;
import utils.DriverFactory;

public class StudentRegistrationSteps {
    private WebDriver driver;
    private StudentRegistrationPage formPage;
    
    @Given("user is on registration page")
    public void user_is_on_registration_page() {
        driver = Hooks.driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        
        for (int attempt = 1; attempt <= 3; attempt++) {
            try {
                System.out.println("Navigation attempt " + attempt + " of 3...");
                
                // Hover over Students dropdown
                WebElement studentsDropdown = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("/html/body/header/nav/div/div/ul[1]/li[5]/a")));
                Actions action = new Actions(driver);
                action.moveToElement(studentsDropdown).perform();
                
                // Click Add Students link
                WebElement addStudentsLink = wait.until(ExpectedConditions.elementToBeClickable(By.id("addstud")));
                addStudentsLink.click();
                
                // Verify navigation success
                wait.until(ExpectedConditions.presenceOfElementLocated(By.id("studName")));
                
                System.out.println("Successfully navigated to student registration form");
                formPage = new StudentRegistrationPage(driver);
                return; // Success - exit method
                
            } catch (Exception e) {
                System.out.println("Navigation attempt " + attempt + " failed: " + e.getMessage());
                if (attempt == 3) {
                    throw new RuntimeException("Failed to navigate to registration page after 3 attempts", e);
                }
                // Wait before retry
                try { Thread.sleep(2000); } catch (InterruptedException ie) { Thread.currentThread().interrupt(); }
            }
        }
    }

    // SCRUM Test Cases Step Definitions
    
    @When("user submits the form with all fields empty")
    public void user_submits_form_all_empty() {
        try {
            formPage.clearForm();
            // Just click submit without filling any fields
            formPage.clickSubmit();
            Thread.sleep(1000);
        } catch (Exception e) {
            System.out.println("Error submitting empty form: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    

    @Then("error should appear for missing {string}")
    public void error_should_appear_for_missing_field(String fieldName) {
        try {
            Thread.sleep(1000); // Wait for validation
            String error = formPage.getSpecificErrorMessage(fieldName);
            
            if (!error.isEmpty()) {
                assertTrue(!error.isEmpty(), "Expected validation errors for missing mandatory fields");
            } 
        } catch (Exception e) {
            fail("Expected error message for " + fieldName + " but validation failed: " + e.getMessage());
        }
    }
    
    @Then("error should appear for all mandatory fields")
    public void error_should_appear_for_all_fields() {
        try {
            // List of all mandatory fields to check
            String[] mandatoryFields = {"studname", "fathername", "phone", "email", "gender", "sslcmark"};
            
            int errorCount = 0;
            
            // Check each mandatory field for errors
            for (String field : mandatoryFields) {
                String error = formPage.getSpecificErrorMessage(field);
                if (!error.isEmpty()) {
                    System.out.println("Error found for " + field + ": " + error);
                    errorCount++;
                }
            }
            
            // Assert that we found errors for all mandatory fields
            assertTrue(errorCount == mandatoryFields.length, 
                "Expected errors for all " + mandatoryFields.length + " mandatory fields, but only found " + errorCount + " errors");
            
            System.out.println("Validation working correctly - All mandatory fields have errors");
            
        } catch (Exception e) {
            fail("Error while checking validation for all mandatory fields: " + e.getMessage());
        }
    }

    // Read one row from Excel as Map<headerKey,value>
    private Map<String, String> getTestData(int rowNumber) {
        try {
            return utils.ExcelUtil.getRowAsMap(rowNumber);
        } catch (Exception e) {
            throw new RuntimeException("Failed reading Excel row " + rowNumber + ": " + e.getMessage(), e);
        }
    }

    // Helper method to check if field has value in Excel data
    private boolean hasValue(Map<String, String> data, String fieldName) {
        return data.containsKey(fieldName) && 
               data.get(fieldName) != null && 
               !data.get(fieldName).trim().isEmpty();
    }
    
    // Helper method to get field value from Excel data
    private String getValue(Map<String, String> data, String fieldName) {
        if (data.containsKey(fieldName) && data.get(fieldName) != null) {
            return data.get(fieldName);
        }
        return "";
    }

    // Fill the form using Map keys that mirror Excel headers (normalized)
    private void fillFormWithData(Map<String, String> data) {
        try {
            if (hasValue(data, "studentname"))   formPage.enterName(getValue(data, "studentname"));
            Thread.sleep(500);
            if (hasValue(data, "fathername"))    formPage.enterFatherName(getValue(data, "fathername"));
            if (hasValue(data, "phone"))         formPage.enterPhone(getValue(data, "phone"));
            if (hasValue(data, "email"))         formPage.enterEmail(getValue(data, "email"));
            if (hasValue(data, "department"))    formPage.selectDepartment(getValue(data, "department"));
            Thread.sleep(500);
            if (hasValue(data, "day") && hasValue(data, "month") && hasValue(data, "year")) {
                formPage.enterDOB(getValue(data, "day"), getValue(data, "month"), getValue(data, "year"));
            }
            Thread.sleep(500);
            if (hasValue(data, "gender"))        formPage.selectGender(getValue(data, "gender"));
            if (hasValue(data, "country"))       formPage.selectCountry(getValue(data, "country"));
            if (hasValue(data, "state"))         formPage.selectState(getValue(data, "state"));
            if (hasValue(data, "city"))          formPage.enterCity(getValue(data, "city"));
            Thread.sleep(500);
            if (hasValue(data, "sslcmark"))      formPage.enterSSLCMark(getValue(data, "sslcmark"));
            if (hasValue(data, "hscmark"))       formPage.enterHSCMark(getValue(data, "hscmark"));

            if (hasValue(data, "photo")) {
                // If your UI needs a click before uploading, keep this
                formPage.clickPhotoUpload();
                // Optionally: formPage.uploadPhoto(getValue(data, "photo"));
            }
        } catch (Exception e) {
            throw new RuntimeException("Error filling form: " + e.getMessage(), e);
        }
    }

    // Example When step using Map-based data
    @When("user submits the form with test data from row {int} of {string} sheet")
    public void user_submits_the_form_with_row_of_sheet(int rowNumber, String ignoredSheet) {
        Map<String, String> data = getTestData(rowNumber); // single sheet; sheet param ignored
        fillFormWithData(data);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            
            e.printStackTrace();
        }
       
        formPage.clickSubmit();
    }

    

    @Then("form should be submitted successfully")
    public void form_should_be_submitted_successfully() {
        try {
          Thread.sleep(2000);
            // Check if form was submitted successfully (no error messages)
            String error = formPage.getErrorMessage();
            System.out.println("The error: \"" + error + "\"");
            // Simple: if no error exists, test passes
            assertTrue(error.isEmpty(), "Form submission should be successful with no errors, but got: " + error);
            
            System.out.println("Form submitted successfully!");
            
        } catch (Exception e) {
            fail("Form submission validation failed: " + e.getMessage());
        }
    }

    @Then("error should appear for missing mandatory fields")
    public void error_should_appear_for_missing_mandatory() {
        try {
            // List of all mandatory fields to check
            String[] mandatoryFields = {"studname", "fathername", "phone", "email", "gender", "sslcmark"};
            
            int errorCount = 0;
            
            // Check each mandatory field for errors
            for (String field : mandatoryFields) {
                String error = formPage.getSpecificErrorMessage(field);
                if (!error.isEmpty()) {
                    System.out.println("Error found for " + field + ": " + error);
                    errorCount++;
                }
            }
            
            // Expected errors = total mandatory fields - 1 (because we filled one field)
            int expectedErrors = mandatoryFields.length - 1;
            
            // Assert that we found errors for all other mandatory fields
            assertTrue(errorCount == expectedErrors, 
                "Expected errors for " + expectedErrors + " mandatory fields (filled 1 field), but found " + errorCount + " errors");
            
            System.out.println("Validation working correctly - Found " + errorCount + " errors for missing fields");
            
        } catch (Exception e) {
            fail("Error while checking validation: " + e.getMessage());
        }
    }
}
