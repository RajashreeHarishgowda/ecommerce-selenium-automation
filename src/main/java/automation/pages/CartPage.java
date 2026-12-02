
package automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    WebDriver driver;

    // Locators
    By cartProductName = By.className("inventory_item_name");
    By cartProductPrice = By.className("inventory_item_price");
    By removeButton = By.id("remove-sauce-labs-backpack");
    By cartBadge = By.className("shopping_cart_badge");
    By cartItems = By.className("cart_item");

    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Get product name
    public String getProductName() {
        return driver.findElement(cartProductName).getText();
    }

    // Get product price
    public String getProductPrice() {
        return driver.findElement(cartProductPrice).getText();
    }

    // Remove product from cart
    public void removeBackpack() {
        driver.findElement(removeButton).click();
    }

    // Check cart badge
    public boolean isCartBadgeDisplayed() {
        return driver.findElements(cartBadge).size() > 0;
    }

    // Get cart item count
    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }
}
