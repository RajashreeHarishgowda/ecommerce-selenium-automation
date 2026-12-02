
package automation.tests;

import automation.Base.BaseClass;
import automation.pages.LoginPage;
import automation.pages.ProductsPage;
import automation.pages.CartPage;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RemoveCartTest extends BaseClass {

    @Test
    public void verifyRemoveProductFromCart() {

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        // Add Backpack to cart
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();

        // Open cart
        driver.findElement(By.className("shopping_cart_link")).click();

        // Remove Backpack
        CartPage cartPage = new CartPage(driver);
        cartPage.removeBackpack();

        // Validate cart is empty
        int itemCount = cartPage.getCartItemCount();

        Assert.assertEquals(itemCount, 0,
                "Cart is not empty!");
    }
}
