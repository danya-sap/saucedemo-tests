import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        // block for configuring
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30)); // wait for browser to start
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15)); // wait for page to update

        System.out.println("Browser started successfully");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            // checking result
            try {
                System.out.println("Waiting 5 seconds to check result");
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Wait interrupted");
            }

            driver.quit();
            System.out.println("Browser closed successfully");
        }
    }

    // navigating to saucedemo
    protected void navigateToSauceDemo() {
        driver.get("https://www.saucedemo.com/");
        System.out.println("🌐 Navigated to: https://www.saucedemo.com/");
    }
}