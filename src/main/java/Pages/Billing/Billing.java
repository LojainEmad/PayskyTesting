package Pages.Billing;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Billing {
    WebDriver driver;
    WebDriverWait wait;
    By street = By.id("street");
    By city = By.id("city");
    By state = By.id("state");
    By country = By.id("country");
    By postalCode = By.id("postal_code");
    By continueBtn = By.cssSelector("button[data-test='proceed-3']");

    public Billing(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void fillBillingInfo(String streetVal, String cityVal, String stateVal, String countryVal, String postalVal) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(street)).sendKeys(streetVal);
        driver.findElement(city).sendKeys(cityVal);
        driver.findElement(state).sendKeys(stateVal);
        driver.findElement(country).sendKeys(countryVal);
        driver.findElement(postalCode).sendKeys(postalVal);

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(continueBtn));
        btn.click();
    }

}
