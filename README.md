# ecommerce-selenium-automation
In my current Selenium automation project, I am building an automation framework for an e-commerce application called SauceDemo.

I am using Java, Selenium WebDriver, TestNG and Maven.

Initially, I created a Maven project and configured the Selenium and TestNG dependencies.

Then I created a BaseClass to handle browser initialization and teardown using TestNG's @BeforeMethod and @AfterMethod annotations.

I created a LoginTest class that extends BaseClass to reuse the browser setup.

After that, I implemented the Page Object Model by creating a separate LoginPage class to maintain login page locators and reusable actions.

I passed the WebDriver instance through the constructor from LoginTest to LoginPage.

Finally, I executed the login test and validated the application URL using TestNG assertions. The test passed successfully.
