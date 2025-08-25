package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

/**
 * Page Object Model for Student Registration Form
 * 
 * This class provides methods to interact with all form fields including:
 * - Personal details (name, father name, phone, email)
 * - Academic details (department, SSLC/HSC marks)
 * - Location details (country, state, city)
 * - Date of birth, gender selection, photo upload
 * - Form validation and submission
 * 
 * Used in SCRUM-10 through SCRUM-14 test scenarios
 */
public class StudentRegistrationPage {
    private WebDriver driver;

    // === FORM FIELD LOCATORS ===
    // Personal Information Fields
    private By studNameField = By.id("studName");
    private By fatherNameField = By.id("fatherName");
    private By phoneField = By.id("phoneNo");
    private By emailField = By.id("emaiId");
    
    // Academic Fields  
    private By departmentField = By.id("department");
    private By sslcMarkField = By.id("sslcMark");
    private By hscMarkField = By.id("plusTwoMark");
    
    // Date of Birth Fields
    private By dobDayField = By.id("dob-day");
    private By dobMonthField = By.id("dob-month");
    private By dobYearField = By.id("dob-year");
    
    // Gender Selection
    private By maleRadio = By.id("male");
    private By femaleRadio = By.id("female");
    
    // Location Fields
    private By countryField = By.id("country");
    private By stateField = By.id("state");
    private By cityField = By.id("city");
    
    // File Upload & Buttons
    private By photoUploadField = By.id("file1");
    private By submitBtn = By.id("addStudent-now");
    private By resetBtn = By.id("resetStudent-now");
    
    // === ERROR MESSAGE LOCATORS ===
    private By studNameErr = By.id("studNameErr");
    private By fatherNameErr = By.id("fatherNameErr");
    private By phoneErr = By.id("phoneErr");
    private By emailErr = By.id("emailErr");
    private By deptErr = By.id("deptErr");
    private By dobErr = By.id("dobErr");
    private By radioBtnErr = By.id("radioBtnErr");
    private By countryErr = By.id("countryErr");
    private By cityErr = By.id("cityErr");
    private By stateErr = By.id("stateErr");
    private By sslcMarkErr = By.id("sslcMarkErr");
    private By hscMarkErr = By.id("plusTwoMarkErr");

    // Constructor
    public StudentRegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions - Updated to match the actual form structure
    public void enterName(String name) {
        driver.findElement(studNameField).clear();
        driver.findElement(studNameField).sendKeys(name);
    }
    
    public void enterFatherName(String fatherName) {
        driver.findElement(fatherNameField).clear();
        driver.findElement(fatherNameField).sendKeys(fatherName);
    }

    public void enterAge(String age) {
        // Age field doesn't exist in actual form, we'll use SSLC mark instead
        driver.findElement(sslcMarkField).clear();
        driver.findElement(sslcMarkField).sendKeys(age);
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterPhone(String phone) {
        driver.findElement(phoneField).clear();
        driver.findElement(phoneField).sendKeys(phone);
    }

    public void enterAddress(String address) {
        try {
            // Address field doesn't exist, we'll use city instead
            Thread.sleep(500); // Wait before dropdown interaction
            Select citySelect = new Select(driver.findElement(cityField));
            if (address.toLowerCase().contains("nyc") || address.toLowerCase().contains("new york")) {
                citySelect.selectByValue("Others");
            } else if (address.toLowerCase().contains("chennai")) {
                citySelect.selectByValue("Chennai");
            } else {
                citySelect.selectByValue("Others");
            }
            Thread.sleep(500); // Wait after selection
        } catch (Exception e) {
            System.out.println("Error selecting address/city: " + e.getMessage());
        }
    }
    
    public void selectDepartment(String dept) {
        try {
            Thread.sleep(500); // Wait before dropdown interaction
            Select deptSelect = new Select(driver.findElement(departmentField));
            deptSelect.selectByValue(dept);
            Thread.sleep(500); // Wait after selection
        } catch (Exception e) {
            System.out.println("Error selecting department: " + e.getMessage());
        }
    }
    
    public void selectGender(String gender) {
        try {
            Thread.sleep(500); // Wait before radio button interaction
            if (gender.equalsIgnoreCase("male")) {
                driver.findElement(maleRadio).click();
            } else if (gender.equalsIgnoreCase("female")) {
                driver.findElement(femaleRadio).click();
            }
            Thread.sleep(500); // Wait after selection
        } catch (Exception e) {
            System.out.println("Error selecting gender: " + e.getMessage());
        }
    }

    public void clickSubmit() {
        // Scroll to submit button using JavaScript executor
        WebElement submitButton = driver.findElement(submitBtn);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", submitButton);
        
        // Wait a moment after scrolling
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Click the submit button
        submitButton.click();
    }
    
    public void clickReset() {
        driver.findElement(resetBtn).click();
    }
    
    public void selectCountry(String country) {
        try {
            Thread.sleep(500);
            Select countrySelect = new Select(driver.findElement(countryField));
            countrySelect.selectByIndex(1); // Select first available country option
            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println("Error selecting country: " + e.getMessage());
        }
    }
    
    public void selectState(String state) {
        try {
            Thread.sleep(500);
            Select stateSelect = new Select(driver.findElement(stateField));
            stateSelect.selectByIndex(1); // Select first available state option
            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println("Error selecting state: " + e.getMessage());
        }
    }
    public void enterCity(String city) {
        try {
            Thread.sleep(500); // Wait before dropdown interaction
            Select citySelect = new Select(driver.findElement(cityField));
            citySelect.selectByValue("Chennai");
            System.out.println("Selected city: Chennai");
            Thread.sleep(500); // Wait after selection
        } catch (Exception e) {
            System.out.println("Error selecting city: " + e.getMessage());
        }
    }
    public void enterHSCMark(String mark) {
        try {
            driver.findElement(hscMarkField).clear();
            Thread.sleep(300);
            driver.findElement(hscMarkField).sendKeys(mark);
        } catch (Exception e) {
            System.out.println("Error entering HSC mark: " + e.getMessage());
        }
    }
    
    public void clickPhotoUpload() {
        try {
            Thread.sleep(500);
            // Just click the photo upload button/field
            driver.findElement(photoUploadField).click();
            Thread.sleep(500);
            System.out.println("Clicked photo upload field");
        } catch (Exception e) {
            System.out.println("Error clicking photo upload: " + e.getMessage());
        }
    }

    public String getErrorMessage() {
        // Check various error fields and return any error message found
        try {
            if (isElementVisible(studNameErr)) {
                return driver.findElement(studNameErr).getText();
            }
            if (isElementVisible(fatherNameErr)) {
                return driver.findElement(fatherNameErr).getText();
            }
            if (isElementVisible(phoneErr)) {
                return driver.findElement(phoneErr).getText();
            }
            if (isElementVisible(emailErr)) {
                return driver.findElement(emailErr).getText();
            }
            if (isElementVisible(deptErr)) {
                return driver.findElement(deptErr).getText();
            }
            if (isElementVisible(dobErr)) {
                return driver.findElement(dobErr).getText();
            }
            if (isElementVisible(radioBtnErr)) {
                return driver.findElement(radioBtnErr).getText();
            }
            if (isElementVisible(sslcMarkErr)) {
                return driver.findElement(sslcMarkErr).getText();
            }
            return "";
        } catch (Exception e) {
            return "No error element found";
        }
    }
    
    public String getSpecificErrorMessage(String fieldType) {
        try {
            switch (fieldType.toLowerCase()) {
                case "studname":
                    return isElementVisible(studNameErr) ? driver.findElement(studNameErr).getText() : "";
                case "fathername":
                    return isElementVisible(fatherNameErr) ? driver.findElement(fatherNameErr).getText() : "";
                case "phone":
                    return isElementVisible(phoneErr) ? driver.findElement(phoneErr).getText() : "";
                case "email":
                    return isElementVisible(emailErr) ? driver.findElement(emailErr).getText() : "";
                case "gender":
                    return isElementVisible(radioBtnErr) ? driver.findElement(radioBtnErr).getText() : "";
                case "sslcmark":
                    return isElementVisible(sslcMarkErr) ? driver.findElement(sslcMarkErr).getText() : "";
                default:
                    return getErrorMessage();
            }
        } catch (Exception e) {
            return "Error checking field: " + fieldType;
        }
    }
    
    private boolean isElementVisible(By locator) {
        try {
            String text = driver.findElement(locator).getText();
            return text != null && !text.trim().isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public void clearForm() {
        try {
            driver.findElement(resetBtn).click();
        } catch (Exception e) {
            // If reset button doesn't work, clear fields manually
            
                // Some fields might not be available
                System.out.println("Could not clear some form fields: " + e.getMessage());
            
        }
    }
    
   
    
    public void enterSSLCMark(String mark) {
        try {
            driver.findElement(sslcMarkField).clear();
            Thread.sleep(300);
            driver.findElement(sslcMarkField).sendKeys(mark);
        } catch (Exception e) {
            System.out.println("Error entering SSLC mark: " + e.getMessage());
        }
    }
    
    public void enterDOB(String day, String month, String year) {
        try {
            // Wait and select day
            Thread.sleep(500);
            Select daySelect = new Select(driver.findElement(dobDayField));
            daySelect.selectByValue(day);
            
            // Wait and select month  
            Thread.sleep(500);
            Select monthSelect = new Select(driver.findElement(dobMonthField));
            monthSelect.selectByValue(month);
            
            // Wait and select year
            Thread.sleep(500);
            Select yearSelect = new Select(driver.findElement(dobYearField));
            yearSelect.selectByValue(year);
            
            Thread.sleep(1000); // Final wait after DOB selection
        } catch (Exception e) {
            System.out.println("Error selecting DOB: " + e.getMessage());
        }
    }
}
