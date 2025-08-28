package base;

import java.io.FileReader;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected WebDriver driver;
    protected Properties properties;

    @BeforeMethod
    public void setUp() throws Exception {
        System.out.println("=== Setting up test environment ===");
        
        // Load properties
        properties = new Properties();
        FileReader reader = new FileReader("src/test/resources/Data.properties");
        properties.load(reader);
        System.out.println("✓ Properties file loaded successfully");
        
        // Setup WebDriver
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        
        driver = new ChromeDriver(options);
        driver.manage().timeouts().wait();
        System.out.println("✓ Chrome browser launched successfully");
        
        // Navigate to URL
        String url = properties.getProperty("url");
        System.out.println("Navigating to URL: " + url);
        driver.get(url);
        System.out.println("✓ Successfully navigated to the website");
        
        System.out.println("=== Test environment setup complete ===\n");
    }

    @AfterMethod
    public void tearDown() {
        System.out.println("\n=== Cleaning up test environment ===");
        if (driver != null) {
            driver.quit();
            System.out.println("✓ Browser closed successfully");
        }
        System.out.println("=== Test environment cleanup complete ===\n");
    }
}