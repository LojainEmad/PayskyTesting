package Pages.Products;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Products {
    WebDriver driver;

    By clawHammerProduct = By.xpath("//h5[contains(text(),'Claw Hammer with Shock Reduction Grip')]");

    public Products(WebDriver driver) {
        this.driver = driver;
    }

    public void openClawHammerProduct() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement product = wait.until(ExpectedConditions.elementToBeClickable(clawHammerProduct));
        product.click();
    }
}
