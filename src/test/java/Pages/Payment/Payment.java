package Pages.Payment;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.time.Duration;
public class Payment {
    WebDriver driver;
    WebDriverWait wait;
    By paymentDropdown = By.id("payment-method");
    By confirmBtn = By.cssSelector("button[data-test='finish']");
    By successMessage = By.id("order-confirmation");

    public Payment(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void choosePaymentAndConfirm() throws InterruptedException {
        WebElement dropdownElement = driver.findElement(paymentDropdown);
        Select select = new Select(dropdownElement);
        select.selectByVisibleText("Cash on Delivery");

        driver.findElement(confirmBtn).click();
        Thread.sleep(2000);
        driver.findElement(confirmBtn).click();
        WebElement messageElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(successMessage)
        );

        String actualMessage = messageElement.getText();
        Assert.assertTrue(
                actualMessage.contains("Thanks for your order! Your invoice number is"),
                "Expected success message not found! Actual: " + actualMessage
        );
    }
}
