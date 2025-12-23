import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ProductTests extends BaseTest {

    @BeforeAll
    public static void classSetup() {
    }

    @BeforeEach
    public void login() {
        // login if we havent already
        String currentUrl = driver.getCurrentUrl();
        if (!currentUrl.contains("inventory.html")) {
            System.out.println("Logging in before test...");
            navigateToSauceDemo();
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            // making sure login was successful
            WebElement productsTitle = driver.findElement(By.className("title"));
            assertEquals("Products", productsTitle.getText());
            System.out.println("Login successful");
        } else {
            System.out.println("Already logged in, skipping login");
        }
    }

    @Test
    @Order(1)
    public void testDisplayProductCount() {
        System.out.println("Test 1: Display product count");

        // getting all products
        List<WebElement> products = driver.findElements(By.className("inventory_item"));

        // verifying we have exactly 6 products (as per saucedemo)
        assertEquals(6, products.size(), "Should display 6 products");
        System.out.println("Displaying " + products.size() + " products");

        // printing out products
        for (WebElement product : products) {
            String productName = product.findElement(By.className("inventory_item_name")).getText();
            System.out.println("Product: " + productName);
        }
    }

    @Test
    @Order(2)
    public void testAddProductToCart() {
        System.out.println("Test 2: Adding products to cart");

        // is cart empty?
        try {
            WebElement cartBadge = driver.findElement(By.className("shopping_cart_badge"));
            if (cartBadge.isDisplayed()) {
                // if not, remove all items in cart
                driver.findElement(By.className("shopping_cart_link")).click();
                List<WebElement> removeButtons = driver.findElements(By.xpath("//button[text()='Remove']"));
                for (WebElement button : removeButtons) {
                    button.click();
                }
                driver.findElement(By.id("continue-shopping")).click();
                System.out.println("Cleared cart before test");
            }
        } catch (Exception e) {
            // if yes, say so
            System.out.println("Cart is already empty");
        }

        // adding saucelabs backpack to cart
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        System.out.println("Added 'Sauce Labs Backpack' to cart");

        // checking we have 1 item in cart
        WebElement cartBadge = driver.findElement(By.className("shopping_cart_badge"));
        assertEquals("1", cartBadge.getText(), "Cart badge should show 1");

        // adding saucelabs bike light to cart
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
        System.out.println("Added 'Sauce Labs Bike Light' to cart");

        // verifying we have 2 items in cart
        assertEquals("2", cartBadge.getText(), "Cart badge should show 2");

        System.out.println("Products successfully added to cart");
    }

    @Test
    @Order(3)
    public void testRemoveProductFromCart() {
        System.out.println("Test 3: Removing products from cart");

        // ensure we have items in cart first
        try {
            WebElement cartBadge = driver.findElement(By.className("shopping_cart_badge"));
            String cartCount = cartBadge.getText();
            System.out.println("Cart currently has " + cartCount + " items");

            if (Integer.parseInt(cartCount) < 2) {
                // add some items if needed
                driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
                driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
                System.out.println("Added items to cart for test");
            }
        } catch (Exception e) {
            // cart is empty, add items
            driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
            driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
            System.out.println("Added items to cart for test");
        }

        // remove one product
        driver.findElement(By.id("remove-sauce-labs-backpack")).click();
        System.out.println("Removed 'Sauce Labs Backpack' from cart");

        // verifying cart shows "1"
        WebElement cartBadge = driver.findElement(By.className("shopping_cart_badge"));
        assertEquals("1", cartBadge.getText(), "Cart badge should show 1 after removal");

        System.out.println("Product successfully removed from cart");
    }

    @Test
    @Order(4)
    public void testProductSortingByNameAZ() {
        System.out.println("Test 4: Sort products by Name (A to Z)");

        // Get product names before sorting
        List<WebElement> productsBefore = driver.findElements(By.className("inventory_item_name"));
        String firstProductBefore = productsBefore.get(0).getText();

        // Sort by Name A-Z (should be default, but let's explicitly set it)
        Select sortDropdown = new Select(driver.findElement(By.className("product_sort_container")));
        sortDropdown.selectByValue("az");
        System.out.println("Selected sort: Name (A to Z)");

        // Wait a moment for sort to apply
        try { Thread.sleep(500); } catch (InterruptedException e) {}

        // Get product names after sorting
        List<WebElement> productsAfter = driver.findElements(By.className("inventory_item_name"));
        String firstProductAfter = productsAfter.get(0).getText();

        // Verify first product is Sauce Labs Backpack (first alphabetically)
        assertEquals("Sauce Labs Backpack", firstProductAfter);

        System.out.println("✅ Products sorted correctly A-Z. First product: " + firstProductAfter);
    }

    @Test
    @Order(5)
    public void testProductSortingByPriceLowToHigh() {
        System.out.println("🧪 Test 5: Sort products by Price (low to high)");

        // Sort by Price Low to High
        Select sortDropdown = new Select(driver.findElement(By.className("product_sort_container")));
        sortDropdown.selectByValue("lohi");
        System.out.println("✅ Selected sort: Price (low to high)");

        // Wait for sort to apply
        try { Thread.sleep(500); } catch (InterruptedException e) {}

        // Get product prices
        List<WebElement> prices = driver.findElements(By.className("inventory_item_price"));

        // Verify prices are in ascending order
        for (int i = 0; i < prices.size() - 1; i++) {
            double price1 = Double.parseDouble(prices.get(i).getText().replace("$", ""));
            double price2 = Double.parseDouble(prices.get(i + 1).getText().replace("$", ""));
            assertTrue(price1 <= price2, "Prices should be in ascending order");
        }

        System.out.println("✅ Products sorted correctly by price (low to high)");
    }

    @Test
    @Order(6)
    public void testViewProductDetails() {
        System.out.println("🧪 Test 6: View product details");

        // Click on first product name
        driver.findElement(By.id("item_4_title_link")).click();

        // Verify we're on product details page
        WebElement productName = driver.findElement(By.className("inventory_details_name"));
        WebElement productPrice = driver.findElement(By.className("inventory_details_price"));
        WebElement productDesc = driver.findElement(By.className("inventory_details_desc"));

        assertTrue(productName.isDisplayed(), "Product name should be displayed");
        assertTrue(productPrice.isDisplayed(), "Product price should be displayed");
        assertTrue(productDesc.isDisplayed(), "Product description should be displayed");

        System.out.println("✅ Product details page displayed:");
        System.out.println("   Name: " + productName.getText());
        System.out.println("   Price: " + productPrice.getText());
        System.out.println("   Description: " + productDesc.getText());

        // Go back to products page for other tests
        driver.findElement(By.id("back-to-products")).click();
    }

    @AfterAll
    public static void classTearDown() {
        System.out.println("🧹 ProductTests completed - browser will close after all tests");
        // Browser closes in BaseTest's @AfterEach
    }
}