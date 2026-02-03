package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverSetup {

    public static WebDriver driver;

    public static WebDriver initializeDriver() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // ✅ WEBSITE OPEN
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        return driver;
    }
}


