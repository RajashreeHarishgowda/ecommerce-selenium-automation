
package automation.tests;

import automation.Base.BaseClass;
import automation.pages.LoginPage;
import automation.pages.ProductsPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseClass {

    @Test
    public void verifyProducts() {

        // Login
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        // Product operations
        ProductsPage productsPage = new ProductsPage(driver);

        productsPage.getProductNames();
        productsPage.getProductPrices();

        // Add Backpack to cart
        productsPage.addBackpackToCart();

        // Validate cart count
        String actualCount = productsPage.getCartCount();

        Assert.assertEquals(actualCount, "1",
                "Cart count validation failed!");

    }
}
