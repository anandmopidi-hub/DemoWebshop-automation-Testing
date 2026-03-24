package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
	WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    By cartLink = By.linkText("Shopping cart");
    By terms = By.id("termsofservice");
    By checkout = By.id("checkout");

    public void goToCartAndCheckout() {

        driver.findElement(cartLink).click();
        driver.findElement(terms).click();
        driver.findElement(checkout).click();
    }


}



