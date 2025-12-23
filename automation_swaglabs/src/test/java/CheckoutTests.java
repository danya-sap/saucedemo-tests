import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import static org.junit.jupiter.api.Assertions.*;

public class CheckoutTests extends BaseTest {

    @BeforeEach
    public void loginAddItemsAndGoToCheckout() {
        navigateToSauceDemo();
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Add items to cart
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();

        // Go to cart and checkout
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.id("checkout")).click();
    }

    @Test
    public void testCheckoutWithValidInformation() {
        System.out.println("🧪 Test: Complete checkout with valid information");

        // Fill checkout information
        driver.findElement(By.id("first-name")).sendKeys("John");
        driver.findElement(By.id("last-name")).sendKeys("Doe");
        driver.findElement(By.id("postal-code")).sendKeys("12345");

        System.out.println("✅ Filled checkout information");

        // Continue to overview
        driver.findElement(By.id("continue")).click();

        // Verify overview page
        WebElement overviewTitle = driver.findElement(By.className("title"));
        assertEquals("Checkout: Overview", overviewTitle.getText());

        // Verify items in overview
        WebElement item1 = driver.findElement(By.id("item_4_title_link"));
        WebElement item2 = driver.findElement(By.id("item_0_title_link"));
        assertTrue(item1.isDisplayed());
        assertTrue(item2.isDisplayed());

        // Verify payment and shipping info
        WebElement paymentInfo = driver.findElement(By.xpath("//div[contains(text(),'SauceCard')]"));
        WebElement shippingInfo = driver.findElement(By.xpath("//div[contains(text(),'FREE PONY')]"));
        assertTrue(paymentInfo.isDisplayed());
        assertTrue(shippingInfo.isDisplayed());

        // Verify total calculation
        WebElement itemTotal = driver.findElement(By.className("summary_subtotal_label"));
        WebElement tax = driver.findElement(By.className("summary_tax_label"));
        WebElement total = driver.findElement(By.className("summary_total_label"));

        assertTrue(itemTotal.isDisplayed());
        assertTrue(tax.isDisplayed());
        assertTrue(total.isDisplayed());

        System.out.println("✅ Checkout overview displayed correctly");

        // Complete purchase
        driver.findElement(By.id("finish")).click();

        // Verify completion page
        WebElement completeHeader = driver.findElement(By.className("complete-header"));
        assertEquals("Thank you for your order!", completeHeader.getText());

        WebElement completeText = driver.findElement(By.className("complete-text"));
        assertTrue(completeText.getText().contains("Your order has been dispatched"));

        System.out.println("🎉 Order completed successfully!");
    }

    @Test
    public void testCheckoutWithMissingFirstName() {
        System.out.println("🧪 Test: Checkout with missing first name");

        // Fill only last name and postal code
        driver.findElement(By.id("last-name")).sendKeys("Doe");
        driver.findElement(By.id("postal-code")).sendKeys("12345");

        // Try to continue
        driver.findElement(By.id("continue")).click();

        // Verify error message
        WebElement errorElement = driver.findElement(By.cssSelector("[data-test='error']"));
        assertTrue(errorElement.isDisplayed());
        assertTrue(errorElement.getText().contains("First Name is required"));

        System.out.println("✅ Correctly showed error for missing first name");
    }

    @Test
    public void testCheckoutCancelFromInformationPage() {
        System.out.println("🧪 Test: Cancel checkout from information page");

        // Click Cancel button
        driver.findElement(By.id("cancel")).click();

        // Verify we're back to cart page
        WebElement cartTitle = driver.findElement(By.className("title"));
        assertEquals("Your Cart", cartTitle.getText());

        System.out.println("✅ Successfully cancelled checkout");
    }

    @Test
    public void testCheckoutCancelFromOverviewPage() {
        System.out.println("🧪 Test: Cancel checkout from overview page");

        // Fill information and continue to overview
        driver.findElement(By.id("first-name")).sendKeys("John");
        driver.findElement(By.id("last-name")).sendKeys("Doe");
        driver.findElement(By.id("postal-code")).sendKeys("12345");
        driver.findElement(By.id("continue")).click();

        // Cancel from overview page
        driver.findElement(By.id("cancel")).click();

        // Verify we're back to products page
        WebElement productsTitle = driver.findElement(By.className("title"));
        assertEquals("Products", productsTitle.getText());

        System.out.println("✅ Successfully cancelled checkout from overview");
    }
}