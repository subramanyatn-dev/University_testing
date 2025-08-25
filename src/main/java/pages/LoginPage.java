package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    private final WebDriver driver;
    
    // Login form locators
    private final By usernameField = By.id("username");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("submit");
    private final By captchaInput = By.id("captcha");
    private final By captchaResult = By.id("result");
    private final By rememberMe = By.id("remember-me");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    
    private void waitForElement(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void enterUsername(String username) {
        waitForElement(usernameField);
        WebElement element = driver.findElement(usernameField);
        element.clear();
        element.sendKeys(username);
    }
    
    public void enterPassword(String password) {
        waitForElement(passwordField);
        WebElement element = driver.findElement(passwordField);
        element.clear();
        element.sendKeys(password);
    }
    
    public void enterCaptcha() {
        waitForElement(captchaResult);
        String captchaValue = driver.findElement(captchaResult).getText();
        
        waitForElement(captchaInput);
        WebElement element = driver.findElement(captchaInput);
        element.clear();
        element.sendKeys(captchaValue);
    }
    
    public void clickLogin() {
        waitForElement(loginButton);
        driver.findElement(loginButton).click();
    }
    
    public void login(String username, String password) {
        System.out.println("Starting login process...");
        
        enterUsername(username);
        System.out.println("Entered username: " + username);
        try { Thread.sleep(1000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        
        enterPassword(password);
        System.out.println("Entered password");
        try { Thread.sleep(1000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        
        enterCaptcha();
        System.out.println("Entered captcha");
        try { Thread.sleep(1000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        
        clickLogin();
        System.out.println("Clicked login button, waiting for response...");
        try { Thread.sleep(2000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        
        // Wait for and handle the alert
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.alertIsPresent());
            String alertText = driver.switchTo().alert().getText();
            if (alertText.contains("Login Successful")) {
                driver.switchTo().alert().accept();
            }
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            System.out.println("Alert was not present or could not be handled: " + e.getMessage());
        }
    }
    
    public boolean isLoginSuccessful() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(d -> d.getCurrentUrl().endsWith("index.html"));
            return driver.getCurrentUrl().endsWith("index.html");
        } catch (Exception e) {
            return false;
        }
    }
}
