
package automation.tests;

import automation.Base.BaseClass;
import automation.pages.LoginPage;
import automation.pages.ProductsPage;
import automation.pages.CartPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseClass {

    @Test
    public void verifyCartDetails() {

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        // Add Backpack to cart
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();

        // Open cart
        driver.findElement(
            org.openqa.selenium.By.className("shopping_cart_link")
        ).click();

        // Cart page operations
        CartPage cartPage = new CartPage(driver);

        String actualName = cartPage.getProductName();
        String actualPrice = cartPage.getProductPrice();

        // Validations
        Assert.assertEquals(actualName, "Sauce Labs Backpack");
        Assert.assertEquals(actualPrice, "$29.99");
    }
}
