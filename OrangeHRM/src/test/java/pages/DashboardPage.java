package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class DashboardPage {

    WebDriver driver;
    WebDriverWait wait;

    // ✅ Stable locator for OrangeHRM
    By myInfo = By.xpath("//a[@href='/web/index.php/pim/viewMyDetails']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void goToMyInfo() {
        wait.until(ExpectedConditions.elementToBeClickable(myInfo)).click();
    }
}

