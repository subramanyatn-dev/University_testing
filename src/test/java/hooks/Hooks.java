package hooks;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import pages.LoginPage;
import utils.DriverFactory;

public class Hooks {
    public static WebDriver driver; // public so other classes can access

    @Before
    public void setUp() {
        System.out.println("🚀 HOOKS @Before: Starting test setup...");
        try {
            driver = DriverFactory.getDriver();
            System.out.println("✅ Driver created successfully");
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
            driver.get("https://webapps.tekstac.com/SeleniumApp1/SmartUniversity/login.html");

            LoginPage loginPage = new LoginPage(driver);
            int maxAttempts = 3;

            for (int attempt = 1; attempt <= maxAttempts; attempt++) {
                System.out.println("Login attempt " + attempt + "/" + maxAttempts);
                loginPage.login("admin", "admin#123");

                if (loginPage.isLoginSuccessful()) {
                    System.out.println("✅ Login successful");
                    return;
                }

                System.out.println("❌ Login failed");
                if (attempt < maxAttempts) driver.navigate().refresh();
            }

            throw new RuntimeException("Login failed after " + maxAttempts + " attempts");

        } catch (Exception e) {
            System.out.println("❌ Setup failed, quitting driver: " + e.getMessage());
            DriverFactory.quitDriver();
            throw new RuntimeException("Setup failed: " + e.getMessage(), e);
        }
    }

    @After
    public void tearDown() {
        System.out.println("🛑 HOOKS @After: Starting teardown...");
        try {
            DriverFactory.quitDriver();
            System.out.println("✅ Driver quit successfully in @After");
        } catch (Exception e) {
            System.out.println("❌ Error in tearDown: " + e.getMessage());
        }
    }
}
