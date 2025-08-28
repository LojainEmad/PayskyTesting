package Pages.Checkout;
import static Utilities.Selenium.DriverFactory.driver;
import Pages.Home.Home;
import Pages.Products.Products;
import Pages.Products.ProductsDetails;
import Pages.Cart.Cart;
import Pages.Billing.Billing;
import Pages.Payment.Payment;
import Pages.Login.LoginTest;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class CheckoutTest {

    Home home;
    Products products;
    ProductsDetails productsDetails;
    Cart cart;
    Billing billing;
    Payment payment;
    LoginTest loginTest;

    @BeforeTest
    public void setup() {
        driver.manage().window().maximize();
        driver.get("https://practicesoftwaretesting.com/");
        home = new Home(driver);
        products = new Products(driver);
        productsDetails = new ProductsDetails(driver);
        cart = new Cart(driver);
        billing = new Billing(driver);
        payment = new Payment(driver);
        loginTest = new LoginTest();
    }

    @Test
    public void completeCheckoutFlow() throws InterruptedException {
        products.openClawHammerProduct();
        productsDetails.addToCart();
        Thread.sleep(8000);
        cart.openCart();
        cart.proceedFromCart();
        loginTest.Login();
        cart.proceedToBilling();
        billing.fillBillingInfo("", "", "", "", "");
        payment.choosePaymentAndConfirm();
    }
}
