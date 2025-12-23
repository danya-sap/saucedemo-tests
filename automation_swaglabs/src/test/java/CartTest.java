import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class CartTest extends BaseTest {

    @BeforeEach
    public void loginAndAddItemsToCart() {
        navigateToSauceDemo();
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // add some items to cart for testing
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
    }

    @Test
    public void testNavigateToCart() {
        System.out.println("Test: Navigate to shopping cart");

        // click cart
        driver.findElement(By.className("shopping_cart_link")).click();

        // verify were on cart page
        WebElement cartTitle = driver.findElement(By.className("title"));
        assertEquals("Your Cart", cartTitle.getText(), "Should be on cart page");

        // verify cart items count
        List<WebElement> cartItems = driver.findElements(By.className("cart_item"));
        assertEquals(2, cartItems.size(), "Cart should have 2 items");

        System.out.println("Successfully navigated to cart with " + cartItems.size() + " items");
    }

    @Test
    public void testCartItemsDetails() {
        System.out.println("Test: Verify cart items details");

        // go to cart
        driver.findElement(By.className("shopping_cart_link")).click();

        // get cart items
        List<WebElement> cartItems = driver.findElements(By.className("cart_item"));

        for (WebElement item : cartItems) {
            String itemName = item.findElement(By.className("inventory_item_name")).getText();
            String itemPrice = item.findElement(By.className("inventory_item_price")).getText();
            WebElement removeButton = item.findElement(By.tagName("button"));

            assertTrue(!itemName.isEmpty(), "Item name should not be empty");
            assertTrue(!itemPrice.isEmpty(), "Item price should not be empty");
            assertTrue(removeButton.isDisplayed(), "Remove button should be displayed");

            System.out.println("Cart Item: " + itemName + " - " + itemPrice);
        }

        System.out.println("Cart items have correct details");
    }

    @Test
    public void testRemoveItemFromCartPage() {
        System.out.println("Test: Removing item(s) from cart page");

        // go to cart
        driver.findElement(By.className("shopping_cart_link")).click();

        // remove first item
        driver.findElement(By.id("remove-sauce-labs-backpack")).click();
        System.out.println("Removed 'Sauce Labs Backpack' from cart page");

        // checking if we have 1 item
        List<WebElement> cartItems = driver.findElements(By.className("cart_item"));
        assertEquals(1, cartItems.size(), "Should have 1 item left in cart");

        // verify correct item remains
        String remainingItem = cartItems.get(0).findElement(By.className("inventory_item_name")).getText();
        assertEquals("Sauce Labs Bike Light", remainingItem);

        System.out.println("Correctly removed item from cart page. Remaining: " + remainingItem);
    }

    @Test
    public void testContinueShopping() {
        System.out.println("Test: Continuing shopping from cart");

        // go to cart
        driver.findElement(By.className("shopping_cart_link")).click();

        // click continue shopping button
        driver.findElement(By.id("continue-shopping")).click();

        // verify wee back to products page
        WebElement productsTitle = driver.findElement(By.className("title"));
        assertEquals("Products", productsTitle.getText());

        System.out.println("Successfully continued shopping");
    }

    @Test
    public void testProceedToCheckoutFromCart() {
        System.out.println("Test: Proceed to checkout from cart");

        // go to cart
        driver.findElement(By.className("shopping_cart_link")).click();

        // click on checkout button
        driver.findElement(By.id("checkout")).click();

        // verify were on checkout page
        WebElement checkoutTitle = driver.findElement(By.className("title"));
        assertEquals("Checkout: Your Information", checkoutTitle.getText());

        System.out.println("Successfully proceeded to checkout");
    }
}