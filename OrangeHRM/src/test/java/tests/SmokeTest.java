package tests;

import org.openqa.selenium.WebDriver;
import pages.*;
import utils.DriverSetup;

public class SmokeTest {

    public static void main(String[] args) {

        WebDriver driver = DriverSetup.initializeDriver();

        try {
            LoginPage login = new LoginPage(driver);
            DashboardPage dash = new DashboardPage(driver);
            MyInfoPage info = new MyInfoPage(driver);
            ChangePasswordPage cp = new ChangePasswordPage(driver);
            LogoutPage logout = new LogoutPage(driver);

            login.login("Admin", "admin123");
            dash.goToMyInfo();
            info.updateContactDetails();
            cp.openChangePassword();
            logout.logout();

            System.out.println("TEST PASSED");

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("TEST FAILED");
        } finally {
            driver.quit();
        }
    }
}

