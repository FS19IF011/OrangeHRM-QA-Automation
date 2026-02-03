package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class MyInfoPage {

    WebDriver driver;
    WebDriverWait wait;

    By contactDetails = By.xpath("//a[text()='Contact Details']");
    By street1 = By.xpath("//label[text()='Street 1']/../following-sibling::div/input");
    By city = By.xpath("//label[text()='City']/../following-sibling::div/input");
    By state = By.xpath("//label[text()='State/Province']/../following-sibling::div/input");
    By zip = By.xpath("//label[text()='Zip/Postal Code']/../following-sibling::div/input");
    By mobile = By.xpath("//label[text()='Mobile']/../following-sibling::div/input");
    By workEmail = By.xpath("//label[text()='Work Email']/../following-sibling::div/input");
    By saveBtn = By.xpath("//button[@type='submit']");

    public MyInfoPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void updateContactDetails() {
        wait.until(ExpectedConditions.elementToBeClickable(contactDetails)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(street1)).clear();
        driver.findElement(street1).sendKeys("MG Road");

        driver.findElement(city).sendKeys("Mumbai");
        driver.findElement(state).sendKeys("Maharashtra");
        driver.findElement(zip).sendKeys("400001");
        driver.findElement(mobile).sendKeys("9999999999");
        driver.findElement(workEmail).sendKeys("testuser@gmail.com");

        driver.findElement(saveBtn).click();
    }
}
