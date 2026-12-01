
package automation.Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class BaseClass {

    protected WebDriver driver;

    @BeforeMethod
    public void setup() {

        // Launch browser
        driver = new ChromeDriver();

        // Maximize browser
        driver.manage().window().maximize();

        // Navigate to application
        driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod
    public void tearDown() {

        // Close browser
        if (driver != null) {
            driver.quit();
        }
    }
}
