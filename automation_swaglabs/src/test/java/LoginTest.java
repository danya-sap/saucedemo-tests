import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest extends BaseTest {

    @Test
    public void testSuccessfulLoginWithStandardUser() {
        System.out.println("Test: Successful login with standard_user");

        navigateToSauceDemo();

        // enter username
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        System.out.println("Entered username: standard_user");

        // enter password
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        System.out.println("Entered password");

        // click login button
        driver.findElement(By.id("login-button")).click();
        System.out.println("Clicked login button");

        // verify successful login by checking for products
        WebElement productsTitle = driver.findElement(By.className("title"));
        assertTrue(productsTitle.isDisplayed(), "Products page should be displayed");
        assertEquals("Products", productsTitle.getText(), "Title should be 'Products'");

        System.out.println("Login successful! User is on Products page");
    }

    @Test
    public void testSuccessfulLoginWithPerformanceGlitchUser() {
        System.out.println("Test: Login with performance_glitch_user");

        navigateToSauceDemo();

        driver.findElement(By.id("user-name")).sendKeys("performance_glitch_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // verify successful login by checking for products
        WebElement productsTitle = driver.findElement(By.className("title"));
        assertEquals("Products", productsTitle.getText());

        System.out.println("Performance glitch user login successful");
    }

    @Test
    public void testFailedLoginWithInvalidUsername() {
        System.out.println("Test: Failed login with invalid username");

        navigateToSauceDemo();

        driver.findElement(By.id("user-name")).sendKeys("invalid_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // verify error message
        WebElement errorElement = driver.findElement(By.cssSelector("[data-test='error']"));
        assertTrue(errorElement.isDisplayed(), "Error message should be displayed");
        assertTrue(errorElement.getText().contains("Username and password do not match"));

        System.out.println("Correctly showed error for invalid username");
    }

    @Test
    public void testFailedLoginWithInvalidPassword() {
        System.out.println("Test: Failed login with invalid password");

        navigateToSauceDemo();

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("wrong_password");
        driver.findElement(By.id("login-button")).click();

        // verify error message
        WebElement errorElement = driver.findElement(By.cssSelector("[data-test='error']"));
        assertTrue(errorElement.isDisplayed());
        assertTrue(errorElement.getText().contains("Username and password do not match"));

        System.out.println("Correctly showed error for invalid password");
    }

    @Test
    public void testFailedLoginWithLockedOutUser() {
        System.out.println("Test: Failed login with locked_out_user");

        navigateToSauceDemo();

        driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // verify locked out error message
        WebElement errorElement = driver.findElement(By.cssSelector("[data-test='error']"));
        assertTrue(errorElement.isDisplayed());
        assertTrue(errorElement.getText().contains("Sorry, this user has been locked out"));

        System.out.println("Correctly showed locked out error message");
    }

    @Test
    public void testLoginWithEmptyCredentials() {
        System.out.println("Test: Login with empty credentials");

        navigateToSauceDemo();

        // testing empty fields
        driver.findElement(By.id("login-button")).click();

        // verify error message
        WebElement errorElement = driver.findElement(By.cssSelector("[data-test='error']"));
        assertTrue(errorElement.isDisplayed());
        assertTrue(errorElement.getText().contains("Username is required"));

        System.out.println("Correctly showed error for empty credentials");
    }
}