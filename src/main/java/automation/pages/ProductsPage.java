
package automation.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductsPage {

    WebDriver driver;

    // Product locators
    By productNames = By.xpath("//div[@class='inventory_item_name ']");
    By productPrices = By.xpath("//div[@class='inventory_item_price']");
    By addToCartBackpack = By.id("add-to-cart-sauce-labs-backpack");
    By cartCount = By.className("shopping_cart_badge");

    // Constructor
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Get all product names
    public void getProductNames() {

        List<WebElement> names = driver.findElements(productNames);

        for (WebElement name : names) {
            System.out.println(name.getText());
        }
    }

    // Get all product prices
    public void getProductPrices() {

        List<WebElement> prices = driver.findElements(productPrices);

        for (WebElement price : prices) {
            System.out.println(price.getText());
        }
    }

    // Add Backpack to cart
    public void addBackpackToCart() {
        driver.findElement(addToCartBackpack).click();
    }

    // Get cart count
    public String getCartCount() {
        return driver.findElement(cartCount).getText();
    }
}
