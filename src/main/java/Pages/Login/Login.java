package Pages.Login;

import Utilities.TestData.Data;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

import static Utilities.Selenium.DriverFactory.driver;

public class Login {

    public static void LoginWithValidUser() throws InterruptedException {
        List<WebElement> emailFields = driver.findElements(By.id("email"));

        if (!emailFields.isEmpty()) {
            driver.findElement(By.id("email")).sendKeys(Data.email_new);
            driver.findElement(By.id("password")).sendKeys(Data.password_new);
            driver.findElement(By.xpath("//input[@type='submit']")).click();
            Thread.sleep(2000);
            System.out.println("Performed login with valid user.");
        } else {
            System.out.println("Already logged in, skipping login step.");
        }
    }
}
