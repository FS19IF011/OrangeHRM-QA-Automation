package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class ChangePasswordPage {

    WebDriver driver;
    WebDriverWait wait;

    By profileIcon = By.xpath("//span[@class='oxd-userdropdown-tab']");
    By changePassword = By.xpath("//a[text()='Change Password']");
    By currentPassword = By.xpath("//input[@type='password'][1]");
    By newPassword = By.xpath("//input[@type='password'][2]");
    By confirmPassword = By.xpath("//input[@type='password'][3]");
    By saveBtn = By.xpath("//button[@type='submit']");

    public ChangePasswordPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openChangePassword() {
        wait.until(ExpectedConditions.elementToBeClickable(profileIcon)).click();
        wait.until(ExpectedConditions.elementToBeClickable(changePassword)).click();
    }
}
