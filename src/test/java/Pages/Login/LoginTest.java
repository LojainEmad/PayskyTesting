package Pages.Login;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

import static Utilities.Selenium.DriverFactory.driver;

public class LoginTest {

    final Login login = new Login();

    @org.testng.annotations.Test(priority = 1)
    public void Login() throws InterruptedException {
        login.LoginWithValidUser();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        try {
            WebElement label_name = wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.xpath("//h1[contains(text(),'My account')]")));
            Assert.assertEquals(label_name.getText(), "My account");
            System.out.println("✅ Logged in and redirected to My Account.");
        } catch (Exception e) {
            WebElement proceedCheckout = wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.cssSelector("button[data-test='proceed-2']")));
            Assert.assertTrue(proceedCheckout.isDisplayed());
            System.out.println("⚡ Logged in during checkout, moved to Billing Address step.");
        }
    }
}
