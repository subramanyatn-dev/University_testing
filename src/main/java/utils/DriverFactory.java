package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {
    private static WebDriver driver;

    public static WebDriver getDriver() {
        try{
            if (driver == null) {
                driver = new ChromeDriver();
                driver.manage().window().maximize();
            }
        } catch (Exception e) {
            System.out.println(" Error creating WebDriver: " + e.getMessage());
        }
        return driver;
    }

    public static void quitDriver() {
        System.out.println(" DriverFactory.quitDriver() called");
        if (driver != null) {
            try {
                System.out.println(" Quitting WebDriver...");
                driver.quit();
                driver = null;
                System.out.println(" WebDriver quit successfully and set to null");
            } catch (Exception e) {
                System.out.println(" Error quitting driver: " + e.getMessage());
                driver = null; 
            }
        } else {
            System.out.println(" Driver is already null, nothing to quit");
        }
    }
}
