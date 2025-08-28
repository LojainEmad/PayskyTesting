package Pages.Cart;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Cart {
    WebDriver driver;
    By cartIcon = By.cssSelector("[data-test='nav-cart']");
    By proceedBtn = By.xpath("//button[contains(text(),'Proceed to checkout')]");

    public Cart(WebDriver driver) {
        this.driver = driver;
    }
    public void openCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement icon = wait.until(ExpectedConditions.elementToBeClickable(cartIcon));
        icon.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(proceedBtn));
    }
    public void proceedFromCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(proceedBtn));
        btn.click();
    }
    public void proceedToBilling() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement proceedBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("button[data-test='proceed-2']"))
        );
        proceedBtn.click();
    }

}

