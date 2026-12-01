
package automation.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest {

    @Test
    public void verifyLoginPageTitle() {

        // Launch browser
        WebDriver driver = new ChromeDriver();

        // Maximize browser
        driver.manage().window().maximize();

        // Navigate to application
        driver.get("https://www.saucedemo.com/");

        // Get page title
        String actualTitle = driver.getTitle();

        System.out.println("Page Title: " + actualTitle);

        // Verify page title
        Assert.assertEquals(actualTitle, "Swag Labs");

        // Close browser
        driver.quit();
    }
}
